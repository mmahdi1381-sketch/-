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
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File
import java.util.Locale
import java.util.UUID

enum class YooziSfx { WELCOME, CORRECT, WRONG, LESSON }

val LocalYooziVoice = staticCompositionLocalOf<YooziVoiceManager?> { null }

private const val TAG = "YooziVoiceManager"

/**
 * Yoozi's 11-year-old boy voice & sound-effects engine powered by Firebase AI Logic
 * (`gemini-3.8-flash-tts` via `GenerativeBackend.googleAI()`, voice `Fenrir`, Persian `fa-IR`)
 * so natural Persian speech works identically inside both the Android Streaming Emulator and
 * every physical phone!
 *
 * Also plays bundled joyful marimba/bell cues (`res/raw/sfx_yoozi_*.ogg`) via MediaPlayer,
 * caches synthesized voice clips on disk for instant replay, ducks background music ONLY
 * while audio speech is actively playing, and surfaces genuine errors cleanly without hiding them.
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
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private val geminiTts = GeminiTtsClient(appContext)

    private var tts: TextToSpeech? = null
    private var ttsReady: Boolean = false
    private var soundEnabled: Boolean = true
    private var welcomePlayedThisSession: Boolean = false
    private var currentJob: Job? = null
    private var voicePlayer: MediaPlayer? = null
    private var fallbackDismissRunnable: Runnable? = null
    private var isActualAudioSpeaking: Boolean = false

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

    private val _usingCloudVoice = MutableStateFlow(true)
    val usingCloudVoice: StateFlow<Boolean> = _usingCloudVoice.asStateFlow()

    init {
        // Initialize local TTS quietly as an optional offline fallback if device supports Persian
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

    /** Automatically greets the student once per app session when entering Home. */
    fun speakWelcomeOnce(studentName: String? = null) {
        if (welcomePlayedThisSession || !soundEnabled) return
        welcomePlayedThisSession = true
        speakWelcome(studentName)
    }

    fun speakWelcome(studentName: String? = null) {
        if (!soundEnabled) return
        playSfx(YooziSfx.WELCOME)
        val greeting = if (!studentName.isNullOrBlank()) {
            "سلام ${studentName.trim()} جان! به پنجمستان خوش اومدی! " +
                "من یوزی هستم، راهنمای یادگیری تو! " +
                "این‌جا می‌تونی همه‌ی شیش تا کتابِ پایه‌ی پنجم، یعنی ریاضی، علوم، فارسی، مطالعات اجتماعی، " +
                "هدیه‌های آسمان و هنر رو با درسنامه‌های مصور، تمرین‌های تعاملی، بازی و آزمون‌های هیجان‌انگیز " +
                "یاد بگیری و ستاره جمع کنی! بزن بریم با هم ماجراجویی رو شروع کنیم!"
        } else {
            WELCOME_SCRIPT
        }
        speak(greeting, sfx = null)
    }

    fun speakLessonIntro(lessonTitle: String, summary: String? = null) {
        if (!soundEnabled) return
        playSfx(YooziSfx.LESSON)
        val cleanTitle = cleanForSpeech(lessonTitle)
        val text = if (!summary.isNullOrBlank()) {
            "به $cleanTitle خوش اومدی! ${cleanForSpeech(summary)}. بیا با هم یادش بگیریم!"
        } else {
            "به $cleanTitle خوش اومدی! بیا با هم این درس قشنگ رو یاد بگیریم و بعدش تمرینش رو حل کنیم!"
        }
        speak(text, sfx = null)
    }

    fun speakHint(hint: String) {
        if (!soundEnabled) return
        val text = "راهنمایی یوزی: ${cleanForSpeech(hint)}"
        speak(text, sfx = YooziSfx.LESSON)
    }

    fun speakPositiveFeedback(headline: String, subtitle: String? = null, bonusText: String? = null) {
        if (!soundEnabled) return
        playSfx(YooziSfx.CORRECT)
        val parts = listOfNotNull(
            cleanForSpeech(headline),
            subtitle?.let(::cleanForSpeech),
            bonusText?.let(::cleanForSpeech)
        )
        speak(parts.joinToString(" "), sfx = null)
    }

    fun speakCorrectiveFeedback(
        headline: String,
        correctAnswer: String? = null,
        tip: String? = null
    ) {
        if (!soundEnabled) return
        playSfx(YooziSfx.WRONG)
        val parts = buildList {
            add(cleanForSpeech(headline))
            if (!correctAnswer.isNullOrBlank()) {
                add("پاسخ درست: ${cleanForSpeech(correctAnswer)}.")
            }
            if (!tip.isNullOrBlank()) {
                add(cleanForSpeech(tip))
            }
        }
        speak(parts.joinToString(" "), sfx = null)
    }

    fun speakCelebration(title: String, message: String) {
        if (!soundEnabled) return
        playSfx(YooziSfx.WELCOME)
        speak("${cleanForSpeech(title)} ${cleanForSpeech(message)}", sfx = null)
    }

    fun speak(text: String, sfx: YooziSfx? = null) {
        if (!soundEnabled) return
        val cleaned = cleanForSpeech(text)
        if (cleaned.isBlank()) return
        if (sfx != null) playSfx(sfx)

        cancelActiveSpeechOnly()
        _voiceError.value = null
        _currentSubtitle.value = cleaned
        _isGenerating.value = true
        _isSpeaking.value = true
        _usingCloudVoice.value = true
        _hasPersianVoice.value = true

        currentJob = scope.launch {
            try {
                when (val result = geminiTts.synthesize(cleaned)) {
                    is GeminiTtsResult.Success -> {
                        _isGenerating.value = false
                        _voiceError.value = null
                        playVoiceFile(result.audioFile)
                    }
                    is GeminiTtsResult.Error -> {
                        _isGenerating.value = false
                        _voiceError.value = result.message
                        Log.e(TAG, "Cloud TTS error: ${result.message}", result.cause)
                        // If device happens to have an offline Persian voice pack, use it; otherwise keep error visible briefly.
                        if (ttsReady) {
                            _usingCloudVoice.value = false
                            speakLocalFallback(cleaned)
                        } else {
                            _hasPersianVoice.value = false
                            setActualSpeakingDucking(false)
                            scheduleSubtitleDismiss(durationMs = 12_000L)
                        }
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _isGenerating.value = false
                _voiceError.value = e.localizedMessage ?: "خطا در پخش صدای یوزی"
                setActualSpeakingDucking(false)
                scheduleSubtitleDismiss(durationMs = 5000L)
            }
        }
    }

    private fun playVoiceFile(file: File) {
        releaseVoicePlayer()
        try {
            val player = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .build()
                )
                setDataSource(file.absolutePath)
                setVolume(1.0f, 1.0f)
                setOnCompletionListener { mp ->
                    if (voicePlayer === mp) {
                        releaseVoicePlayer()
                    } else {
                        runCatching { mp.release() }
                    }
                    setActualSpeakingDucking(false)
                    _isSpeaking.value = false
                    _currentSubtitle.value = null
                }
                setOnErrorListener { mp, what, extra ->
                    Log.e(TAG, "MediaPlayer voice error: what=$what extra=$extra file=${file.name}")
                    if (voicePlayer === mp) {
                        releaseVoicePlayer()
                    } else {
                        runCatching { mp.release() }
                    }
                    setActualSpeakingDucking(false)
                    _voiceError.value = "پخش فایل صوتی یوزی با خطا مواجه شد."
                    scheduleSubtitleDismiss(durationMs = 4000L)
                    true
                }
                prepare()
            }
            voicePlayer = player
            _isSpeaking.value = true
            setActualSpeakingDucking(true)
            player.start()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to play voice file ${file.name}", e)
            setActualSpeakingDucking(false)
            _voiceError.value = "خطا در اجرای فایل صوتی یوزی."
            scheduleSubtitleDismiss(durationMs = 4000L)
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
        currentJob?.cancel()
        currentJob = null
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
        scope.cancel()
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
