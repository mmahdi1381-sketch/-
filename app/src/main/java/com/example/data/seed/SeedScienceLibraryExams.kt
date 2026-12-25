package com.example.data.seed

import com.example.domain.model.LibraryCategory
import com.example.domain.model.LibraryResource
import com.example.domain.model.SubjectId

/**
 * Chapter review/exam cards and key experiment worksheets from the 1405 Iranian 5th-grade
 * Science textbook (علوم تجربی پنجم دبستان، کد ۵۰۶، چاپ دوازدهم ۱۴۰۵).
 */
object SeedScienceLibraryExams {

    val resources: List<LibraryResource> = listOf(
        // آزمون‌های فصلی (بخش ۱ تا ۴)
        LibraryResource(
            id = "lib_sci_ex_ch1",
            titleFa = "مرور و آزمون بخش ۱: کاوشگری، ماده و نور",
            category = LibraryCategory.EXAMS,
            subjectId = SubjectId.SCIENCE,
            descriptionFa = "جمع‌بندی درس‌های ۱ تا ۳ (زنگ علوم، ماده تغییر می‌کند، رنگین‌کمان).",
            contentPreviewFa = "پس از مرور نکات، از بخش یادگیری علوم دکمهٔ «آزمون» بخش اول را بزن و ۷ سؤال استاندارد را حل کن!",
            highlightsFa = listOf(
                "فرفره‌های چرخان: تکرار ۳ بار آزمایش و ثابت نگه داشتن ارتفاع و جرم",
                "تغییر فیزیکی (جنس ثابت) در برابر تغییر شیمیایی (مادهٔ جدید)",
                "دوغ گازدار: مخلوط اولیه = فیزیکی • گازدار شدن = شیمیایی",
                "منشور، ذره‌بین، کانون عدسی و کاربرد عدسی‌ها"
            ),
            answerKeyFa = "نکته: در آزمایش فرفره، قطعات بریده‌شده را با گیره می‌چسبانیم تا جرم ثابت بماند.",
            durationOrSizeFa = "آزمون بخش ۱ • ۷ سؤال",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_sci_ex_ch2",
            titleFa = "مرور و آزمون بخش ۲: تاریخ زمین و بدن انسان",
            category = LibraryCategory.EXAMS,
            subjectId = SubjectId.SCIENCE,
            descriptionFa = "جمع‌بندی درس‌های ۴ تا ۷ (فسیل‌ها، حرکت بدن، چه خبر ۱ و چه خبر ۲).",
            contentPreviewFa = "همهٔ نکات طلایی فسیل، ماهیچه‌ها، مفصل، مغز و نخاع و پنج حس بدن انسان.",
            highlightsFa = listOf(
                "فسیل در لایه‌های رسوبی: لایه‌های پایین‌تر قدیمی‌ترند",
                "ماهیچه‌های ارادی (دست و پا) در برابر غیرارادی (قلب و معده)",
                "چشم: عنبیّه، مردمک، قرنیه، عدسی، شبکیه و عصب بینایی",
                "گوش (حلزونی)، زبان (بزاق)، بینی (بالای بینی) و پوست (نوک انگشت)"
            ),
            answerKeyFa = "دایناسورها حدود ۶۵ میلیون سال پیش منقرض شدند؛ اثر پای آن‌ها در کرمان کشف شده است.",
            durationOrSizeFa = "آزمون بخش ۲ • ۹ سؤال",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_sci_ex_ch3",
            titleFa = "مرور و آزمون بخش ۳: ماشین‌های ساده",
            category = LibraryCategory.EXAMS,
            subjectId = SubjectId.SCIENCE,
            descriptionFa = "جمع‌بندی درس‌های ۸ و ۹ (کارها آسان می‌شود ۱ و ۲).",
            contentPreviewFa = "تسلط کامل بر هر ۶ ماشین ساده: اهرم، سطح شیب‌دار، گُوِه، پیچ، قرقره و چرخ و محور.",
            highlightsFa = listOf(
                "سه‌دسته اهرم: قیچی (تکیه‌گاه وسط)، فندق‌شکن (جسم وسط)، منگنه (نیرو وسط)",
                "سطح شیب‌دار (جابه‌جایی) در برابر گُوِه (بریدن و کندن: تبر، مُغار، دندان پیش)",
                "پیچ: سطح شیب‌دار مارپیچ • قرقره: جرثقیل و پرچم",
                "چرخ و محور: دستگیرهٔ در، دوچرخه، صندلی چرخ‌دار، چرخ‌وفلک"
            ),
            answerKeyFa = "قاعده: اگر جسم به تکیه‌گاه نزدیک‌تر شود، نیروی کمتری لازم است.",
            durationOrSizeFa = "آزمون بخش ۳ • ۶ سؤال",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_sci_ex_ch4",
            titleFa = "مرور و آزمون بخش ۴: خاک و گیاهان",
            category = LibraryCategory.EXAMS,
            subjectId = SubjectId.SCIENCE,
            descriptionFa = "جمع‌بندی درس‌های ۱۰ تا ۱۲ (خاک باارزش، بکارید و بخورید، از ریشه تا برگ).",
            contentPreviewFa = "مرور سریع تشکیل خاک، انواع خاک، فرسایش، نیازهای گیاه و مسیر آب تا روزنهٔ برگ.",
            highlightsFa = listOf(
                "هر ۱ سانتی‌متر خاک حدود ۲۰۰ سال زمان می‌برد • گیاخاک = برگ پوسیده",
                "نفوذ سریع: ماسه • نگه‌داری آب زیاد: رس • بهترین برای کاشت: خاک باغچه",
                "چهار نیاز گیاه: آب معمولی منظم، خاک باغچه، هوا و نور کافی",
                "تار کشنده (جذب) ← آوند و رگ‌برگ (انتقال) ← روزنهٔ برگ (تنفس)"
            ),
            answerKeyFa = "نکته: بستن روزنه‌های برگ با وازلین باعث پژمردگی برگ می‌شود.",
            durationOrSizeFa = "آزمون بخش ۴ • ۶ سؤال",
            isDownloadable = true
        ),

        // کاربرگ‌های آزمایش و جمع‌بندی علوم ۱۴۰۵
        LibraryResource(
            id = "lib_sci_ws_changes",
            titleFa = "کاربرگ دسته‌بندی تغییرهای فیزیکی و شیمیایی",
            category = LibraryCategory.WORKSHEETS,
            subjectId = SubjectId.SCIENCE,
            descriptionFa = "تمرین صفحه‌های ۱۲ و ۱۶ کتاب علوم پنجم با کلید پاسخ کامل.",
            contentPreviewFa = "تغییرهای زیر را در دو گروه فیزیکی و شیمیایی قرار بده و دلیل خود را بنویس.",
            highlightsFa = listOf(
                "پختن مرغ • تبدیل انگور به سرکه • پوسیدن پارچه • زنگ زدن وسایل آهنی",
                "بریدن پارچه • شکستن لیوان • تراشیدن مداد • آرد کردن گندم",
                "یخ زدن و بخار شدن آب • درست کردن مربا • کوبیدن حبه قند"
            ),
            answerKeyFa = "فیزیکی: بریدن پارچه، شکستن لیوان، تراشیدن مداد، آرد کردن گندم، یخ زدن و بخار شدن، کوبیدن قند | شیمیایی: پختن مرغ، سرکه، مربا، پوسیدن پارچه، زنگ زدن آهن",
            durationOrSizeFa = "کاربرگ درس ۲ • ۲ صفحه",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_sci_ws_senses",
            titleFa = "کاربرگ پنج حس و دستگاه عصبی",
            category = LibraryCategory.WORKSHEETS,
            subjectId = SubjectId.SCIENCE,
            descriptionFa = "مرور مسیر ارسال پیام در چشم، گوش، زبان، بینی و پوست به مغز.",
            contentPreviewFa = "جدول اندام حسی، نوع گیرنده و راه انتقال پیام به مغز را تکمیل کن.",
            highlightsFa = listOf(
                "چشم: مردمک ← عدسی ← شبکیه ← عصب بینایی ← مغز",
                "گوش: لاله ← پرده ← استخوان‌های کوچک ← حلزونی ← عصب شنوایی ← مغز",
                "زبان: حل شدن در بزاق ← برجستگی‌ها ← عصب چشایی ← مغز",
                "بینی (بالای بینی) و پوست (گیرنده‌های لمس، گرما و سرما در نوک انگشت)"
            ),
            answerKeyFa = "پاسخ: جمجمه از مغز و ستون مهره‌ها از نخاع محافظت می‌کنند.",
            durationOrSizeFa = "کاربرگ درس ۵ تا ۷ • ۲ صفحه",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_sci_ws_machines",
            titleFa = "کاربرگ تشخیص انواع اهرم و ماشین ساده",
            category = LibraryCategory.WORKSHEETS,
            subjectId = SubjectId.SCIENCE,
            descriptionFa = "برگرفته از فعالیت جدول صفحه ۶۸ و جمع‌بندی درس ۹ کتاب علوم.",
            contentPreviewFa = "در هر ابزار محل تکیه‌گاه، جسم و نیرو را مشخص کن و نوع ماشین ساده را بنویس.",
            highlightsFa = listOf(
                "دسته ۱ (تکیه‌گاه وسط): قیچی، انبردست، الاکلنگ، میخ‌کش",
                "دسته ۲ (جسم وسط): فندق‌شکن، فرغون، دربازکن",
                "دسته ۳ (نیرو وسط): منگنه، پنس",
                "سایر ماشین‌ها: رمپ (سطح شیب‌دار)، مُغار (گُوِه)، دستگیره در (چرخ و محور)"
            ),
            answerKeyFa = "یادآوری: پیچ روی بدنهٔ خود شیارهای مارپیچ مانند سطوح شیب‌دار کوچک دارد.",
            durationOrSizeFa = "کاربرگ درس ۸ و ۹ • ۲ صفحه",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_sci_ws_soil_plant",
            titleFa = "کاربرگ آزمایش خاک و رشد گیاه عدس",
            category = LibraryCategory.WORKSHEETS,
            subjectId = SubjectId.SCIENCE,
            descriptionFa = "مرور کامل جدول‌های کاوشگری صفحات ۸۴ تا ۹۶ علوم پنجم.",
            contentPreviewFa = "نتیجهٔ آزمایش مقایسهٔ خاک رس، ماسه و باغچه و اثر آب معمولی، مقطر و شور را یادداشت کن.",
            highlightsFa = listOf(
                "آزمایش نفوذ آب: ماسه بیشترین عبور، خاک رس بیشترین نگه‌داری",
                "آزمایش آب: آب معمولی بهترین رشد، آب شور آسیب‌زا",
                "آزمایش هوا و نور: کمبود نور = زرد شدن برگ‌ها",
                "آزمایش ریشه و برگ: تار کشنده، آوند (جعفری در آب‌قند)، روزنه (برگ تره)"
            ),
            answerKeyFa = "بهترین خاک کشاورزی: خاک باغچه (مخلوط مناسب رس، ماسه و گیاخاک/کود).",
            durationOrSizeFa = "کاربرگ درس ۱۰ تا ۱۲ • ۲ صفحه",
            isDownloadable = true
        )
    )
}
