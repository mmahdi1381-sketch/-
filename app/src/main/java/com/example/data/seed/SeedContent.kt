package com.example.data.seed

import com.example.data.local.AppNotificationEntity
import com.example.data.local.TeacherAssignmentEntity
import com.example.domain.model.AchievementBadge
import com.example.domain.model.LessonModel
import com.example.domain.model.LibraryResource
import com.example.domain.model.MapLocation
import com.example.domain.model.QuizQuestion
import com.example.domain.model.StudentProgressSummary
import com.example.domain.model.SubjectId
import com.example.domain.model.SubjectModel
import com.example.domain.model.WordPuzzleModel

/**
 * Aggregator for Panjomestan's modular 5th-grade Iranian curriculum seed data.
 */
object SeedContent {

    val subjects: List<SubjectModel> = listOf(
        SeedMathLessons.mathSubject,
        SeedMathLessons.scienceSubject,
        SeedHumanitiesLessons.persianSubject,
        SeedHumanitiesLessons.socialSubject,
        SeedHumanitiesLessons.hediehaSubject,
        SeedHumanitiesLessons.artSubject
    )

    val allLessons: List<LessonModel>
        get() = subjects.flatMap { subject -> subject.chapters.flatMap { it.lessons } }

    fun subjectById(id: SubjectId): SubjectModel = subjects.first { it.id == id }
    fun lessonById(id: String): LessonModel? = allLessons.find { it.id == id }

    val quizQuestions: List<QuizQuestion> = SeedQuizBank.quizQuestions +
        SeedMathExamsBank.chapterExamQuestions +
        SeedMathExamsExtra.extraChapterExamQuestions +
        SeedMathSciExpansionBank.mathLessonQuestions +
        SeedSocialExamsBank.chapterExamQuestions +
        SeedScienceSocialExamsExtra.extraSocialQuestions +
        SeedPersianSocialExpansionBank.socialLessonQuestions +
        SeedScienceExamsBank.chapterExamQuestions +
        SeedScienceSocialExamsExtra.extraScienceQuestions +
        SeedMathSciExpansionBank.scienceLessonQuestions +
        SeedPersianExamsBank.chapterExamQuestions +
        SeedPersianHediehaExamsExtra.extraPersianQuestions +
        SeedPersianSocialExpansionBank.persianLessonQuestions +
        SeedHediehaExamsBank.chapterExamQuestions +
        SeedPersianHediehaExamsExtra.extraHediehaQuestions +
        SeedHediehaExpansionBank.hediehaLessonQuestions +
        SeedArtExamsBank.chapterExamQuestions
    val mathExpressionQuestions: List<QuizQuestion> = SeedMathExamsBank.fractionImageQuestions +
        SeedQuizBank.mathExpressionQuestions +
        SeedMathExamsExtra.extraMathExpressions
    val fractionImageQuestions: List<QuizQuestion> = SeedMathExamsBank.fractionImageQuestions
    val trueFalseQuestions: List<QuizQuestion> = SeedQuizBank.trueFalseQuestions +
        SeedChallengesExtra.extraTrueFalseQuestions +
        SeedArtExamsBank.trueFalseQuestions
    val memoryDecks: Map<String, List<Pair<String, String>>> = SeedQuizBank.memoryDecks +
        SeedChallengesExtra.extraMemoryDecks
    val memoryPairs: List<Pair<String, String>> = SeedQuizBank.memoryPairs
    val wordPuzzles: List<WordPuzzleModel> = SeedQuizBank.wordPuzzles +
        SeedChallengesExtra.extraWordPuzzles

    private val allChapterTaggedQuestions: List<QuizQuestion>
        get() = SeedMathExamsBank.fractionImageQuestions +
            SeedMathExamsBank.chapterExamQuestions +
            SeedMathExamsExtra.extraChapterExamQuestions +
            SeedMathExamsExtra.extraMathExpressions +
            SeedMathSciExpansionBank.mathLessonQuestions +
            SeedSocialExamsBank.chapterExamQuestions +
            SeedScienceSocialExamsExtra.extraSocialQuestions +
            SeedPersianSocialExpansionBank.socialLessonQuestions +
            SeedScienceExamsBank.chapterExamQuestions +
            SeedScienceSocialExamsExtra.extraScienceQuestions +
            SeedMathSciExpansionBank.scienceLessonQuestions +
            SeedPersianExamsBank.chapterExamQuestions +
            SeedPersianHediehaExamsExtra.extraPersianQuestions +
            SeedPersianSocialExpansionBank.persianLessonQuestions +
            SeedHediehaExamsBank.chapterExamQuestions +
            SeedPersianHediehaExamsExtra.extraHediehaQuestions +
            SeedHediehaExpansionBank.hediehaLessonQuestions +
            SeedArtExamsBank.chapterExamQuestions

    fun questionsForChapter(chapterId: String): List<QuizQuestion> =
        allChapterTaggedQuestions.filter { it.chapterTag == chapterId }.distinctBy { it.id }

    fun questionsForLesson(lessonId: String): List<QuizQuestion> =
        allChapterTaggedQuestions.filter { it.id == "exp_$lessonId" || it.id.startsWith("${lessonId}_") }

    val mapLocations: List<MapLocation> = listOf(
        MapLocation(
            id = "game_plaza",
            titleFa = "میدان بازی",
            subtitleFa = "۷ بازی و چالش جذاب آموزشی",
            subjectId = null,
            requiredStarsToUnlock = 0,
            xFraction = 0.46f,
            yFraction = 0.85f
        ),
        MapLocation(
            id = "persian_library",
            titleFa = "کتابخانه فارسی",
            subtitleFa = "۶ فصل و ۱۷ درس کامل: آفرینش، دانایی، ایران من و علم",
            subjectId = SubjectId.PERSIAN,
            requiredStarsToUnlock = 0,
            xFraction = 0.28f,
            yFraction = 0.64f
        ),
        MapLocation(
            id = "math_tower",
            titleFa = "ریاضی‌کده",
            subtitleFa = "کسر، اعشار، درصد، مساحت و حجم",
            subjectId = SubjectId.MATH,
            requiredStarsToUnlock = 20,
            xFraction = 0.74f,
            yFraction = 0.48f
        ),
        MapLocation(
            id = "science_forest",
            titleFa = "جنگل علوم",
            subtitleFa = "۱۲ درس کامل: ماده، نور، فسیل، بدن، ماشین و گیاه",
            subjectId = SubjectId.SCIENCE,
            requiredStarsToUnlock = 35,
            xFraction = 0.25f,
            yFraction = 0.42f
        ),
        MapLocation(
            id = "social_land",
            titleFa = "سرزمین مطالعات",
            subtitleFa = "۵ فصل و ۲۱ درس: جامعه، ایران، جهان و تاریخ",
            subjectId = SubjectId.SOCIAL,
            requiredStarsToUnlock = 60,
            xFraction = 0.72f,
            yFraction = 0.21f
        ),
        MapLocation(
            id = "hedieha_garden",
            titleFa = "باغ هدیه‌ها",
            subtitleFa = "۴ بخش و ۱۷ درس کامل: قرآن، پیامبران، اخلاق و امامان",
            subjectId = SubjectId.HEDIEHA,
            requiredStarsToUnlock = 0,
            xFraction = 0.50f,
            yFraction = 0.33f
        ),
        MapLocation(
            id = "art_workshop",
            titleFa = "کارگاه هنر",
            subtitleFa = "رنگ‌ها، تقارن و صنایع دستی ایران",
            subjectId = SubjectId.ART,
            requiredStarsToUnlock = 80,
            xFraction = 0.27f,
            yFraction = 0.16f
        )
    )

    val achievements: List<AchievementBadge> = listOf(
        AchievementBadge("first_step", "اولین گام", "اولین درس پنجمستان را کامل کن", requiredLessons = 1),
        AchievementBadge("star_hunter", "شکارچی ستاره", "حداقل ۵۰ ستاره جمع کن", requiredStars = 50),
        AchievementBadge("quiz_hero", "قهرمان آزمون", "۲ آزمون یا بازی را به پایان برسان", requiredQuizzes = 2),
        AchievementBadge("explorer", "ماجراجوی دانا", "۳ درس متفاوت را یاد بگیر", requiredLessons = 3),
        AchievementBadge("math_wizard", "استاد ریاضی‌کده", "۵ درس یا بازی را با موفقیت تمام کن", requiredLessons = 5),
        AchievementBadge("gold_scholar", "دانشمند طلایی", "۱۰۰ ستاره در پنجمستان به دست آور", requiredStars = 100),
        AchievementBadge("village_master", "استاد پنجمستان", "۸ درس و ۳ آزمون را تمام کن", requiredLessons = 8, requiredQuizzes = 3)
    )

    val libraryResources: List<LibraryResource> = SeedLibraryContent.libraryResources

    val demoStudents: List<StudentProgressSummary> = listOf(
        StudentProgressSummary("st1", "آرش محمدی", "پنجم الف", 11, 92, 95, 5),
        StudentProgressSummary("st2", "سارا رضایی", "پنجم الف", 15, 96, 130, 8),
        StudentProgressSummary("st3", "پارسا کریمی", "پنجم الف", 8, 81, 64, 3),
        StudentProgressSummary("st4", "مهسا نوری", "پنجم ب", 13, 90, 112, 6)
    )

    val initialNotifications: List<AppNotificationEntity> = listOf(
        AppNotificationEntity(
            titleFa = "محتوای جدید پنجم ابتدایی!",
            messageFa = "درسنامه‌ها، کاربرگ‌ها، آزمون‌ها و بازی چالش عبارات ریاضی با فرمول‌های استاندارد اضافه شد.",
            type = "content"
        ),
        AppNotificationEntity(
            titleFa = "مأموریت روزانه یوزی!",
            messageFa = "امروز یک درس یاد بگیر و یک آزمون حل کن تا ۲۰ ستاره جایزه بگیری.",
            type = "mission"
        ),
        AppNotificationEntity(
            titleFa = "چالش هفتگی پنجمستان",
            messageFa = "این هفته ۵ فعالیت آموزشی انجام بده و نشان دانایی را باز کن!",
            type = "challenge"
        )
    )

    val initialAssignments: List<TeacherAssignmentEntity> = listOf(
        TeacherAssignmentEntity(
            titleFa = "کاربرگ جمع و تفریق کسرها و اعشار",
            subjectFa = "ریاضی",
            classNameFa = "کلاس پنجم الف",
            dueDateFa = "چهارشنبه این هفته",
            typeFa = "کاربرگ"
        ),
        TeacherAssignmentEntity(
            titleFa = "آزمون آزمایشی فصل نور و فسیل‌ها",
            subjectFa = "علوم",
            classNameFa = "کلاس پنجم الف",
            dueDateFa = "شنبه هفته آینده",
            typeFa = "آزمون"
        )
    )

    val avatarLabels = listOf(
        "یوزی آبی",
        "یوزی طلایی",
        "یوزی فیروزه‌ای",
        "یوزی نارنجی"
    )
}
