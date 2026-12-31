package com.example.data.seed

import com.example.domain.model.LibraryCategory
import com.example.domain.model.LibraryResource
import com.example.domain.model.QuizQuestion
import com.example.domain.model.SubjectId

/**
 * Chapter-by-chapter exam bank & library sample questions for 5th-grade Art (هنر).
 * Covers both chapters (art_ch1, art_ch2) and all 3 lessons completely.
 */
object SeedArtExamsBank {

    val chapterExamQuestions: List<QuizQuestion> = listOf(
        // ─── فصل اول: جادوی رنگ‌ها و تقارن (art_ch1) ───
        QuizQuestion(
            id = "art_ch1_q1",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch1",
            promptFa = "کدام مجموعه فقط شامل سه رنگ اصلی است؟",
            options = listOf("سبز، نارنجی، بنفش", "قرمز، زرد، آبی", "سفید، سیاه، خاکستری", "صورتی، قهوه‌ای، سبز"),
            correctIndex = 1,
            explanationFa = "قرمز، زرد و آبی رنگ‌های اصلی هستند و از ترکیب هیچ رنگ دیگری ساخته نمی‌شوند."
        ),
        QuizQuestion(
            id = "art_ch1_q2",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch1",
            promptFa = "از ترکیب مساوی دو رنگ اصلی «زرد» و «آبی» کدام رنگ فرعی ساخته می‌شود؟",
            options = listOf("سبز", "نارنجی", "بنفش", "سرمه‌ای"),
            correctIndex = 0,
            explanationFa = "زرد و آبی با هم رنگ فرعی سبز را می‌سازند."
        ),
        QuizQuestion(
            id = "art_ch1_q3",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch1",
            promptFa = "اگر رنگ «قرمز» و «زرد» را با هم ترکیب کنیم، چه رنگی به دست می‌آید؟",
            options = listOf("بنفش", "سبز", "نارنجی", "خاکستری"),
            correctIndex = 2,
            explanationFa = "از ترکیب قرمز و زرد، رنگ گرم و پرانرژی نارنجی ساخته می‌شود."
        ),
        QuizQuestion(
            id = "art_ch1_q4",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch1",
            promptFa = "کدام گروه شامل «رنگ‌های گرم» است که حس انرژی و شادی می‌دهند؟",
            options = listOf("آبی، سبز، بنفش", "قرمز، نارنجی، زرد", "سفید، آبی، خاکستری", "سبز، آبی، نیلی"),
            correctIndex = 1,
            explanationFa = "قرمز، نارنجی و زرد یادآور خورشید و آتش هستند و رنگ گرم نام دارند."
        ),
        QuizQuestion(
            id = "art_ch1_q5",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch1",
            promptFa = "رنگ‌های سرد مانند آبی، سبز و بنفش بیشتر چه حسی را در نقاشی منتقل می‌کنند؟",
            options = listOf("آرامش و خنکی", "هیجان و گرما", "تندی و عصبانیت", "سرعت و حرکت شدید"),
            correctIndex = 0,
            explanationFa = "رنگ‌های سرد یادآور آب، آسمان و جنگل‌اند و حس آرامش می‌دهند."
        ),
        QuizQuestion(
            id = "art_ch1_q6",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch1",
            promptFa = "در چرخهٔ رنگ، به رنگ‌هایی که دقیقاً روبه‌روی هم قرار دارند چه می‌گویند؟",
            options = listOf("رنگ‌های اصلی", "رنگ‌های تکراری", "رنگ‌های مکمل", "رنگ‌های خنثی"),
            correctIndex = 2,
            explanationFa = "رنگ‌های روبه‌رو در چرخهٔ رنگ (مثل آبی و نارنجی، قرمز و سبز) مکمل یکدیگرند."
        ),
        QuizQuestion(
            id = "art_ch1_q7",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch1",
            promptFa = "مکمل رنگ «قرمز» در چرخهٔ رنگ کدام رنگ فرعی است؟",
            options = listOf("نارنجی", "بنفش", "سبز", "زرد"),
            correctIndex = 2,
            explanationFa = "سبز از ترکیب دو رنگ اصلی دیگر (آبی + زرد) ساخته می‌شود و روبه‌روی قرمز قرار دارد."
        ),
        QuizQuestion(
            id = "art_ch1_q8",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch1",
            promptFa = "یک مستطیل که مربع نیست چند خط تقارن دارد؟",
            options = listOf("۱ خط", "۲ خط", "۳ خط", "۴ خط"),
            correctIndex = 1,
            explanationFa = "مستطیل غیرمربع تنها ۲ خط تقارن دارد که از وسط ضلع‌های روبه‌رو می‌گذرند."
        ),
        QuizQuestion(
            id = "art_ch1_q9",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch1",
            promptFa = "کدام شکل در کاشی‌کاری ایرانی دقیقاً ۴ خط تقارن دارد؟",
            options = listOf("مربع", "مستطیل کشیده", "مثلث مختلف‌الاضلاع", "متوازی‌الاضلاع"),
            correctIndex = 0,
            explanationFa = "مربع دو خط تقارن از وسط اضلاع و دو خط تقارن از روی قطرها (جمعاً ۴ خط) دارد."
        ),
        QuizQuestion(
            id = "art_ch1_q10",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch1",
            promptFa = "اگر شکلی را از روی خط تقارن تا کنیم چه اتفاقی می‌افتد؟",
            options = listOf("دو نیمه دقیقاً روی هم منطبق می‌شوند", "دو نیمه اندازهٔ متفاوتی دارند", "شکل به سه بخش تقسیم می‌شود", "هیچ بخشی روی هم نمی‌افتد"),
            correctIndex = 0,
            explanationFa = "خط تقارن شکل را به دو نیمهٔ کاملاً مساوی و هم‌شکل تقسیم می‌کند."
        ),
        QuizQuestion(
            id = "art_ch1_q11",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch1",
            promptFa = "رنگ‌های سفید، سیاه و خاکستری در کدام دسته قرار می‌گیرند؟",
            options = listOf("رنگ‌های اصلی", "رنگ‌های فرعی", "رنگ‌های خنثی", "رنگ‌های مکمل زرد"),
            correctIndex = 2,
            explanationFa = "سفید، سیاه و خاکستری رنگ‌های خنثی هستند و برای روشن یا تیره کردن رنگ‌ها به کار می‌روند."
        ),
        QuizQuestion(
            id = "art_ch1_q12",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch1",
            promptFa = "هنرمندان ایرانی در کاشی‌کاری مساجد و بناهای کهن بیشتر از کدام نقوش استفاده می‌کنند؟",
            options = listOf("اشکال هندسی متقارن و ستاره‌ها", "فقط خطوط نامنظم", "اعداد انگلیسی", "شکل‌های بدون نظم"),
            correctIndex = 0,
            explanationFa = "پیوند هنر و هندسه با نقوش ستاره‌ای و چندضلعی‌های متقارن ویژگی زیبای کاشی‌کاری ایران است."
        ),

        // ─── فصل دوم: صنایع دستی ایران (art_ch2) ───
        QuizQuestion(
            id = "art_ch2_q1",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch2",
            promptFa = "کدام شهر در استان همدان یکی از مشهورترین مراکز سفالگری ایران است؟",
            options = listOf("کاشان", "لالجین", "شیراز", "یزد"),
            correctIndex = 1,
            explanationFa = "شهر لالجین همدان به‌عنوان پایتخت سفال ایران شهرت جهانی دارد."
        ),
        QuizQuestion(
            id = "art_ch2_q2",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch2",
            promptFa = "برای محکم و مقاوم شدن ظروف سفالی بعد از شکل دادن با گل رس، چه کاری انجام می‌دهند؟",
            options = listOf("آن‌ها را در یخچال می‌گذارند", "در کورهٔ مخصوص حرارت می‌دهند", "روی آن‌ها آب سرد می‌ریزند", "در سایه زیر خاک پنهان می‌کنند"),
            correctIndex = 1,
            explanationFa = "حرارت کوره باعث پخته شدن گل رس و استحکام ظروف سفالی می‌شود."
        ),
        QuizQuestion(
            id = "art_ch2_q3",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch2",
            promptFa = "هنر زیبای «میناکاری» بیشتر به کدام شهر ایران شهرت دارد؟",
            options = listOf("اصفهان", "تبریز", "لالجین", "بوشهر"),
            correctIndex = 0,
            explanationFa = "میناکاری روی مس با رنگ‌های آبی و فیروزه‌ای یکی از نمادهای هنر اصفهان است."
        ),
        QuizQuestion(
            id = "art_ch2_q4",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch2",
            promptFa = "کدام شهرها به‌خاطر بافت فرش‌های دستباف نفیس در جهان مشهور هستند؟",
            options = listOf("کاشان و تبریز", "بندرعباس و چابهار", "رشت و انزلی", "کیش و قشم"),
            correctIndex = 0,
            explanationFa = "فرش دستباف کاشان، تبریز، اصفهان و کرمان از افتخارات صنایع دستی ایران هستند."
        ),
        QuizQuestion(
            id = "art_ch2_q5",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch2",
            promptFa = "هنر ظریف «خاتم‌کاری» با کنار هم قرار دادن تکه‌های کوچک چوب و فلز بیشتر در کدام شهر رایج است؟",
            options = listOf("شیراز", "لالجین", "سنندج", "اردبیل"),
            correctIndex = 0,
            explanationFa = "خاتم‌کاری شیراز و اصفهان یکی از دقیق‌ترین هنرهای چوبی ایران است."
        ),
        QuizQuestion(
            id = "art_ch2_q6",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch2",
            promptFa = "مادهٔ اصلی و اولیه برای ساخت ظروف سفالی کدام است؟",
            options = listOf("فلز آهن", "پلاستیک", "خاک و گل رس", "کاغذ مقوا"),
            correctIndex = 2,
            explanationFa = "سفالگر با ورز دادن خاک و گل رس مرطوب روی چرخ سفالگری ظرف می‌سازد."
        ),
        QuizQuestion(
            id = "art_ch2_q7",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch2",
            promptFa = "کدام هنر از قدیمی‌ترین هنرهای دست‌ساز بشر به شمار می‌رود؟",
            options = listOf("سفالگری", "عکاسی دیجیتال", "طراحی رایانه‌ای", "چاپ سه‌بعدی"),
            correctIndex = 0,
            explanationFa = "انسان‌های کهن هزاران سال پیش برای نگهداری آب و غذا ظروف سفالی می‌ساختند."
        ),
        QuizQuestion(
            id = "art_ch2_q8",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch2",
            promptFa = "در هنرهای دستی مانند قالی‌بافی و میناکاری چه ویژگی‌هایی در هنرمند اهمیت دارد؟",
            options = listOf("شتابزدگی و بی‌دقتی", "صبر، دقت و خلاقیت", "استفاده از رنگ تیره فقط", "کپی‌برداری بدون فکر"),
            correctIndex = 1,
            explanationFa = "آثار اصیل صنایع دستی با حوصله، دقت فراوان و ذوق هنری آفریده می‌شوند."
        ),
        QuizQuestion(
            id = "art_ch2_q9",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch2",
            promptFa = "رنگ آبی فیروزه‌ای در کدام‌یک از هنرهای ایرانی بیشتر دیده می‌شود؟",
            options = listOf("کاشی‌کاری و میناکاری", "آهنگری صنعتی", "سنگ‌تراشی ساده", "بافت حصیر بی‌رنگ"),
            correctIndex = 0,
            explanationFa = "کاشی‌های فیروزه‌ای مساجد و ظروف میناکاری اصفهان با آبی فیروزه‌ای شناخته می‌شوند."
        ),
        QuizQuestion(
            id = "art_ch2_q10",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch2",
            promptFa = "خرید و نگهداری صنایع دستی ایران چه فایده‌ای دارد؟",
            options = listOf("حمایت از هنرمندان و زنده نگه داشتن فرهنگ بومی", "فقط سنگین کردن اتاق", "از بین بردن هنرهای قدیمی", "کاهش مهارت‌های دستی"),
            correctIndex = 0,
            explanationFa = "صنایع دستی هویت فرهنگی و تاریخی شهرهای ایران را نسل به نسل منتقل می‌کنند."
        )
    )

    val trueFalseQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "art_tf1",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch1",
            promptFa = "درست یا نادرست: رنگ سبز یک رنگ اصلی است که از ترکیب هیچ رنگی ساخته نمی‌شود.",
            options = listOf("درست", "نادرست"),
            correctIndex = 1,
            explanationFa = "نادرست! سبز یک رنگ فرعی است که از ترکیب زرد و آبی ساخته می‌شود.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "art_tf2",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch1",
            promptFa = "درست یا نادرست: مربع ۴ خط تقارن دارد.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "درست! مربع دو خط تقارن از وسط اضلاع و دو خط تقارن روی قطرها دارد.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "art_tf3",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch2",
            promptFa = "درست یا نادرست: شهر لالجین در استان همدان یکی از مهم‌ترین مراکز سفالگری ایران است.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "درست! سفال لالجین شهرت ملی و جهانی دارد.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "art_tf4",
            subjectId = SubjectId.ART,
            chapterTag = "art_ch2",
            promptFa = "درست یا نادرست: ظروف سفالی بدون پختن در کوره محکم‌تر و ضدآب‌تر می‌شوند.",
            options = listOf("درست", "نادرست"),
            correctIndex = 1,
            explanationFa = "نادرست! ظروف سفالی باید در کوره پخته شوند تا محکم و بادوام شوند.",
            isTrueFalse = true
        )
    )

    val libraryResources: List<LibraryResource> = listOf(
        LibraryResource(
            id = "lib_exam_art_ch1",
            titleFa = "آزمون فصل ۱ هنر: جادوی رنگ‌ها و تقارن",
            category = LibraryCategory.EXAMS,
            subjectId = SubjectId.ART,
            descriptionFa = "۱۲ سؤال چهارگزینه‌ای از ترکیب رنگ‌های اصلی و فرعی، رنگ مکمل و خط تقارن.",
            contentPreviewFa = "مرور کامل دو درس فصل اول کتاب فرهنگ و هنر پایه پنجم.",
            highlightsFa = listOf(
                "سؤال ۱: سه رنگ اصلی کدام‌اند؟",
                "سؤال ۲: از ترکیب آبی و زرد چه رنگی به دست می‌آید؟",
                "سؤال ۳: مستطیل غیرمربع چند خط تقارن دارد؟"
            ),
            answerKeyFa = "پاسخ: ۱) قرمز، زرد، آبی  ۲) سبز  ۳) ۲ خط تقارن",
            durationOrSizeFa = "۰.۷ مگابایت • ۱۲ سؤال",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_sq_art_1",
            titleFa = "نمونه سؤال صنایع دستی ایران (هنر پنجم)",
            category = LibraryCategory.SAMPLE_QUESTIONS,
            subjectId = SubjectId.ART,
            descriptionFa = "سؤالات آشنایی با سفال لالجین، میناکاری اصفهان، قالی‌بافی و خاتم‌کاری شیراز.",
            contentPreviewFa = "پاسخنامه تشریحی برای مرور سریع فصل دوم کارگاه هنر پنجمستان.",
            highlightsFa = listOf(
                "سؤال ۱: مادهٔ اصلی ساخت سفال چیست؟",
                "سؤال ۲: هنر میناکاری به کدام شهر مشهور است؟",
                "سؤال ۳: دو شهر مشهور قالی‌بافی ایران را نام ببر"
            ),
            answerKeyFa = "پاسخ: ۱) گل رس  ۲) اصفهان  ۳) کاشان و تبریز",
            durationOrSizeFa = "۰.۶ مگابایت • ۱۰ سؤال",
            isDownloadable = true
        )
    )
}
