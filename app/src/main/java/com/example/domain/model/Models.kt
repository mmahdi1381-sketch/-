package com.example.domain.model

import androidx.compose.runtime.Immutable

enum class UserRole(val titleFa: String, val subtitleFa: String) {
    STUDENT("دانش‌آموز", "یاد بگیر، بازی کن و ستاره بگیر"),
    PARENT("والدین", "پیگیری پیشرفت و تنظیمات کودک"),
    TEACHER("معلم", "مدیریت کلاس، تمرین و آزمون")
}

enum class SubjectId(val key: String) {
    MATH("math"),
    SCIENCE("science"),
    PERSIAN("persian"),
    SOCIAL("social"),
    HEDIEHA("hedieha"),
    ART("art")
}

enum class LibraryCategory(val titleFa: String) {
    ALL("همه"),
    LESSON_NOTES("درسنامه‌ها"),
    OPEN_BOOK("کتاب باز"),
    WORKSHEETS("کاربرگ‌ها"),
    SAMPLE_QUESTIONS("نمونه سؤالات"),
    VIDEOS("ویدئوهای آموزشی"),
    TEXTBOOK_ANALYSIS("تحلیل کتاب‌های درسی"),
    EXAMS("آزمون‌ها"),
    SUPPLEMENTARY("منابع کمک‌آموزشی")
}

enum class GameMode(val titleFa: String, val subtitleFa: String, val xpReward: Int, val starReward: Int) {
    QUIZ_CHALLENGE("چالش آزمون", "سؤال‌های چهارگزینه‌ای با بازخورد فوری", 40, 15),
    MATH_EXPRESSIONS("چالش عبارات ریاضی", "کسرها، اعشار، درصد و ترتیب عملیات", 50, 20),
    TRUE_FALSE("درست یا نادرست", "سرعت و دقتت را امتحان کن!", 30, 12),
    MEMORY_GAME("بازی حافظه", "جفت‌های آموزشی را پیدا کن", 45, 18),
    WORD_BUILDER("معمای واژه‌ها و علوم", "کلمه علمی یا ادبی را از سرنخ حدس بزن", 45, 18),
    DAILY_CHALLENGE("چالش روزانه", "مأموریت ویژه امروز پنجمستان", 50, 20),
    ADVENTURE_MISSION("مأموریت ماجراجویی", "سفر داستانی در دهکده پنجمستان", 60, 25)
}

@Immutable
data class UserProfile(
    val id: String = "local_student_1",
    val displayName: String = "آرش",
    val grade: String = "پایه پنجم",
    val role: UserRole = UserRole.STUDENT,
    val avatarIndex: Int = 0,
    val isLoggedIn: Boolean = false,
    val onboardingCompleted: Boolean = false,
    val totalXp: Int = 180,
    val totalStars: Int = 48,
    val streakDays: Int = 0,
    val dailyXpToday: Int = 0,
    val dailyStreakGoalXp: Int = DAILY_STREAK_XP_GOAL,
    val dailyStreakAchievedToday: Boolean = false,
    val learningMinutesToday: Int = 25,
    val parentPin: String = "1234",
    val notificationsEnabled: Boolean = true,
    val missionReminderEnabled: Boolean = true,
    val soundEnabled: Boolean = true,
    val largeTextEnabled: Boolean = false,
    val safePrivacyMode: Boolean = true
) {
    val level: Int get() = (totalXp / 150) + 1
    val xpInCurrentLevel: Int get() = totalXp % 150
    val levelProgress: Float get() = (xpInCurrentLevel / 150f).coerceIn(0f, 1f)
    val dailyStreakProgress: Float
        get() = if (dailyStreakGoalXp <= 0) 1f else (dailyXpToday.toFloat() / dailyStreakGoalXp.toFloat()).coerceIn(0f, 1f)
    val remainingXpForStreak: Int
        get() = (dailyStreakGoalXp - dailyXpToday).coerceAtLeast(0)

    companion object {
        const val DAILY_STREAK_XP_GOAL = 50
    }
}

@Immutable
data class SavedAccount(
    val id: String,
    val username: String,
    val displayName: String,
    val grade: String,
    val role: UserRole,
    val avatarIndex: Int,
    val passwordHash: String = "",
    val totalXp: Int = 0,
    val totalStars: Int = 0,
    val streakDays: Int = 0,
    val dailyXpToday: Int = 0,
    val dailyXpDateKey: String = "",
    val lastStreakDateKey: String = "",
    val learningMinutesToday: Int = 0,
    val completedLessonIds: Set<String> = emptySet(),
    val lastActiveMillis: Long = System.currentTimeMillis()
) {
    val hasPassword: Boolean get() = passwordHash.isNotEmpty()
}

@Immutable
data class SubjectModel(
    val id: SubjectId,
    val titleFa: String,
    val descriptionFa: String,
    val mapZoneNameFa: String,
    val chapters: List<ChapterModel>
) {
    val totalLessons: Int get() = chapters.sumOf { it.lessons.size }
}

@Immutable
data class ChapterModel(
    val id: String,
    val subjectId: SubjectId,
    val titleFa: String,
    val lessons: List<LessonModel>
)

@Immutable
data class LessonModel(
    val id: String,
    val subjectId: SubjectId,
    val chapterTitleFa: String,
    val titleFa: String,
    val summaryFa: String,
    val explanationParagraphs: List<String>,
    val keyPointFa: String,
    val mathFormula: String? = null,
    val mathFormulaCaptionFa: String? = null,
    val videoTitleFa: String,
    val videoDurationFa: String,
    val estimatedMinutes: Int,
    val xpReward: Int,
    val starReward: Int,
    val exercisePromptFa: String,
    val exerciseFormula: String? = null,
    val exerciseImageRes: Int? = null,
    val formulaImageRes: Int? = null,
    val formulaImageCaptionFa: String? = null,
    val extraImages: List<Pair<Int, String>> = emptyList(),
    val exerciseOptions: List<String>,
    val correctOptionIndex: Int,
    val exerciseHintFa: String
)

@Immutable
data class QuizQuestion(
    val id: String,
    val subjectId: SubjectId,
    val promptFa: String,
    val mathFormula: String? = null,
    val formulaImageRes: Int? = null,
    val formulaImageCaptionFa: String? = null,
    val chapterTag: String? = null,
    val options: List<String>,
    val correctIndex: Int,
    val explanationFa: String,
    val explanationFormula: String? = null,
    val isTrueFalse: Boolean = false
)

@Immutable
data class WordPuzzleModel(
    val id: String,
    val subjectId: SubjectId,
    val clueFa: String,
    val answerFa: String,
    val letters: List<String>,
    val explanationFa: String
)

@Immutable
data class MissionModel(
    val id: String,
    val titleFa: String,
    val descriptionFa: String,
    val targetCount: Int,
    val currentCount: Int,
    val starReward: Int,
    val xpReward: Int,
    val isDaily: Boolean = true
)

@Immutable
data class AchievementBadge(
    val id: String,
    val titleFa: String,
    val descriptionFa: String,
    val requiredStars: Int = 0,
    val requiredLessons: Int = 0,
    val requiredQuizzes: Int = 0
)

@Immutable
data class MapLocation(
    val id: String,
    val titleFa: String,
    val subtitleFa: String,
    val subjectId: SubjectId?,
    val requiredStarsToUnlock: Int,
    val xFraction: Float,
    val yFraction: Float
)

@Immutable
data class LibraryResource(
    val id: String,
    val titleFa: String,
    val category: LibraryCategory,
    val subjectId: SubjectId,
    val descriptionFa: String,
    val contentPreviewFa: String,
    val highlightsFa: List<String> = emptyList(),
    val sampleFormula: String? = null,
    val formulaImageRes: Int? = null,
    val formulaImageCaptionFa: String? = null,
    val extraImages: List<Pair<Int, String>> = emptyList(),
    val answerKeyFa: String? = null,
    val durationOrSizeFa: String,
    val isDownloadable: Boolean
)

@Immutable
data class StudentProgressSummary(
    val id: String,
    val nameFa: String,
    val gradeFa: String,
    val completedLessons: Int,
    val averageScore: Int,
    val stars: Int,
    val streakDays: Int
)

@Immutable
data class WeeklyChallengeModel(
    val titleFa: String,
    val subtitleFa: String,
    val progress: Int,
    val target: Int,
    val rewardStars: Int
)
