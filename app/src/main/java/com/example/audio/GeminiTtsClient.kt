package com.example.audio

import android.content.Context
import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend
import com.google.firebase.ai.type.InlineDataPart
import com.google.firebase.ai.type.PublicPreviewAPI
import com.google.firebase.ai.type.ResponseModality
import com.google.firebase.ai.type.SpeechConfig
import com.google.firebase.ai.type.SpeechMetadata
import com.google.firebase.ai.type.TextPart
import com.google.firebase.ai.type.Voice
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import java.io.ByteArrayOutputStream
import java.io.File
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.security.MessageDigest

private const val TAG = "GeminiTtsClient"
private const val TTS_MODEL_NAME = "gemini-3.8-flash-tts"
private const val TTS_VOICE_NAME = "Fenrir"
private const val TTS_LANGUAGE_CODE = "fa-IR"
private const val TTS_PROFILE_VERSION = "yoozi_male_boy_v3"
private const val TTS_TIMEOUT_MS = 30_000L
private const val DEFAULT_PCM_RATE = 24000
private const val DEFAULT_CHANNELS = 1
private const val DEFAULT_BITS_PER_SAMPLE = 16
private const val MAX_CACHE_FILES = 60
private const val YOOZI_STYLE_DIRECTION =
    "Young male Iranian boy, 11 years old (strictly a boy's male voice). " +
        "Energetic, cheerful, warm, and friendly mascot guiding 5th-grade students in clear, lively Persian."

sealed interface GeminiTtsResult {
    data class Success(val audioFile: File) : GeminiTtsResult
    data class Error(val message: String, val cause: Throwable? = null) : GeminiTtsResult
}

private data class WavFormat(
    val sampleRate: Int,
    val channels: Int,
    val bitsPerSample: Int,
    val pcmOffset: Int,
    val pcmLength: Int
)

/**
 * Generates expressive Persian speech for Yoozi (11-year-old boy mascot) via Firebase AI Logic
 * (`gemini-3.8-flash-tts` on `GenerativeBackend.googleAI()`) with App Check attestation and
 * local disk caching.
 */
class GeminiTtsClient(context: Context) {

    private val cacheDir = File(context.applicationContext.cacheDir, "yoozi_tts_cache").apply {
        if (!exists()) mkdirs()
    }

    @OptIn(PublicPreviewAPI::class)
    private val ttsModel: GenerativeModel by lazy {
        Firebase.ai(backend = GenerativeBackend.googleAI()).generativeModel(
            modelName = TTS_MODEL_NAME,
            generationConfig = generationConfig {
                responseModalities = listOf(ResponseModality.AUDIO)
                speechConfig = SpeechConfig(
                    voice = Voice(TTS_VOICE_NAME),
                    languageCode = TTS_LANGUAGE_CODE
                )
            }
        )
    }

    @OptIn(PublicPreviewAPI::class)
    suspend fun synthesize(textFa: String): GeminiTtsResult = withContext(Dispatchers.IO) {
        val cleaned = textFa.trim()
        if (cleaned.isEmpty()) {
            return@withContext GeminiTtsResult.Error("متن گفتار خالی است.")
        }

        val cacheKey = sha256("$TTS_MODEL_NAME|$TTS_VOICE_NAME|$TTS_LANGUAGE_CODE|$TTS_PROFILE_VERSION|$cleaned")
        val cachedWav = File(cacheDir, "$cacheKey.wav")
        val cachedRawExt = listOf("mp3", "ogg", "m4a").map { File(cacheDir, "$cacheKey.$it") }
            .firstOrNull { it.exists() && it.length() > 100 }
        if (cachedWav.exists() && cachedWav.length() > 100) {
            return@withContext GeminiTtsResult.Success(cachedWav)
        }
        if (cachedRawExt != null) {
            return@withContext GeminiTtsResult.Success(cachedRawExt)
        }

        // gemini-3.8-flash-tts treats text strictly as a verbatim transcript; keep style in metadata.
        val requestContent = content {
            part(
                TextPart(
                    text = cleaned,
                    speechMetadata = SpeechMetadata(
                        style = YOOZI_STYLE_DIRECTION
                    )
                )
            )
        }

        try {
            val response = withTimeout(TTS_TIMEOUT_MS) {
                ttsModel.generateContent(requestContent)
            }

            val audioParts = response.candidates
                .firstOrNull()
                ?.content
                ?.parts
                ?.filterIsInstance<InlineDataPart>()
                ?.filter { it.inlineData.isNotEmpty() }
                .orEmpty()

            if (audioParts.isEmpty()) {
                val fallbackText = response.text?.take(120).orEmpty()
                Log.e(TAG, "No InlineDataPart audio returned from $TTS_MODEL_NAME. text=$fallbackText")
                return@withContext GeminiTtsResult.Error("خروجی صوتی از سرور دریافت نشد.")
            }

            val outFile = writePlayableAudio(cacheKey, audioParts)
            pruneCacheIfNeeded()
            GeminiTtsResult.Success(outFile)
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Gemini TTS timed out after ${TTS_TIMEOUT_MS}ms", e)
            GeminiTtsResult.Error("زمان تولید صدای یوزی تمام شد. دوباره تلاش کن.", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Gemini TTS synthesis failed", e)
            val msg = e.localizedMessage?.take(140) ?: "خطا در دریافت صدای یوزی از سرور."
            GeminiTtsResult.Error(msg, e)
        }
    }

    private fun writePlayableAudio(cacheKey: String, audioParts: List<InlineDataPart>): File {
        val firstBytes = audioParts.first().inlineData
        val firstMime = audioParts.first().mimeType.lowercase()

        // Single unary WAV response from gemini-3.8-flash-tts: save directly without double-wrapping.
        if (audioParts.size == 1 && isRiffWav(firstBytes)) {
            return File(cacheDir, "$cacheKey.wav").also { it.writeBytes(firstBytes) }
        }

        // Multiple WAV chunks: extract each PCM data subchunk and wrap once with a single valid header.
        if (audioParts.size > 1 && audioParts.all { isRiffWav(it.inlineData) }) {
            val firstFmt = parseWavFormat(firstBytes)
            val pcmStream = ByteArrayOutputStream()
            audioParts.forEach { part ->
                val fmt = parseWavFormat(part.inlineData)
                if (fmt != null) {
                    pcmStream.write(part.inlineData, fmt.pcmOffset, fmt.pcmLength)
                }
            }
            val mergedPcm = pcmStream.toByteArray()
            if (mergedPcm.isNotEmpty() && firstFmt != null) {
                val wavBytes = wrapPcmAsWav(
                    pcmData = mergedPcm,
                    sampleRate = firstFmt.sampleRate,
                    channels = firstFmt.channels,
                    bitsPerSample = firstFmt.bitsPerSample
                )
                return File(cacheDir, "$cacheKey.wav").also { it.writeBytes(wavBytes) }
            }
            return File(cacheDir, "$cacheKey.wav").also { it.writeBytes(firstBytes) }
        }

        val merged = ByteArrayOutputStream()
        audioParts.forEach { part -> merged.write(part.inlineData) }
        val bytes = merged.toByteArray()

        val isOgg = bytes.size >= 4 &&
            bytes[0] == 'O'.code.toByte() && bytes[1] == 'g'.code.toByte() &&
            bytes[2] == 'g'.code.toByte() && bytes[3] == 'S'.code.toByte()
        val isMp3 = bytes.size >= 3 && (
            (bytes[0] == 'I'.code.toByte() && bytes[1] == 'D'.code.toByte() && bytes[2] == '3'.code.toByte()) ||
                ((bytes[0].toInt() and 0xFF) == 0xFF && (bytes[1].toInt() and 0xE0) == 0xE0)
            )

        return when {
            isRiffWav(bytes) -> File(cacheDir, "$cacheKey.wav").also { it.writeBytes(bytes) }
            isOgg || firstMime.contains("ogg") -> File(cacheDir, "$cacheKey.ogg").also { it.writeBytes(bytes) }
            isMp3 || firstMime.contains("mpeg") || firstMime.contains("mp3") ->
                File(cacheDir, "$cacheKey.mp3").also { it.writeBytes(bytes) }
            firstMime.contains("mp4") || firstMime.contains("m4a") || firstMime.contains("aac") ->
                File(cacheDir, "$cacheKey.m4a").also { it.writeBytes(bytes) }
            else -> {
                // Headerless 16-bit little-endian mono PCM (e.g., `audio/L16;rate=24000` or `audio/wav` missing header)
                val sampleRate = Regex("rate=(\\d+)").find(firstMime)?.groupValues?.getOrNull(1)?.toIntOrNull()
                    ?: DEFAULT_PCM_RATE
                val wavBytes = wrapPcmAsWav(
                    pcmData = bytes,
                    sampleRate = sampleRate,
                    channels = DEFAULT_CHANNELS,
                    bitsPerSample = DEFAULT_BITS_PER_SAMPLE
                )
                File(cacheDir, "$cacheKey.wav").also { it.writeBytes(wavBytes) }
            }
        }
    }

    private fun isRiffWav(bytes: ByteArray): Boolean =
        bytes.size >= 12 &&
            bytes[0] == 'R'.code.toByte() && bytes[1] == 'I'.code.toByte() &&
            bytes[2] == 'F'.code.toByte() && bytes[3] == 'F'.code.toByte() &&
            bytes[8] == 'W'.code.toByte() && bytes[9] == 'A'.code.toByte() &&
            bytes[10] == 'V'.code.toByte() && bytes[11] == 'E'.code.toByte()

    private fun parseWavFormat(bytes: ByteArray): WavFormat? {
        if (!isRiffWav(bytes)) return null
        val buf = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN)
        var offset = 12
        var sampleRate = DEFAULT_PCM_RATE
        var channels = DEFAULT_CHANNELS
        var bitsPerSample = DEFAULT_BITS_PER_SAMPLE
        while (offset + 8 <= bytes.size) {
            val id = String(bytes, offset, 4, Charsets.US_ASCII)
            val chunkSize = buf.getInt(offset + 4)
            val bodyStart = offset + 8
            if (chunkSize < 0 || bodyStart > bytes.size) return null
            when (id) {
                "fmt " -> {
                    if (bodyStart + 16 <= bytes.size) {
                        channels = buf.getShort(bodyStart + 2).toInt().and(0xFFFF).coerceAtLeast(1)
                        sampleRate = buf.getInt(bodyStart + 4).coerceAtLeast(8000)
                        bitsPerSample = buf.getShort(bodyStart + 14).toInt().and(0xFFFF).coerceAtLeast(8)
                    }
                }
                "data" -> {
                    val safeLen = chunkSize.coerceAtMost(bytes.size - bodyStart)
                    return WavFormat(
                        sampleRate = sampleRate,
                        channels = channels,
                        bitsPerSample = bitsPerSample,
                        pcmOffset = bodyStart,
                        pcmLength = safeLen
                    )
                }
            }
            // RIFF subchunks are word-aligned (even byte boundaries).
            val paddedSize = if (chunkSize % 2 == 1) chunkSize + 1 else chunkSize
            offset = bodyStart + paddedSize
        }
        return null
    }

    private fun wrapPcmAsWav(
        pcmData: ByteArray,
        sampleRate: Int,
        channels: Int,
        bitsPerSample: Int
    ): ByteArray {
        val byteRate = sampleRate * channels * bitsPerSample / 8
        val blockAlign = (channels * bitsPerSample / 8).toShort()
        val dataSize = pcmData.size
        val chunkSize = 36 + dataSize

        val header = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN).apply {
            put('R'.code.toByte()); put('I'.code.toByte()); put('F'.code.toByte()); put('F'.code.toByte())
            putInt(chunkSize)
            put('W'.code.toByte()); put('A'.code.toByte()); put('V'.code.toByte()); put('E'.code.toByte())
            put('f'.code.toByte()); put('m'.code.toByte()); put('t'.code.toByte()); put(' '.code.toByte())
            putInt(16) // PCM subchunk size
            putShort(1) // PCM format
            putShort(channels.toShort())
            putInt(sampleRate)
            putInt(byteRate)
            putShort(blockAlign)
            putShort(bitsPerSample.toShort())
            put('d'.code.toByte()); put('a'.code.toByte()); put('t'.code.toByte()); put('a'.code.toByte())
            putInt(dataSize)
        }.array()

        return header + pcmData
    }

    private fun pruneCacheIfNeeded() {
        val files = cacheDir.listFiles()?.sortedBy { it.lastModified() }.orEmpty()
        if (files.size > MAX_CACHE_FILES) {
            files.take(files.size - MAX_CACHE_FILES).forEach { runCatching { it.delete() } }
        }
    }

    private fun sha256(input: String): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(input.toByteArray(Charsets.UTF_8))
        return digest.joinToString("") { "%02x".format(it) }.take(24)
    }
}
