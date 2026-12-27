package com.example.audio

import android.content.Context
import android.util.Log

/**
 * Resolves Yoozi's Persian phrases to bundled offline audio clips inside
 * `app/src/main/assets/yoozi_voice/`.
 *
 * Scans the asset directory once on first use and supports `.ogg`, `.m4a`,
 * `.mp3`, and `.wav` files (in priority order). Because clips are matched by
 * normalized text and ID, dropping newly generated files into
 * `app/src/main/assets/yoozi_voice/` and rebuilding activates them automatically
 * with zero code changes.
 */
class YooziAudioCatalog(context: Context) {

    companion object {
        private const val TAG = "YooziAudioCatalog"
        private const val VOICE_ASSET_DIR = "yoozi_voice"
        private val SUPPORTED_EXTENSIONS = listOf("ogg", "m4a", "mp3", "wav")

        const val CLIP_WELCOME_MAIN = "yoozi_welcome_main"
        const val CLIP_LESSON_INTRO_GENERIC = "lesson_intro_generic"
        const val CLIP_HINT_GENERIC = "hint_generic"
        const val CLIP_GAME_MEMORY_RETRY = "game_memory_retry"

        private val EXACT_CLIP_TEXTS: List<Pair<String, String>> = listOf(
            // Welcome, game, generic lesson & hint
            CLIP_WELCOME_MAIN to "سلام! به پنجمستان خوش اومدی! من یوزی هستم، راهنمای یادگیری تو! این‌جا می‌تونی همه‌ی شیش تا کتابِ پایه‌ی پنجم، یعنی ریاضی، علوم، فارسی، مطالعات اجتماعی، هدیه‌های آسمان و هنر رو با درسنامه‌های مصور، تمرین‌های تعاملی، بازی و آزمون‌های هیجان‌انگیز یاد بگیری و ستاره جمع کنی! بزن بریم با هم ماجراجویی رو شروع کنیم!",
            CLIP_GAME_MEMORY_RETRY to "جای این دو کارت رو به خاطر بسپار و دوباره تلاش کن!",
            CLIP_LESSON_INTRO_GENERIC to "بیا با هم این درس قشنگ رو یاد بگیریم و بعدش تمرینش رو حل کنیم!",
            CLIP_HINT_GENERIC to "راهنمایی یوزی آماده است! نکته پایین صفحه رو با دقت بخون تا راحت جواب بدی.",

            // General praises (8)
            "praise_01" to "هورا! دقیقاً درست زدی!",
            "praise_02" to "ایول نابغه‌ی پنجمی!",
            "praise_03" to "آفرین! یوزی برات دست و هورا زد!",
            "praise_04" to "فوق‌العاده بود! می‌درخشی!",
            "praise_05" to "بی‌نظیر! همین‌جوری ادامه بده!",
            "praise_06" to "هزار آفرین! هوش و دقتت عالیه!",
            "praise_07" to "درستِ درست! یه ستاره به افتخارت!",
            "praise_08" to "چه پاسخ قشنگی! یوزی کلی ذوق کرد!",

            // Streaks (4)
            "streak_2" to "دوبل درخشان! ادامه بده قهرمان!",
            "streak_3" to "هت‌تریک! ۳ پاسخ درست پیاپی!",
            "streak_4" to "۴ پاسخ درست پشت سر هم! طوفان هوش!",
            "streak_5_plus" to "کمبو افسانه‌ای! پشت سر هم ترکوندی!",

            // Subject praises (18)
            "math_praise_1" to "محاسبه‌گرِ تیزبین!",
            "math_praise_2" to "ذهن ریاضی‌ات فوق‌العاده کار می‌کنه!",
            "math_praise_3" to "کسر و عددها رو قشنگ بلدی!",
            "science_praise_1" to "دانشمندِ کنجکاو و کاوشگر!",
            "science_praise_2" to "عین یه پژوهشگر درست فکر کردی!",
            "science_praise_3" to "راز طبیعت و آزمایش رو خوب شناختی!",
            "persian_praise_1" to "ادیبِ خوش‌سخن و دقیق!",
            "persian_praise_2" to "واژه‌ها و مفهوم متن رو عالی فهمیدی!",
            "persian_praise_3" to "قلم و فهم ادبی‌ات بی‌نظیره!",
            "social_praise_1" to "جهانگرد و تاریخ‌دانِ باهوش!",
            "social_praise_2" to "ایران و جهان رو خوب می‌شناسی!",
            "social_praise_3" to "دقتت در مسائل اجتماعی عالیه!",
            "hedieha_praise_1" to "دل‌پاک، دانا و خوش‌فکر!",
            "hedieha_praise_2" to "پیام زیبای درس رو خیلی خوب گرفتی!",
            "hedieha_praise_3" to "آفرین به این دقت و ادب!",
            "art_praise_1" to "هنرمندِ خلاق و خوش‌سلیقه!",
            "art_praise_2" to "چشم هنرمندانه‌ات دقیق کار کرد!",
            "art_praise_3" to "رنگ و نقش رو فوق‌العاده تشخیص دادی!",

            // General corrective (5)
            "fix_01" to "اشکالی نداره قهرمان، الان یادش می‌گیریم!",
            "fix_02" to "نزدیک بود! بیا این نکته رو باهم مرور کنیم",
            "fix_03" to "هر اشتباه، یه پله برای یادگیری بهتره!",
            "fix_04" to "آفرین که تلاش کردی! حالا درستش رو ببین",
            "fix_05" to "یوزی کنارتِ تا این سؤال رو کامل یاد بگیری!",

            // Subject corrective (12)
            "math_fix_1" to "راهنمایی اصلاحی: اول صورت و مخرج کسر یا جای ممیز اعشار رو دوباره با دقت بررسی کن و محاسبه رو مرحله‌به‌مرحله انجام بده.",
            "math_fix_2" to "راهنمایی اصلاحی: اگه عددها بزرگ بود، سؤال رو به بخش‌های کوچیک‌تر بشکن و آخرش پاسخت رو با منطق مسئله چک کن.",
            "science_fix_1" to "راهنمایی اصلاحی: به آزمایش کتاب و اتفاق‌های واقعی اطراف خودت فکر کن؛ علت و نتیجه همیشه با هم رابطه‌ی مستقیم دارن.",
            "science_fix_2" to "راهنمایی اصلاحی: یک بار دیگه مقایسه کن چه چیزی تغییر کرد و چه چیزهایی ثابت موندن.",
            "persian_fix_1" to "راهنمایی اصلاحی: جمله‌ی اصلی درس یا بیت شعر رو آرام در ذهنت بخون و به معنی کلمه‌های کلیدی دقت کن.",
            "persian_fix_2" to "راهنمایی اصلاحی: پیام اصلی داستان و نقش کلمه‌ها در جمله همیشه سرنخِ پاسخ درست هستند.",
            "social_fix_1" to "راهنمایی اصلاحی: نقشه ایران، موقعیت جغرافیایی یا ترتیب تاریخی رویداد رو در ذهنت مرور کن.",
            "social_fix_2" to "راهنمایی اصلاحی: به کلیدواژه‌ی سؤال (مکان، شغل، راه یا دوره‌ی تاریخی) بیشتر دقت کن.",
            "hedieha_fix_1" to "راهنمایی اصلاحی: به رفتار نیک و پیام اصلی داستان درس فکر کن؛ هدیه‌های آسمان همیشه راه مهربانی و درستی رو نشون می‌ده.",
            "hedieha_fix_2" to "راهنمایی اصلاحی: اسم شخصیت‌های داستان و آموزه‌ی اصلی اون رو یک‌بار دیگه در ذهنت زنده کن.",
            "art_fix_1" to "راهنمایی اصلاحی: ترکیب رنگ‌های اصلی و فرعی یا محور تقارن طرح رو دوباره در ذهنت تصور کن.",
            "art_fix_2" to "راهنمایی اصلاحی: به شکل، رنگ و جنس اثر هنری بیشتر توجه کن تا راحت‌تر تشخیصش بدی.",

            // Bonus (4)
            "bonus_exercise" to "جایزه ویژه تمرین مال تو شد!",
            "bonus_combo_5" to "۵ امتیاز جایزه‌ی کمبو گرفتی!",
            "bonus_combo_10" to "۱۰ امتیاز جایزه‌ی کمبو گرفتی!",
            "bonus_combo_15" to "۱۵ امتیاز جایزه‌ی کمبو گرفتی!",

            // Celebrations (8)
            "lesson_done_review" to "مرور عالی بود!",
            "lesson_done_master" to "شاهکار! درس و تمرین کامل شد!",
            "lesson_done_hero" to "آفرین قهرمان!",
            "quiz_end_perfect" to "نمره‌ی کامل! تو بی‌رقیبی!",
            "quiz_end_great" to "درخشش عالی! قهرمان آزمون!",
            "quiz_end_combo" to "آفرین به این کمبو عالی!",
            "quiz_end_good" to "خوب پیش رفتی! یوزی بهت افتخار می‌کنه",
            "quiz_end_retry" to "تلاش ارزشمندی بود! دوباره امتحان کن"
        )

        private val STREAK_FIVE_PLUS_REGEX = Regex("کمبو\\s*\\d+\\s*تایی.*افسان")
        private val QUIZ_COMBO_REGEX = Regex("آفرین\\s*به\\s*این\\s*کمبو")
        private val BONUS_COMBO_REGEX = Regex("(5|10|15)\\s*امتیاز\\s*جایز")

        private val TRAILING_PUNCT_REGEX = Regex("[!.،؟:؛]+$")
        private val MULTI_SPACE_REGEX = Regex("\\s+")

        private val NORMALIZED_TEXT_TO_ID: Map<String, String> =
            EXACT_CLIP_TEXTS.associate { (id, text) -> normalizeKey(text) to id }

        /**
         * Normalizes Persian text for resilient lookup across ZWNJ, Arabic/Persian letter
         * variants, Persian/Arabic numerals, emojis, and minor punctuation differences.
         */
        fun normalizeKey(raw: String): String {
            val sb = StringBuilder(raw.length)
            for (ch in raw) {
                when (ch) {
                    '\u200c', '\u200b', '\u200f', '\ufeff' -> Unit
                    'ي' -> sb.append('ی')
                    'ك' -> sb.append('ک')
                    in '۰'..'۹' -> sb.append(('0' + (ch - '۰')))
                    in '٠'..'٩' -> sb.append(('0' + (ch - '٠')))
                    else -> sb.append(ch)
                }
            }
            return sb.toString()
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
                .replace(MULTI_SPACE_REGEX, " ")
                .trim()
                .replace(TRAILING_PUNCT_REGEX, "")
                .trim()
        }
    }

    private val assetManager = context.applicationContext.assets

    private val availableClipsById: Map<String, String> by lazy {
        loadAvailableClips()
    }

    private fun loadAvailableClips(): Map<String, String> {
        val files = try {
            assetManager.list(VOICE_ASSET_DIR).orEmpty()
        } catch (e: Exception) {
            Log.w(TAG, "Unable to list assets/$VOICE_ASSET_DIR", e)
            return emptyMap()
        }
        val found = mutableMapOf<String, Pair<Int, String>>()
        for (fileName in files) {
            val dotIndex = fileName.lastIndexOf('.')
            if (dotIndex <= 0 || dotIndex >= fileName.lastIndex) continue
            val clipId = fileName.substring(0, dotIndex)
            val ext = fileName.substring(dotIndex + 1).lowercase()
            val priority = SUPPORTED_EXTENSIONS.indexOf(ext)
            if (priority < 0) continue

            val existing = found[clipId]
            if (existing == null || priority < existing.first) {
                found[clipId] = priority to "$VOICE_ASSET_DIR/$fileName"
            }
        }
        return found.mapValues { it.value.second }.also {
            Log.i(TAG, "Indexed ${it.size} bundled Yoozi voice clip(s) from assets/$VOICE_ASSET_DIR")
        }
    }

    fun bundledClipCount(): Int = availableClipsById.size

    fun hasAnyBundledClips(): Boolean = availableClipsById.isNotEmpty()

    /** Returns the bundled asset path for a specific [clipId], or null if not yet bundled. */
    fun assetPathForId(clipId: String): String? = availableClipsById[clipId]

    /** Resolves a Persian phrase (including dynamic welcome/streak/combo patterns) to a clip ID. */
    fun resolveClipId(rawText: String): String? {
        val key = normalizeKey(rawText)
        if (key.isEmpty()) return null

        NORMALIZED_TEXT_TO_ID[key]?.let { return it }

        return when {
            key.contains("به پنجمستان خوش اومدی") -> CLIP_WELCOME_MAIN
            STREAK_FIVE_PLUS_REGEX.containsMatchIn(key) -> "streak_5_plus"
            QUIZ_COMBO_REGEX.containsMatchIn(key) -> "quiz_end_combo"
            else -> {
                val comboMatch = BONUS_COMBO_REGEX.find(key)
                if (comboMatch != null) {
                    "bonus_combo_${comboMatch.groupValues[1]}"
                } else {
                    null
                }
            }
        }
    }

    /** Resolves a list of spoken phrases to ordered bundled asset paths (skipping missing ones). */
    fun resolveAssetPaths(texts: List<String>, fallbackClipId: String? = null): List<String> {
        val paths = mutableListOf<String>()
        for (raw in texts) {
            val id = resolveClipId(raw) ?: continue
            val path = assetPathForId(id) ?: continue
            if (paths.lastOrNull() != path) {
                paths.add(path)
            }
        }
        if (paths.isEmpty() && fallbackClipId != null) {
            assetPathForId(fallbackClipId)?.let { paths.add(it) }
        }
        return paths
    }

    /** Future Phase 2 helper: prefers `lesson_intro_<lessonId>` and falls back to generic intro. */
    fun resolveLessonIntro(lessonId: String): String? =
        assetPathForId("lesson_intro_$lessonId") ?: assetPathForId(CLIP_LESSON_INTRO_GENERIC)

    /** Future Phase 2 helper: prefers `lesson_hint_<lessonId>` and falls back to generic hint. */
    fun resolveLessonHint(lessonId: String): String? =
        assetPathForId("lesson_hint_$lessonId") ?: assetPathForId(CLIP_HINT_GENERIC)
}
