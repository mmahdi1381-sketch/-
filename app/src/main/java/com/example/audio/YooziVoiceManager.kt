package com.example.audio

import android.content.Context
import android.content.Intent
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import androidx.compose.runtime.staticCompositionLocalOf
import com.example.R
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

enum class YooziSfx { WELCOME, CORRECT, WRONG, LESSON }

val LocalYooziVoice = staticCompositionLocalOf<YooziVoiceManager?> { null }

private const val TAG = "YooziVoiceManager"

/**
 * Yoozi's offline voice & sound-effects engine powered by bundled audio clips inside
 * `app/src/main/assets/yoozi_voice/` (indexed by [YooziAudioCatalog]) plus joyful
 * bundled marimba/bell cues (`res/raw/sfx_yoozi_*.ogg`).
 *
 * Works 100% offline without any network, Firebase, or API calls — eliminating HTTP 403
 * regional blocks. Plays multi-part feedback clips sequentially via [MediaPlayer], ducks
 * background music ONLY while audio speech is actively playing, and gracefully falls back
 * to device-local Persian TTS (when available) or silent caption + SFX when a clip is not
 * bundled yet.
 */
class YooziVoiceManager(
    context: Context,
    private val onSpeakingChanged: (Boolean) -> Unit = {}
) : TextToSpeech.OnInitListener {

    companion object {
        private const val YOOZI_PITCH = 1.08f
        private const val YOOZI_SPEECH_RATE = 1.02f

        const val WELCOME_SCRIPT =
            "سلام! به پنجمستان خوش اومدی! من یوزی هستم، راهنمای یادگیری تو! " +
                "این‌جا می‌تونی همه‌ی شیش تا کتابِ پایه‌ی پنجم، یعنی ریاضی، علوم، فارسی، مطالعات اجتماعی، " +
                "هدیه‌های آسمان و هنر رو با درسنامه‌های مصور، تمرین‌های تعاملی، بازی و آزمون‌های هیجان‌انگیز " +
                "یاد بگیری و ستاره جمع کنی! بزن بریم با هم ماجراجویی رو شروع کنیم!"
    }

    private val appContext = context.applicationContext
    private val mainHandler = Handler(Looper.getMainLooper())
    private val audioCatalog = YooziAudioCatalog(appContext)

    private var tts: TextToSpeech? = null
    private var ttsReady: Boolean = false
    private var soundEnabled: Boolean = true
    private var welcomePlayedThisSession: Boolean = false
    private var voicePlayer: MediaPlayer? = null
    private var fallbackDismissRunnable: Runnable? = null
    private var isActualAudioSpeaking: Boolean = false
    private val pendingAssetQueue = ArrayDeque<String>()

    private val activeSfxPlayers = mutableSetOf<MediaPlayer>()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _isGenerating = MutableStateFlow(false)
    val isGenerating: StateFlow<Boolean> = _isGenerating.asStateFlow()

    private val _currentSubtitle = MutableStateFlow<String?>(null)
    val currentSubtitle: StateFlow<String?> = _currentSubtitle.asStateFlow()

    private val _voiceError = MutableStateFlow<String?>(null)
    val voiceError: StateFlow<String?> = _voiceError.asStateFlow()

    private val _hasPersianVoice = MutableStateFlow(true)
    val hasPersianVoice: StateFlow<Boolean> = _hasPersianVoice.asStateFlow()

    private val _usingCloudVoice = MutableStateFlow(false)
    val usingCloudVoice: StateFlow<Boolean> = _usingCloudVoice.asStateFlow()

    init {
        // Initialize local TTS quietly as an optional offline fallback when a clip isn't bundled yet
        runCatching {
            tts = TextToSpeech(appContext, this)
        }
    }

    override fun onInit(status: Int) {
        if (status != TextToSpeech.SUCCESS) {
            ttsReady = false
            return
        }
        val engine = tts ?: return
        runCatching {
            val faIr = Locale.forLanguageTag("fa-IR")
            val fa = Locale.forLanguageTag("fa")
            val resIr = engine.setLanguage(faIr)
            val okIr = resIr != TextToSpeech.LANG_MISSING_DATA && resIr != TextToSpeech.LANG_NOT_SUPPORTED
            val okFa = if (!okIr) {
                val r = engine.setLanguage(fa)
                r != TextToSpeech.LANG_MISSING_DATA && r != TextToSpeech.LANG_NOT_SUPPORTED
            } else true

            if (okIr || okFa) {
                val faVoices = engine.voices.orEmpty().filter {
                    it.locale.language.equals("fa", ignoreCase = true)
                }
                val best = faVoices.firstOrNull { !it.isNetworkConnectionRequired }
                    ?: faVoices.firstOrNull()
                if (best != null) {
                    engine.voice = best
                }
                engine.setPitch(YOOZI_PITCH)
                engine.setSpeechRate(YOOZI_SPEECH_RATE)
                engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        mainHandler.post {
                            setActualSpeakingDucking(true)
                            _isSpeaking.value = true
                        }
                    }

                    override fun onDone(utteranceId: String?) {
                        mainHandler.post {
                            setActualSpeakingDucking(false)
                            _isSpeaking.value = false
                            _currentSubtitle.value = null
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        mainHandler.post {
                            setActualSpeakingDucking(false)
                            _isSpeaking.value = false
                            _currentSubtitle.value = null
                        }
                    }
                })
                ttsReady = true
            }
        }
    }

    fun setEnabled(enabled: Boolean) {
        soundEnabled = enabled
        if (!enabled) {
            stop()
        }
    }

    fun playSfx(sfx: YooziSfx) {
        if (!soundEnabled) return
        val resId = when (sfx) {
            YooziSfx.WELCOME -> R.raw.sfx_yoozi_welcome
            YooziSfx.CORRECT -> R.raw.sfx_yoozi_correct
            YooziSfx.WRONG -> R.raw.sfx_yoozi_wrong
            YooziSfx.LESSON -> R.raw.sfx_yoozi_lesson
        }
        val vol = when (sfx) {
            YooziSfx.WELCOME -> 0.92f
            YooziSfx.CORRECT -> 0.90f
            YooziSfx.WRONG -> 0.78f
            YooziSfx.LESSON -> 0.82f
        }
        mainHandler.post {
            try {
                if (activeSfxPlayers.size >= 3) {
                    val oldest = activeSfxPlayers.firstOrNull()
                    if (oldest != null) {
                        activeSfxPlayers.remove(oldest)
                        runCatching { oldest.release() }
                    }
                }
                val afd = appContext.resources.openRawResourceFd(resId) ?: return@post
                val player = MediaPlayer()
                player.setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build()
                )
                player.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                afd.close()
                player.setVolume(vol, vol)
                player.setOnCompletionListener { mp ->
                    activeSfxPlayers.remove(mp)
                    runCatching { mp.release() }
                }
                player.setOnErrorListener { mp, _, _ ->
                    activeSfxPlayers.remove(mp)
                    runCatching { mp.release() }
                    true
                }
                player.prepare()
                activeSfxPlayers.add(player)
                player.start()
            } catch (e: Exception) {
                Log.w(TAG, "SFX playback failed for $sfx", e)
            }
        }
    }

    /** Automatically plays the welcome intro clip once per app session when a bundled clip exists. */
    fun speakWelcomeOnce(studentName: String? = null) {
        if (welcomePlayedThisSession || !soundEnabled) return
        val path = audioCatalog.assetPathForId(YooziAudioCatalog.CLIP_WELCOME_MAIN) ?: return
        welcomePlayedThisSession = true
        speakWelcome(studentName)
        Log.d(TAG, "Auto-played bundled welcome intro: $path")
    }

    fun speakWelcome(studentName: String? = null) {
        if (!soundEnabled) return
        val greeting = if (!studentName.isNullOrBlank()) {
            "سلام ${studentName.trim()} جان! به پنجمستان خوش اومدی! " +
                "من یوزی هستم، راهنمای یادگیری تو! " +
                "این‌جا می‌تونی همه‌ی شیش تا کتابِ پایه‌ی پنجم، یعنی ریاضی، علوم، فارسی، مطالعات اجتماعی، " +
                "هدیه‌های آسمان و هنر رو با درسنامه‌های مصور، تمرین‌های تعاملی، بازی و آزمون‌های هیجان‌انگیز " +
                "یاد بگیری و ستاره جمع کنی! بزن بریم با هم ماجراجویی رو شروع کنیم!"
        } else {
            WELCOME_SCRIPT
        }
        val paths = audioCatalog.resolveAssetPaths(
            texts = listOf(greeting),
            fallbackClipId = YooziAudioCatalog.CLIP_WELCOME_MAIN
        )
        presentOfflineSpeech(subtitle = greeting, assetPaths = paths, silentIfMissing = true)
    }

    fun speakLessonIntro(lessonTitle: String, summary: String? = null) {
        if (!soundEnabled) return
        val cleanTitle = cleanForSpeech(lessonTitle)
        val text = if (!summary.isNullOrBlank()) {
            "به $cleanTitle خوش اومدی! ${cleanForSpeech(summary)}. بیا با هم یادش بگیریم!"
        } else {
            "به $cleanTitle خوش اومدی! بیا با هم این درس قشنگ رو یاد بگیریم و بعدش تمرینش رو حل کنیم!"
        }
        val paths = audioCatalog.resolveAssetPaths(
            texts = listOf(text),
            fallbackClipId = YooziAudioCatalog.CLIP_LESSON_INTRO_GENERIC
        )
        presentOfflineSpeech(subtitle = text, assetPaths = paths, silentIfMissing = true)
    }

    fun speakHint(hint: String) {
        if (!soundEnabled) return
        val text = "راهنمایی یوزی: ${cleanForSpeech(hint)}"
        val paths = audioCatalog.resolveAssetPaths(
            texts = listOf(hint),
            fallbackClipId = YooziAudioCatalog.CLIP_HINT_GENERIC
        )
        presentOfflineSpeech(subtitle = text, assetPaths = paths, silentIfMissing = true)
    }

    fun speakPositiveFeedback(headline: String, subtitle: String? = null, bonusText: String? = null) {
        if (!soundEnabled) return
        playSfx(YooziSfx.CORRECT)
        val rawParts = listOfNotNull(headline, subtitle, bonusText)
        val display = rawParts.map(::cleanForSpeech).filter { it.isNotBlank() }.joinToString(" ")
        val paths = audioCatalog.resolveAssetPaths(texts = rawParts)
        presentOfflineSpeech(subtitle = display, assetPaths = paths)
    }

    fun speakCorrectiveFeedback(
        headline: String,
        correctAnswer: String? = null,
        tip: String? = null,
        subtitle: String? = null
    ) {
        if (!soundEnabled) return
        playSfx(YooziSfx.WRONG)
        val displayParts = buildList {
            add(cleanForSpeech(headline))
            if (!correctAnswer.isNullOrBlank()) {
                add("پاسخ درست: ${cleanForSpeech(correctAnswer)}.")
            }
            if (!tip.isNullOrBlank()) {
                add(cleanForSpeech(tip))
            }
        }
        val clipCandidates = listOfNotNull(headline, subtitle, tip)
        val paths = audioCatalog.resolveAssetPaths(texts = clipCandidates)
        presentOfflineSpeech(subtitle = displayParts.joinToString(" "), assetPaths = paths)
    }

    fun speakCelebration(title: String, message: String) {
        if (!soundEnabled) return
        playSfx(YooziSfx.WELCOME)
        val display = "${cleanForSpeech(title)} ${cleanForSpeech(message)}".trim()
        val paths = audioCatalog.resolveAssetPaths(texts = listOf(title, message))
        presentOfflineSpeech(subtitle = display, assetPaths = paths)
    }

    fun speak(text: String, sfx: YooziSfx? = null) {
        if (!soundEnabled) return
        val cleaned = cleanForSpeech(text)
        if (cleaned.isBlank()) return
        if (sfx != null) playSfx(sfx)
        val paths = audioCatalog.resolveAssetPaths(texts = listOf(text))
        presentOfflineSpeech(subtitle = cleaned, assetPaths = paths)
    }

    private fun presentOfflineSpeech(
        subtitle: String,
        assetPaths: List<String>,
        silentIfMissing: Boolean = false
    ) {
        val cleaned = cleanForSpeech(subtitle)
        if (cleaned.isBlank()) return

        mainHandler.post {
            cancelActiveSpeechOnly()
            _voiceError.value = null
            _isGenerating.value = false
            _usingCloudVoice.value = false
            _hasPersianVoice.value = audioCatalog.hasAnyBundledClips() || ttsReady

            if (assetPaths.isNotEmpty()) {
                _currentSubtitle.value = cleaned
                pendingAssetQueue.addAll(assetPaths)
                _isSpeaking.value = true
                playNextQueuedAsset()
            } else if (silentIfMissing) {
                // No local intro clip bundled for this section yet — stay completely silent.
                setActualSpeakingDucking(false)
                _isSpeaking.value = false
                _currentSubtitle.value = null
            } else {
                // Non-intro feedback without bundled clip yet: keep SFX + caption cleanly.
                _currentSubtitle.value = cleaned
                setActualSpeakingDucking(false)
                _isSpeaking.value = true
                scheduleSubtitleDismiss(durationMs = (cleaned.length * 75L).coerceIn(3000L, 12_000L))
            }
        }
    }

    private fun playNextQueuedAsset() {
        val nextAssetPath = pendingAssetQueue.removeFirstOrNull()
        if (nextAssetPath == null) {
            releaseVoicePlayer()
            setActualSpeakingDucking(false)
            _isSpeaking.value = false
            _currentSubtitle.value = null
            return
        }

        releaseVoicePlayer()
        try {
            val afd = appContext.assets.openFd(nextAssetPath)
            val player = MediaPlayer()
            try {
                player.setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .build()
                )
                player.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                afd.close()
                player.setVolume(1.0f, 1.0f)
                player.setOnCompletionListener { mp ->
                    if (voicePlayer === mp) {
                        releaseVoicePlayer()
                        playNextQueuedAsset()
                    } else {
                        runCatching { mp.release() }
                    }
                }
                player.setOnErrorListener { mp, what, extra ->
                    Log.w(TAG, "MediaPlayer offline clip error: what=$what extra=$extra asset=$nextAssetPath")
                    if (voicePlayer === mp) {
                        releaseVoicePlayer()
                        playNextQueuedAsset()
                    } else {
                        runCatching { mp.release() }
                    }
                    true
                }
                player.prepare()
            } catch (e: Exception) {
                runCatching { afd.close() }
                runCatching { player.release() }
                throw e
            }
            voicePlayer = player
            _isSpeaking.value = true
            setActualSpeakingDucking(true)
            player.start()
        } catch (e: Exception) {
            Log.w(TAG, "Failed to play bundled clip $nextAssetPath", e)
            playNextQueuedAsset()
        }
    }

    private fun speakLocalFallback(text: String) {
        val engine = tts ?: return
        try {
            _isSpeaking.value = true
            setActualSpeakingDucking(true)
            engine.stop()
            engine.setPitch(YOOZI_PITCH)
            engine.setSpeechRate(YOOZI_SPEECH_RATE)
            engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString())
            scheduleSubtitleDismiss(durationMs = (text.length * 90L).coerceIn(4000L, 18000L))
        } catch (e: Exception) {
            Log.e(TAG, "Local fallback TTS failed", e)
            setActualSpeakingDucking(false)
            scheduleSubtitleDismiss(durationMs = 4000L)
        }
    }

    fun openTtsSettings(context: Context) {
        runCatching {
            val intent = Intent("com.android.settings.TTS_SETTINGS").apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        }
    }

    private fun scheduleSubtitleDismiss(durationMs: Long) {
        cancelFallbackTimer()
        val r = Runnable {
            setActualSpeakingDucking(false)
            _isGenerating.value = false
            _isSpeaking.value = false
            _currentSubtitle.value = null
            _voiceError.value = null
        }
        fallbackDismissRunnable = r
        mainHandler.postDelayed(r, durationMs)
    }

    private fun cancelFallbackTimer() {
        fallbackDismissRunnable?.let { mainHandler.removeCallbacks(it) }
        fallbackDismissRunnable = null
    }

    private fun setActualSpeakingDucking(ducking: Boolean) {
        if (isActualAudioSpeaking == ducking) return
        isActualAudioSpeaking = ducking
        onSpeakingChanged(ducking)
    }

    private fun releaseVoicePlayer() {
        voicePlayer?.let { mp ->
            runCatching {
                if (mp.isPlaying) mp.stop()
                mp.release()
            }
        }
        voicePlayer = null
    }

    private fun cancelActiveSpeechOnly() {
        pendingAssetQueue.clear()
        cancelFallbackTimer()
        releaseVoicePlayer()
        runCatching { tts?.stop() }
        setActualSpeakingDucking(false)
        _isGenerating.value = false
    }

    fun stop() {
        cancelActiveSpeechOnly()
        activeSfxPlayers.toList().forEach { mp ->
            runCatching {
                if (mp.isPlaying) mp.stop()
                mp.release()
            }
        }
        activeSfxPlayers.clear()
        _isSpeaking.value = false
        _currentSubtitle.value = null
        _voiceError.value = null
    }

    fun release() {
        stop()
        runCatching { tts?.shutdown() }
        tts = null
    }

    private fun cleanForSpeech(raw: String): String {
        return raw
            .replace("🎉", "")
            .replace("🔥", "")
            .replace("⭐", "")
            .replace("✨", "")
            .replace("💡", "")
            .replace("•", "، ")
            .replace("×", " در ")
            .replace("XP", "امتیاز")
            .replace("«", "")
            .replace("»", "")
            .replace(Regex("\\s+"), " ")
            .trim()
    }
}
