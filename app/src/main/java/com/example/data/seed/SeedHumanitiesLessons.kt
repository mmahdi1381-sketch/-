package com.example.data.seed

import com.example.domain.model.ChapterModel
import com.example.domain.model.LessonModel
import com.example.domain.model.SubjectId
import com.example.domain.model.SubjectModel

object SeedHumanitiesLessons {

    val persianSubject = SubjectModel(
        id = SubjectId.PERSIAN,
        titleFa = "فارسی",
        descriptionFa = "کامل کتاب ۱۴۰۵: ۶ فصل و ۱۷ درس از ستایش و آفرینش تا نام‌آوران، راه زندگی، علم و عمل و نیایش",
        mapZoneNameFa = "کتابخانه فارسی",
        chapters = SeedPersianChapters1to3.chapters + SeedPersianChapters4to6.chapters
    )

    val socialSubject = SubjectModel(
        id = SubjectId.SOCIAL,
        titleFa = "مطالعات اجتماعی",
        descriptionFa = "کامل کتاب ۱۴۰۵: ۵ فصل و ۲۱ درس از زندگی اجتماعی و سرزمین ما تا تاریخ اسلام و ایران",
        mapZoneNameFa = "سرزمین مطالعات",
        chapters = SeedSocialChapters1to3.chapters + SeedSocialChapters4to5.chapters
    )

    val hediehaSubject = SubjectModel(
        id = SubjectId.HEDIEHA,
        titleFa = "هدیه‌های آسمان",
        descriptionFa = "کامل کتاب ۱۴۰۵: ۴ بخش و ۱۷ درس از دسته‌گلی از آسمان تا امامان سامرا، انقلاب و یوم‌الفصل",
        mapZoneNameFa = "باغ هدیه‌ها",
        chapters = SeedHediehaChapters1to2.chapters + SeedHediehaChapters3to4.chapters
    )

    val artSubject = SubjectModel(
        id = SubjectId.ART,
        titleFa = "هنر",
        descriptionFa = "رنگ‌های اصلی و مکمل، تقارن، صنایع دستی و کاردستی‌های خلاق",
        mapZoneNameFa = "کارگاه هنر",
        chapters = listOf(
            ChapterModel(
                id = "art_ch1",
                subjectId = SubjectId.ART,
                titleFa = "فصل اول: جادوی رنگ‌ها و تقارن",
                lessons = listOf(
                    LessonModel(
                        id = "art_l1",
                        subjectId = SubjectId.ART,
                        chapterTitleFa = "فصل اول: جادوی رنگ‌ها و تقارن",
                        titleFa = "رنگ‌های اصلی، فرعی و مکمل",
                        summaryFa = "ترکیب رنگ‌ها و شناخت رنگ‌های گرم، سرد و متضاد.",
                        explanationParagraphs = listOf(
                            "سه رنگ اصلی قرمز، آبی و زرد هستند که از ترکیب هیچ رنگ دیگری ساخته نمی‌شوند.",
                            "با ترکیب دو رنگ اصلی، رنگ فرعی به دست می‌آید: سبز (آبی+زرد)، نارنجی (قرمز+زرد)، بنفش (آبی+قرمز).",
                            "رنگ‌های گرم (قرمز، نارنجی، زرد) حس انرژی و شادی دارند و رنگ‌های سرد (آبی، سبز، بنفش) آرامش‌بخش‌اند."
                        ),
                        keyPointFa = "در چرخهٔ رنگ، رنگ‌هایی که روبه‌روی هم قرار دارند مکمل یکدیگرند.",
                        videoTitleFa = "پالت جادویی کارگاه هنر",
                        videoDurationFa = "۰۳:۵۰ دقیقه",
                        estimatedMinutes = 7,
                        xpReward = 30,
                        starReward = 10,
                        exercisePromptFa = "از ترکیب رنگ‌های آبی و قرمز چه رنگی به دست می‌آید؟",
                        exerciseOptions = listOf("سبز", "نارنجی", "بنفش", "قهوه‌ای"),
                        correctOptionIndex = 2,
                        exerciseHintFa = "رنگ گل یاس و بادمجان!"
                    ),
                    LessonModel(
                        id = "art_l2_sym",
                        subjectId = SubjectId.ART,
                        chapterTitleFa = "فصل اول: جادوی رنگ‌ها و تقارن",
                        titleFa = "تقارن و نقوش هندسی در کاشی‌کاری",
                        summaryFa = "پیوند شیرین هنر ایرانی و هندسه در مساجد و بناهای کهن.",
                        explanationParagraphs = listOf(
                            "در طرح‌های متقارن، اگر شکل را از روی خط تقارن تا کنیم، دو نیمه دقیقاً روی هم منطبق می‌شوند.",
                            "هنرمندان ایرانی در فرش‌بافی، کاشی‌کاری و منبت‌کاری از اشکال هندسی مانند مربع، ستاره و چندضلعی استفاده می‌کنند.",
                            "می‌توانی با کاغذهای رنگی و تا کردن، کاردستی‌های زیبای متقارن بسازی."
                        ),
                        keyPointFa = "مربع ۴ خط تقارن دارد و مستطیل (غیر مربع) ۲ خط تقارن دارد.",
                        videoTitleFa = "طراحی کاشی فیروزه‌ای با یوزی",
                        videoDurationFa = "۰۴:۲۰ دقیقه",
                        estimatedMinutes = 7,
                        xpReward = 30,
                        starReward = 11,
                        exercisePromptFa = "یک شکل مربع چند خط تقارن دارد؟",
                        exerciseOptions = listOf("۲ خط", "۳ خط", "۴ خط", "۶ خط"),
                        correctOptionIndex = 2,
                        exerciseHintFa = "دو خط از وسط اضلاع و دو خط از روی قطرها."
                    )
                )
            ),
            ChapterModel(
                id = "art_ch2",
                subjectId = SubjectId.ART,
                titleFa = "فصل دوم: صنایع دستی ایران",
                lessons = listOf(
                    LessonModel(
                        id = "art_l3_craft",
                        subjectId = SubjectId.ART,
                        chapterTitleFa = "فصل دوم: صنایع دستی ایران",
                        titleFa = "سفالگری، قالی‌بافی و میناکاری",
                        summaryFa = "آشنایی با هنرهای دست‌ساز شهرهای گوناگون ایران.",
                        explanationParagraphs = listOf(
                            "سفالگری یکی از کهن‌ترین هنرهای بشر است که از گل رس و حرارت کوره برای ساخت ظروف زیبا استفاده می‌کند.",
                            "میناکاری اصفهان، فرش کاشان و تبریز، سفال لالجین همدان و خاتم‌کاری شیراز از افتخارات صنایع دستی ایران هستند.",
                            "هر یک از این هنرها صبر، دقت و خلاقیت هنرمند را نشان می‌دهند."
                        ),
                        keyPointFa = "شهر لالجین در استان همدان یکی از مهم‌ترین مراکز سفالگری ایران است.",
                        videoTitleFa = "سفر به کارگاه سفالگری و رنگ",
                        videoDurationFa = "۰۵:۰۰ دقیقه",
                        estimatedMinutes = 7,
                        xpReward = 30,
                        starReward = 11,
                        exercisePromptFa = "مادهٔ اصلی برای ساخت ظروف سفالی کدام است؟",
                        exerciseOptions = listOf("شیشه", "خاک و گل رس", "فلز مس", "پلاستیک"),
                        correctOptionIndex = 1,
                        exerciseHintFa = "در کوره پخته می‌شود تا محکم شود."
                    )
                )
            )
        )
    )
}
