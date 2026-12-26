package com.example.audio

import android.content.Context
import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.InlineDataPart
import com.google.firebase.ai.type.PublicPreviewAPI
import com.google.firebase.ai.type.ResponseModality
import com.google.firebase.ai.type.SpeechConfig
import com.google.firebase.ai.type.Voice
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
private const val TTS_MODEL_NAME = "gemini-3.1-flash-tts-preview"
private const val TTS_VOICE_NAME = "Fenrir"
private const val TTS_PROFILE_VERSION = "yoozi_male_boy_v2"
private const val TTS_TIMEOUT_MS = 30_000L
private const val DEFAULT_PCM_RATE = 24000
private const val MAX_CACHE_FILES = 60

sealed interface GeminiTtsResult {
    data class Success(val audioFile: File) : GeminiTtsResult
    data class Error(val message: String, val cause: Throwable? = null) : GeminiTtsResult
}

/**
 * Generates expressive Persian speech for Yoozi (11-year-old boy mascot) via Firebase AI Logic
 * (`gemini-3.1-flash-tts-preview`) with App Check attestation and local disk caching.
 */
class GeminiTtsClient(context: Context) {

    private val cacheDir = File(context.applicationContext.cacheDir, "yoozi_tts_cache").apply {
        if (!exists()) mkdirs()
    }

    @OptIn(PublicPreviewAPI::class)
    private val ttsModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = TTS_MODEL_NAME,
            generationConfig = generationConfig {
                responseModalities = listOf(ResponseModality.AUDIO)
                speechConfig = SpeechConfig(
                    voice = Voice(TTS_VOICE_NAME),
                    languageCode = "fa-IR"
                )
            }
        )
    }

    suspend fun synthesize(textFa: String): GeminiTtsResult = withContext(Dispatchers.IO) {
        val cleaned = textFa.trim()
        if (cleaned.isEmpty()) {
            return@withContext GeminiTtsResult.Error("متن گفتار خالی است.")
        }

        val cacheKey = sha256("$TTS_MODEL_NAME|$TTS_VOICE_NAME|$TTS_PROFILE_VERSION|$cleaned")
        val cachedWav = File(cacheDir, "$cacheKey.wav")
        val cachedRawExt = listOf("mp3", "ogg", "m4a").map { File(cacheDir, "$cacheKey.$it") }
            .firstOrNull { it.exists() && it.length() > 100 }
        if (cachedWav.exists() && cachedWav.length() > 100) {
            return@withContext GeminiTtsResult.Success(cachedWav)
        }
        if (cachedRawExt != null) {
            return@withContext GeminiTtsResult.Success(cachedRawExt)
        }

        val prompt = """
            # AUDIO PROFILE: Yoozi
            Speaker gender and age: Young MALE Iranian boy, 11 years old (strictly a boy's male voice, NOT female, NOT a woman).
            Personality: Energetic, cheerful, warm, and friendly boy mascot guiding 5th-grade students in Panjomestan.
            Delivery: Natural, clear, lively Persian (Farsi) with an unmistakable young boy's tone. Read ONLY the text under TRANSCRIPT verbatim.

            #### TRANSCRIPT
            $cleaned
        """.trimIndent()

        try {
            val response = withTimeout(TTS_TIMEOUT_MS) {
                ttsModel.generateContent(prompt)
            }

            val audioParts = response.candidates
                .firstOrNull()
                ?.content
                ?.parts
                ?.filterIsInstance<InlineDataPart>()
                .orEmpty()

            if (audioParts.isEmpty()) {
                val fallbackText = response.text?.take(120).orEmpty()
                Log.e(TAG, "No InlineDataPart audio returned from $TTS_MODEL_NAME. text=$fallbackText")
                return@withContext GeminiTtsResult.Error("خروجی صوتی از سرور دریافت نشد.")
            }

            val firstMime = audioParts.first().mimeType.lowercase()
            val merged = ByteArrayOutputStream()
            audioParts.forEach { part ->
                if (part.inlineData.isNotEmpty()) {
                    merged.write(part.inlineData)
                }
            }
            val rawBytes = merged.toByteArray()
            if (rawBytes.isEmpty()) {
                return@withContext GeminiTtsResult.Error("داده‌ی صوتی دریافت‌شده خالی بود.")
            }

            val outFile = writePlayableAudio(cacheKey, rawBytes, firstMime)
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

    private fun writePlayableAudio(cacheKey: String, bytes: ByteArray, mimeType: String): File {
        val isRiffWav = bytes.size >= 12 &&
            bytes[0] == 'R'.code.toByte() && bytes[1] == 'I'.code.toByte() &&
            bytes[2] == 'F'.code.toByte() && bytes[3] == 'F'.code.toByte()
        val isOgg = bytes.size >= 4 &&
            bytes[0] == 'O'.code.toByte() && bytes[1] == 'g'.code.toByte() &&
            bytes[2] == 'g'.code.toByte() && bytes[3] == 'S'.code.toByte()
        val isMp3 = bytes.size >= 3 && (
            (bytes[0] == 'I'.code.toByte() && bytes[1] == 'D'.code.toByte() && bytes[2] == '3'.code.toByte()) ||
                ((bytes[0].toInt() and 0xFF) == 0xFF && (bytes[1].toInt() and 0xE0) == 0xE0)
            )

        return when {
            isRiffWav -> File(cacheDir, "$cacheKey.wav").also { it.writeBytes(bytes) }
            isOgg || mimeType.contains("ogg") -> File(cacheDir, "$cacheKey.ogg").also { it.writeBytes(bytes) }
            isMp3 || mimeType.contains("mpeg") || mimeType.contains("mp3") ->
                File(cacheDir, "$cacheKey.mp3").also { it.writeBytes(bytes) }
            mimeType.contains("mp4") || mimeType.contains("m4a") || mimeType.contains("aac") ->
                File(cacheDir, "$cacheKey.m4a").also { it.writeBytes(bytes) }
            else -> {
                // Gemini TTS commonly emits raw 16-bit little-endian mono PCM (`audio/L16;rate=24000`)
                val sampleRate = Regex("rate=(\\d+)").find(mimeType)?.groupValues?.getOrNull(1)?.toIntOrNull()
                    ?: DEFAULT_PCM_RATE
                val wavBytes = wrapPcmAsWav(bytes, sampleRate = sampleRate, channels = 1, bitsPerSample = 16)
                File(cacheDir, "$cacheKey.wav").also { it.writeBytes(wavBytes) }
            }
        }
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
