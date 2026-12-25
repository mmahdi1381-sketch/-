package com.example.data.seed

import com.example.domain.model.LibraryCategory
import com.example.domain.model.LibraryResource
import com.example.domain.model.SubjectId

/**
 * Expanded sample exam questions (نمونه سؤالات) for all 5 official 1405 5th-grade textbooks.
 */
object SeedSampleQuestionsLibrary {

    val resources: List<LibraryResource> = listOf(
        // ─── ریاضی (+۳ نمونه سؤال) ───
        LibraryResource(
            id = "lib_sq_math_1",
            titleFa = "نمونه سؤال کسرها و عددهای مخلوط",
            category = LibraryCategory.SAMPLE_QUESTIONS,
            subjectId = SubjectId.MATH,
            descriptionFa = "سؤالات امتحانی فصل دوم ریاضی پنجم همراه با حل گام‌به‌گام.",
            contentPreviewFa = "مرور جمع و تفریق کسرهای ناهم‌مخرج، قرض گرفتن از عدد صحیح، ضرب و تقسیم کسرها.",
            highlightsFa = listOf(
                "سؤال ۱: عدد مخلوط ۳ و دوپنجم را به کسر تبدیل کن",
                "سؤال ۲: حاصل جمع دوپنجم و یک‌سوم را به دست آور",
                "سؤال ۳: حاصل تقسیم ۳ بر یک‌چهارم چند است؟"
            ),
            sampleFormula = "[3 2/5] = [17/5]   |   [2/5] + [1/3] = [11/15]   |   3 ÷ [1/4] = 12",
            answerKeyFa = "پاسخ: ۱) هفده‌پنجم  ۲) یازده‌پانزدهم  ۳) ۱۲",
            durationOrSizeFa = "۱.۱ مگابایت • ۴ صفحه",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_sq_math_2",
            titleFa = "نمونه سؤال اعشار، درصد و نسبت",
            category = LibraryCategory.SAMPLE_QUESTIONS,
            subjectId = SubjectId.MATH,
            descriptionFa = "سؤالات پرتکرار امتحانات کلاسی از فصل‌های ۳ و ۵ کتاب ریاضی.",
            contentPreviewFa = "تمرین تبدیل کسر به درصد و اعشار، تخفیف فروشگاهی، نسبت‌های مساوی و ضرب اعشاری.",
            highlightsFa = listOf(
                "سؤال ۱: ۱۵ درصد از ۲۰۰ چقدر می‌شود؟",
                "سؤال ۲: حاصل ۱۰ منهای ۳.۴۵ را محاسبه کن",
                "سؤال ۳: حاصل ضرب ۰.۲ در ۰.۳ چند است؟"
            ),
            sampleFormula = "15% × 200 = 30   |   10.00 − 3.45 = 6.55   |   0.2 × 0.3 = 0.06",
            answerKeyFa = "پاسخ: ۱) ۳۰  ۲) ۶.۵۵  ۳) ۰.۰۶",
            durationOrSizeFa = "۱.۲ مگابایت • ۴ صفحه",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_sq_math_3",
            titleFa = "نمونه سؤال نوبت دوم ریاضی (هندسه، حجم و آمار)",
            category = LibraryCategory.SAMPLE_QUESTIONS,
            subjectId = SubjectId.MATH,
            descriptionFa = "آزمون جامع پایانی با پاسخنامه دقیق از فصل‌های ۴، ۶ و ۷.",
            contentPreviewFa = "شامل خط تقارن، مجموع زاویهٔ چندضلعی‌ها، مساحت ذوزنقه و لوزی، محیط دایره، حجم و میانگین.",
            highlightsFa = listOf(
                "سؤال ۱: مساحت ذوزنقه با قاعده‌های ۵ و ۹ و ارتفاع ۶ را بیاب",
                "سؤال ۲: حجم مکعبی به ضلع ۵ سانتی‌متر چند سانتی‌متر مکعب است؟",
                "سؤال ۳: میانگین اعداد ۱۰، ۱۲، ۱۴، ۱۶ و ۱۸ کدام است؟"
            ),
            sampleFormula = "A = ((5 + 9) × 6) ÷ 2 = 42 cm²   |   V = 5 × 5 × 5 = 125 cm³",
            answerKeyFa = "پاسخ: ۱) ۴۲ سانتی‌متر مربع  ۲) ۱۲۵ سانتی‌متر مکعب  ۳) ۱۴",
            durationOrSizeFa = "۱.۵ مگابایت • ۵ صفحه",
            isDownloadable = true
        ),

        // ─── علوم تجربی (+۳ نمونه سؤال) ───
        LibraryResource(
            id = "lib_sq_sci_1",
            titleFa = "نمونه سؤال نوبت اول علوم (درس ۱ تا ۶)",
            category = LibraryCategory.SAMPLE_QUESTIONS,
            subjectId = SubjectId.SCIENCE,
            descriptionFa = "سؤالات مفهومی و آزمایشگاهی از کاوشگری، ماده، نور، فسیل و بدن انسان.",
            contentPreviewFa = "طراحی‌شده دقیقاً مطابق فعالیت‌ها و «فکر کنید» های کتاب علوم تجربی چاپ ۱۴۰۵.",
            highlightsFa = listOf(
                "سؤال ۱: دو تغییر فیزیکی و دو تغییر شیمیایی مثال بزن",
                "سؤال ۲: چرا بخش‌های سخت بدن بیشتر فسیل می‌شوند؟",
                "سؤال ۳: کدام قسمت استخوانی از مغز و کدام از نخاع محافظت می‌کند؟"
            ),
            answerKeyFa = "حل قند و تا کردن کاغذ (فیزیکی) / سوختن و پختن (شیمیایی) • جمجمه از مغز و ستون مهره‌ها از نخاع",
            durationOrSizeFa = "۱.۳ مگابایت • ۴ صفحه",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_sq_sci_2",
            titleFa = "نمونه سؤال ماشین‌های ساده و اهرم‌ها (درس ۸ و ۹)",
            category = LibraryCategory.SAMPLE_QUESTIONS,
            subjectId = SubjectId.SCIENCE,
            descriptionFa = "تشخیص محل تکیه‌گاه، جسم و نیرو و مقایسهٔ گوه، پیچ و سطح شیب‌دار.",
            contentPreviewFa = "شامل سؤالات جای‌خالی، طبقه‌بندی ابزارهای روزمره و سؤالات کاربردی.",
            highlightsFa = listOf(
                "سؤال ۱: قیچی، فندق‌شکن و منگنه را بر اساس جای تکیه‌گاه، جسم و نیرو گروه‌بندی کن",
                "سؤال ۲: تفاوت کاربرد «گوه» و «سطح شیب‌دار» چیست؟",
                "سؤال ۳: در الاکلنگ، فرد سنگین‌تر باید کجا بنشیند تا تعادل برقرار شود؟"
            ),
            answerKeyFa = "قیچی (تکیه‌گاه وسط)، فندق‌شکن (جسم وسط)، منگنه (نیرو وسط) • فرد سنگین‌تر نزدیک‌تر به تکیه‌گاه",
            durationOrSizeFa = "۱.۰ مگابایت • ۳ صفحه",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_sq_sci_3",
            titleFa = "نمونه سؤال نوبت دوم علوم (خاک و گیاهان)",
            category = LibraryCategory.SAMPLE_QUESTIONS,
            subjectId = SubjectId.SCIENCE,
            descriptionFa = "مرور کامل درس‌های ۱۰ تا ۱۲: تشکیل خاک، گیاخاک، تار کشنده و روزنه.",
            contentPreviewFa = "پرسش‌های امتحانی همراه با کلید دقیق مطابق صفحات ۸۰ تا ۱۰۴ کتاب علوم ۱۴۰۵.",
            highlightsFa = listOf(
                "سؤال ۱: برای تشکیل ۱ سانتی‌متر خاک چند سال زمان لازم است؟",
                "سؤال ۲: دو راه جلوگیری از فرسایش خاک نام ببر",
                "سؤال ۳: وظیفهٔ تار کشنده، آوند و روزنه چیست؟"
            ),
            answerKeyFa = "حدود ۲۰۰ سال • درخت‌کاری و جلوگیری از چرای بی‌رویه • جذب آب، انتقال آب، تبادل هوا",
            durationOrSizeFa = "۱.۲ مگابایت • ۴ صفحه",
            isDownloadable = true
        ),

        // ─── فارسی (+۲ نمونه سؤال) ───
        LibraryResource(
            id = "lib_sq_per_1",
            titleFa = "نمونه سؤال نوبت اول فارسی پنجم",
            category = LibraryCategory.SAMPLE_QUESTIONS,
            subjectId = SubjectId.PERSIAN,
            descriptionFa = "درک مطلب، معنی شعر، هم‌خانواده، متضاد و نشانه‌های نگارشی فصل‌های ۱ تا ۳.",
            contentPreviewFa = "مرور کامل درس‌های تماشاخانه، فضل خدا، رازی، بازرگان و پسران، چنار و کدوبن و سرود ملی.",
            highlightsFa = listOf(
                "سؤال ۱: نهاد، گزاره و فعل را در «خورشید در آسمان می‌درخشد.» مشخص کن",
                "سؤال ۲: دو هم‌خانواده برای واژهٔ «شُکر» بنویس",
                "سؤال ۳: پیام داستان «بازرگان و پسران» چیست؟"
            ),
            answerKeyFa = "نهاد: خورشید، فعل: می‌درخشد • شاکر و تشکر • اتحاد و همدلی",
            durationOrSizeFa = "۱.۱ مگابایت • ۴ صفحه",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_sq_per_2",
            titleFa = "نمونه سؤال نوبت دوم فارسی پنجم",
            category = LibraryCategory.SAMPLE_QUESTIONS,
            subjectId = SubjectId.PERSIAN,
            descriptionFa = "آرایهٔ تشبیه، زمان فعل، صفت، املا و ضرب‌المثل از فصل‌های ۴ تا ۶.",
            contentPreviewFa = "سؤالات متنوع تشریحی و چهارگزینه‌ای از نام‌آوران، راه زندگی و علم و عمل.",
            highlightsFa = listOf(
                "سؤال ۱: زمان فعل «خواهند رفت» چیست؟",
                "سؤال ۲: معنی ضرب‌المثل «نابرده رنج، گنج میسّر نمی‌شود» را بنویس",
                "سؤال ۳: در «درختِ تنومند»، کدام کلمه صفت است؟"
            ),
            answerKeyFa = "آینده (مستقبل) • موفقیت با تلاش به دست می‌آید • تنومند",
            durationOrSizeFa = "۱.۲ مگابایت • ۴ صفحه",
            isDownloadable = true
        ),

        // ─── مطالعات اجتماعی (+۲ نمونه سؤال) ───
        LibraryResource(
            id = "lib_sq_soc_1",
            subjectId = SubjectId.SOCIAL,
            category = LibraryCategory.SAMPLE_QUESTIONS,
            titleFa = "نمونه سؤال نوبت اول مطالعات اجتماعی",
            descriptionFa = "سؤالات امتحانی فصل‌های ۱ و ۲: ارتباط، همدلی، جمعیت، آب، صنعت و قوه‌های کشور.",
            contentPreviewFa = "مرور نکات مهم ارتباط کلامی و غیرکلامی، توزیع جمعیت و نحوهٔ ادارهٔ کشور.",
            highlightsFa = listOf(
                "سؤال ۱: دو نشانهٔ ارتباط غیرکلامی را نام ببر",
                "سؤال ۲: دو استان پرجمعیت در شمال ایران را بنویس",
                "سؤال ۳: وظیفهٔ سه قوهٔ مقننه، مجریه و قضاییه چیست؟"
            ),
            answerKeyFa = "لبخند و حالت چهره • گیلان و مازندران • وضع قانون، اجرای قانون، رسیدگی به شکایت‌ها",
            durationOrSizeFa = "۱.۰ مگابایت • ۴ صفحه",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_sq_soc_2",
            subjectId = SubjectId.SOCIAL,
            category = LibraryCategory.SAMPLE_QUESTIONS,
            titleFa = "نمونه سؤال حرکت‌های زمین و تاریخ ایران پس از اسلام",
            descriptionFa = "پرسش‌های منتخب از فصل‌های ۳، ۴ و ۵ مطالعات اجتماعی پنجم.",
            contentPreviewFa = "شامل حرکت وضعی و انتقالی، همسایه‌های ایران، مکه و مدینه، سامانیان و سلجوقیان.",
            highlightsFa = listOf(
                "سؤال ۱: تفاوت حرکت وضعی و انتقالی زمین را بنویس",
                "سؤال ۲: نام قدیمی شهر مدینه چه بود؟",
                "سؤال ۳: مؤسس مدارس نظامیه در عهد سلجوقیان که بود؟"
            ),
            answerKeyFa = "وضعی ۲۴ ساعت (شب و روز)، انتقالی ۱ سال (فصل‌ها) • یثرب • خواجه نظام‌الملک",
            durationOrSizeFa = "۱.۱ مگابایت • ۴ صفحه",
            isDownloadable = true
        ),

        // ─── هدیه‌های آسمان (+۲ نمونه سؤال) ───
        LibraryResource(
            id = "lib_sq_hed_1",
            subjectId = SubjectId.HEDIEHA,
            category = LibraryCategory.SAMPLE_QUESTIONS,
            titleFa = "نمونه سؤال نوبت اول هدیه‌های آسمان",
            descriptionFa = "سؤالات بخش‌های اول و دوم: قرآن، خداشناسی، امانت‌داری، نماز جمعه و غدیر.",
            contentPreviewFa = "مرور درس‌های ۱ تا ۹ کتاب هدیه‌های آسمان پایهٔ پنجم چاپ ۱۴۰۵.",
            highlightsFa = listOf(
                "سؤال ۱: نماز جمعه چند رکعت و چند خطبه دارد؟",
                "سؤال ۲: در واقعهٔ غدیر خم، پیامبر (ص) چه کسی را معرفی کردند؟",
                "سؤال ۳: وظیفهٔ ما دربارهٔ امانت و مال مردم چیست؟"
            ),
            answerKeyFa = "۲ رکعت و ۲ خطبه • حضرت علی (ع) • مراقبت و بازگرداندن سالم به صاحبش",
            durationOrSizeFa = "۰.۹ مگابایت • ۳ صفحه",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_sq_hed_2",
            subjectId = SubjectId.HEDIEHA,
            category = LibraryCategory.SAMPLE_QUESTIONS,
            titleFa = "نمونه سؤال نوبت دوم هدیه‌های آسمان",
            descriptionFa = "سؤالات بخش‌های سوم و چهارم: سامرا، امام زمان (عج)، درست مصرف کردن و آخرت.",
            contentPreviewFa = "مرور درس‌های ۱۰ تا ۱۷ همراه با پاسخنامهٔ ساده و روان برای آمادگی امتحان.",
            highlightsFa = listOf(
                "سؤال ۱: حرم مطهر کدام دو امام معصوم در شهر سامرا قرار دارد؟",
                "سؤال ۲: چرا امام زمان (عج) به «خورشید پشت ابر» تشبیه شده‌اند؟",
                "سؤال ۳: دو نمونه رفتار درست برای پرهیز از اسراف نام ببر"
            ),
            answerKeyFa = "امام هادی (ع) و امام حسن عسکری (ع) • بهره‌مندی از نور و هدایت در غیبت • صرفه‌جویی در آب و برق",
            durationOrSizeFa = "۰.۹ مگابایت • ۳ صفحه",
            isDownloadable = true
        )
    )
}
