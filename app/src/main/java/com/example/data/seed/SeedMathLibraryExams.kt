package com.example.data.seed

import com.example.R
import com.example.domain.model.LibraryCategory
import com.example.domain.model.LibraryResource
import com.example.domain.model.SubjectId

/**
 * Textbook-authentic worksheets & chapter review exams (Chapters 1–7, Math 1405 کد ۵۰۵)
 * featuring cropped fraction addition/subtraction expressions from the PDF.
 */
object SeedMathLibraryExams {

    val resources: List<LibraryResource> = listOf(
        LibraryResource(
            id = "lib_frac_cropped_ws",
            titleFa = "کاربرگ تصویری جمع و تفریق کسرها (برش مستقیم از کتاب)",
            category = LibraryCategory.WORKSHEETS,
            subjectId = SubjectId.MATH,
            descriptionFa = "تمرین‌های کار در کلاس و تمرین ۱ صفحات ۴۷ تا ۵۲ کتاب ریاضی پنجم به صورت تصویر اصلی تا کسرها هرگز بهم نریزند!",
            contentPreviewFa = "ابتدا تمرین‌های داخل تصاویر برش‌خورده را روی کاغذ حل کن و سپس پاسخنامهٔ پایین را باز کن و جوابت را بررسی کن.",
            highlightsFa = listOf(
                "صفحه ۴۷: شش تمرین جمع و تفریق کسرهای ناهم‌مخرج",
                "صفحه ۵۱ (کار در کلاس): پنج تمرین جمع و تفریق عدد مخلوط",
                "صفحه ۵۱ (تمرین ۱): هشت تمرین ترکیبی با قرض گرفتن",
                "صفحه ۵۲ (تمرین ۶): کشف روش نادرست"
            ),
            formulaImageRes = R.drawable.img_frac_p47_kar,
            formulaImageCaptionFa = "کار در کلاس صفحه ۴۷ کتاب ریاضی پنجم (چاپ ۱۴۰۵)",
            extraImages = listOf(
                R.drawable.img_frac_p51_kar to "کار در کلاس صفحه ۵۱: جمع و تفریق عددهای مخلوط",
                R.drawable.img_frac_p51_tamrin1 to "تمرین ۱ صفحه ۵۱: هشت تمرین کامل",
                R.drawable.img_frac_p52_tamrin6 to "تمرین ۶ صفحه ۵۲: کدام روش اشتباه است؟"
            ),
            answerKeyFa = "پاسخ صفحه ۴۷: 11/30، 1 4/15، 1 7/20، 1 17/24، 3 5/6 | پاسخ تمرین ۶ صفحه ۵۲: روش وسطی اشتباه است!",
            durationOrSizeFa = "تصاویر اصلی کتاب • ۴ برگ",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_math_ex_ch1",
            titleFa = "مرور و آزمون فصل ۱: عددنویسی و الگوها",
            category = LibraryCategory.EXAMS,
            subjectId = SubjectId.MATH,
            descriptionFa = "جمع‌بندی صفحات ۱۲ تا ۳۹ شامل میلیارد، عددهای مرکّب و الگوهای مثلثی و مربعی.",
            contentPreviewFa = "پیشنهاد یوزی: بعد از مرور این خلاصه، دکمهٔ «آزمون فصل» را در بخش یادگیری ریاضی بزن!",
            highlightsFa = listOf(
                "۱۰ تا صد میلیون = ۱ میلیارد (۹ صفر)",
                "جمع و تفریق ساعت و دقیقه با پایه ۶۰ انجام می‌شود",
                "عددهای مثلثی: ۱، ۳، ۶، ۱۰، ۱۵ | عددهای مربعی: ۱، ۴، ۹، ۱۶، ۲۵"
            ),
            sampleFormula = "2h 45m + 1h 35m = 4h 20m | 6 × 6 = 36",
            answerKeyFa = "مثال: ۱ میلیارد − ۴۰۰ میلیون = ۶۰۰ میلیون",
            durationOrSizeFa = "آزمون فصل ۱ • ۵ سؤال",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_math_ex_ch2",
            titleFa = "مرور و آزمون فصل ۲: کسر (با تصاویر کتاب)",
            category = LibraryCategory.EXAMS,
            subjectId = SubjectId.MATH,
            descriptionFa = "مرور کامل صفحات ۴۰ تا ۷۷: کسر بزرگ‌تر از واحد، جمع و تفریق عدد مخلوط، ضرب و تقسیم.",
            contentPreviewFa = "در این فصل با ابن حصار (مبتکر خط کسری!) و روش‌های مختلف جمع و تفریق و ضرب عددهای مخلوط آشنا شدی.",
            highlightsFa = listOf(
                "مثال‌های حل‌شده صفحه ۴۹ (دو روش بدون قرض گرفتن)",
                "روش تبدیل به کسر بزرگ‌تر از واحد در تفریق و ضرب",
                "تقسیم عدد بر کسر واحد: تعداد برش‌ها در کل واحدها"
            ),
            formulaImageRes = R.drawable.img_frac_p49_ex4,
            formulaImageCaptionFa = "صفحه ۴۹: دو روش جمع دو عدد مخلوط ناهم‌مخرج",
            extraImages = listOf(
                R.drawable.img_frac_p49_ex3 to "صفحه ۴۹: تفریق دو عدد مخلوط هم‌مخرج",
                R.drawable.img_frac_p74_pair to "صفحه ۷۴: رابطهٔ جمع و تفریق کسرها"
            ),
            answerKeyFa = "تست: 2 1/2 × 1 1/3 = 5/2 × 4/3 = 20/6 = 3 1/3",
            durationOrSizeFa = "آزمون فصل ۲ • ۱۱ سؤال",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_math_ex_ch3",
            titleFa = "مرور و آزمون فصل ۳: نسبت، تناسب و درصد",
            category = LibraryCategory.EXAMS,
            subjectId = SubjectId.MATH,
            descriptionFa = "خلاصهٔ صفحات ۷۸ تا ۱۰۳: نسبت، سرعت، نسبت‌های مساوی، جدول تناسب و درصد.",
            contentPreviewFa = "در نوشتن نسبت ترتیب خیلی مهم است و در تناسب، همهٔ ستون‌ها با یک عامل مشترک ضرب یا تقسیم می‌شوند.",
            highlightsFa = listOf(
                "نسبت مساوی فقط با ضرب و تقسیم ساخته می‌شود",
                "محیط مربع با ضلع آن متناسب است، مساحت نه!",
                "درصد یعنی نسبت از ۱۰۰"
            ),
            sampleFormula = "[3/4] = [75/100] = 75% | 20% × 150 = 30",
            answerKeyFa = "پاسخ: ۲۰٪ تخفیف روی ۱۰۰ هزار تومان برابر ۲۰ هزار تومان است.",
            durationOrSizeFa = "آزمون فصل ۳ • ۴ سؤال",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_math_ex_ch4",
            titleFa = "مرور و آزمون فصل ۴: تقارن و چندضلعی‌ها",
            category = LibraryCategory.EXAMS,
            subjectId = SubjectId.MATH,
            descriptionFa = "مرور صفحات ۱۰۴ تا ۱۲۹: تقارن محوری، مرکزی، زاویه و نیمساز و مجموع زاویه‌ها.",
            contentPreviewFa = "مجموع زاویه‌های مثلث ۱۸۰° و چهارضلعی ۳۶۰° است. متوازی‌الاضلاع تقارن مرکزی دارد اما تقارن محوری ندارد.",
            highlightsFa = listOf(
                "خط تقارن: مربع ۴، مستطیل ۲، لوزی ۲، مثلث متساوی‌الاضلاع ۳",
                "نیمساز زاویه را دقیقاً نصف می‌کند",
                "دوران تقارن مرکزی: ۱۸۰ درجه"
            ),
            sampleFormula = "Triangle: 180° | Quadrilateral: 360°",
            answerKeyFa = "مثال: زاویهٔ چهارم چهارضلعی با زوایای ۹۰°، ۹۰° و ۱۲۰° برابر ۶۰° است.",
            durationOrSizeFa = "آزمون فصل ۴ • ۴ سؤال",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_math_ex_ch5",
            titleFa = "مرور و آزمون فصل ۵: عددهای اعشاری",
            category = LibraryCategory.EXAMS,
            subjectId = SubjectId.MATH,
            descriptionFa = "مرور صفحات ۱۳۰ تا ۱۵۷: دهم، صدم، هزارم، جمع، تفریق و ضرب اعشاری.",
            contentPreviewFa = "در جمع و تفریق ممیزها را هم‌ستون کن؛ در ضرب، تعداد رقم‌های اعشار دو عدد را بشمار!",
            highlightsFa = listOf(
                "۱ سانتی‌متر = ۰.۰۱ متر | ۱ گرم = ۰.۰۰۱ کیلوگرم",
                "ضرب در ۱۰، ۱۰۰، ۱۰۰۰: ممیز ۱، ۲، ۳ رقم به راست می‌رود",
                "اثر دانشمند ایرانی غیاث‌الدین جمشید کاشانی"
            ),
            sampleFormula = "5.00 − 2.35 = 2.65 | 0.4 × 0.3 = 0.12",
            answerKeyFa = "تست: 0.6 × 0.5 = 0.30 = 0.3",
            durationOrSizeFa = "آزمون فصل ۵ • ۴ سؤال",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_math_ex_ch6",
            titleFa = "مرور و آزمون فصل ۶: اندازه‌گیری",
            category = LibraryCategory.EXAMS,
            subjectId = SubjectId.MATH,
            descriptionFa = "مرور صفحات ۱۵۸ تا ۱۸۵: مساحت لوزی و ذوزنقه، محیط دایره، حجم و گنجایش.",
            contentPreviewFa = "واحد مساحت مربع (cm²)، واحد حجم مکعب (cm³) و هر ۱ لیتر برابر ۱۰۰۰ سانتی‌متر مکعب است.",
            highlightsFa = listOf(
                "لوزی: (قطر بزرگ × قطر کوچک) ÷ ۲",
                "ذوزنقه: ((قاعده کوچک + بزرگ) × ارتفاع) ÷ ۲",
                "دایره: قطر × ۳.۱۴ | مکعب مستطیل: طول × عرض × ارتفاع"
            ),
            sampleFormula = "C = d × 3.14 | 1 L = 1,000 cm³ = 1,000 mL",
            answerKeyFa = "تست: گنجایش مکعب به ضلع ۱۰ سانتی‌متر دقیقاً ۱ لیتر است.",
            durationOrSizeFa = "آزمون فصل ۶ • ۴ سؤال",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_math_ex_ch7",
            titleFa = "مرور و آزمون فصل ۷: آمار و احتمال",
            category = LibraryCategory.EXAMS,
            subjectId = SubjectId.MATH,
            descriptionFa = "مرور صفحات ۱۸۶ تا ۲۰۷: نمودارها، میانگین، احتمال و بازی عادلانه.",
            contentPreviewFa = "نمودار خط شکسته برای تغییرات در طول زمان و نمودار دایره‌ای برای نمایش سهم درصد از کل مناسب است.",
            highlightsFa = listOf(
                "میانگین = مجموع داده‌ها ÷ تعداد داده‌ها",
                "واژه‌های احتمال: حتمی، بیشتر، برابر، کمتر، ناممکن",
                "بازی عادلانه: شانس برد همهٔ بازیکنان برابر است"
            ),
            sampleFormula = "Average = (10 + 12 + 14 + 16 + 18) ÷ 5 = 14",
            answerKeyFa = "تست: احتمال آمدن عدد فرد در پرتاب تاس ۳ از ۶ یا یک‌دوم (۵۰٪) است.",
            durationOrSizeFa = "آزمون فصل ۷ • ۴ سؤال",
            isDownloadable = true
        )
    )
}
