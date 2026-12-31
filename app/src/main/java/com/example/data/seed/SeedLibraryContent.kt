package com.example.data.seed

import com.example.domain.model.LibraryCategory
import com.example.domain.model.LibraryResource
import com.example.domain.model.SubjectId

object SeedLibraryContent {

    val libraryResources: List<LibraryResource> =
        SeedMathLibraryExams.resources +
            SeedSocialLibraryExams.resources +
            SeedScienceLibraryExams.resources +
            SeedPersianLibraryExams.resources +
            SeedHediehaLibraryExams.resources +
            SeedArtExamsBank.libraryResources +
            SeedSampleQuestionsLibrary.resources + listOf(
        // درسنامه‌ها
        LibraryResource(
            id = "lib_1",
            titleFa = "درسنامه کامل جمع و تفریق کسرها",
            category = LibraryCategory.LESSON_NOTES,
            subjectId = SubjectId.MATH,
            descriptionFa = "آموزش تصویری و گام‌به‌گام کسرهای هم‌مخرج و ناهم‌مخرج با ساده‌سازی.",
            contentPreviewFa = "وقتی دو کسر مخرج متفاوت دارند، ابتدا کوچک‌ترین مضرب مشترک مخرج‌ها را پیدا می‌کنیم تا برش‌ها هم‌اندازه شوند و سپس فقط صورت‌ها را جمع یا تفریق می‌کنیم.",
            highlightsFa = listOf(
                "گام ۱: یافتن کوچک‌ترین مخرج مشترک",
                "گام ۲: ساختن کسرهای مساوی",
                "گام ۳: جمع یا تفریق فقط صورت‌ها",
                "گام ۴: ساده‌سازی کسر نهایی"
            ),
            sampleFormula = "[1/3] + [1/6] = [2/6] + [1/6] = [3/6] = [1/2]",
            durationOrSizeFa = "۱.۸ مگابایت • ۶ صفحه",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_9",
            titleFa = "درسنامه طلایی درصد و نسبت در زندگی",
            category = LibraryCategory.LESSON_NOTES,
            subjectId = SubjectId.MATH,
            descriptionFa = "چگونه تخفیف فروشگاه و نسبت‌ها را سریع محاسبه کنیم؟",
            contentPreviewFa = "درصد یعنی «از هر صد تا». برای تبدیل یک کسر به درصد، کافی است مخرج آن را به ۱۰۰ برسانیم یا مقدار را در نسبت مساوی قرار دهیم.",
            highlightsFa = listOf(
                "۵۰٪ برابر با نصف و ۲۵٪ برابر با یک‌چهارم است",
                "۱۰٪ هر عدد با تقسیم آن بر ۱۰ به دست می‌آید",
                "جمع درصدهای کل یک نمودار دایره‌ای همیشه ۱۰۰٪ است"
            ),
            sampleFormula = "[1/4] = [25/100] = 25%   |   20% × 150 = 30",
            durationOrSizeFa = "۱.۵ مگابایت • ۵ صفحه",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_10",
            titleFa = "درسنامه مصور فسیل‌ها و تاریخ زمین",
            category = LibraryCategory.LESSON_NOTES,
            subjectId = SubjectId.SCIENCE,
            descriptionFa = "آشنایی کامل با نحوهٔ تشکیل فسیل و انواع سنگ‌های رسوبی.",
            contentPreviewFa = "فسیل‌ها فقط استخوان دایناسور نیستند؛ ردپا، صدف، برگ گیاهان و حتی آثار حشرات در لایه‌های رسوبی هم می‌توانند فسیل شوند.",
            highlightsFa = listOf(
                "بخش‌های سخت بدن شانس بیشتری برای فسیل شدن دارند",
                "فسیل‌های دریایی در کوه‌ها نشان می‌دهند آنجا روزی دریا بوده است",
                "سوخت‌های فسیلی (نفت، گاز، زغال‌سنگ) منابع تجدیدناپذیرند"
            ),
            durationOrSizeFa = "۲.۱ مگابایت • ۷ صفحه",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_11",
            titleFa = "درسنامه نهاد، گزاره و نشانه‌های نگارشی",
            category = LibraryCategory.LESSON_NOTES,
            subjectId = SubjectId.PERSIAN,
            descriptionFa = "راهنمای سادهٔ ساختار جمله و کاربرد صحیح ویرگول، نقطه و علامت سؤال.",
            contentPreviewFa = "تشخیص درست نهاد و گزاره باعث می‌شود زمان فعل‌ها و ساختار انشاهای شما بسیار دقیق و زیبا باشد.",
            highlightsFa = listOf(
                "نهاد: کسی یا چیزی که دربارهٔ آن خبر می‌دهیم",
                "گزاره: خبری که دربارهٔ نهاد می‌دهیم",
                "زمان فعل: گذشته (رفت)، حال (می‌رود)، آینده (خواهد رفت)"
            ),
            durationOrSizeFa = "۱.۳ مگابایت • ۴ صفحه",
            isDownloadable = true
        ),

        // کتاب باز
        LibraryResource(
            id = "lib_2",
            titleFa = "کتاب باز: آزمایشگاه نور و رنگین‌کمان",
            category = LibraryCategory.OPEN_BOOK,
            subjectId = SubjectId.SCIENCE,
            descriptionFa = "پاسخ فعالیت‌ها و ایده‌های آزمایش خانگی برای فصل نور علوم پنجم.",
            contentPreviewFa = "با یک چراغ‌قوه و چند جسم شفاف، نیمه‌شفاف و کدر می‌توانی در خانه تفاوت عبور نور و تغییر اندازهٔ سایه را به چشم ببینی.",
            highlightsFa = listOf(
                "آزمایش ۱: بررسی سایه در فاصله‌های مختلف از چراغ‌قوه",
                "آزمایش ۲: تجزیهٔ نور خورشید با لیوان آب و کاغذ سفید",
                "آزمایش ۳: مقایسهٔ تصویر آینهٔ تخت، مقعر و محدب"
            ),
            durationOrSizeFa = "۲.۴ مگابایت • ۸ صفحه",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_12",
            titleFa = "کتاب باز: حل تشریحی هندسه و مساحت",
            category = LibraryCategory.OPEN_BOOK,
            subjectId = SubjectId.MATH,
            descriptionFa = "بررسی گام‌به‌گام فعالیت‌های مساحت مثلث، لوزی و متوازی‌الاضلاع.",
            contentPreviewFa = "با رسم ارتفاع بر قاعدهٔ هر شکل هندسی و استفاده از فرمول استاندارد می‌توانیم مساحت را بدون اشتباه به دست آوریم.",
            highlightsFa = listOf(
                "متوازی‌الاضلاع: قاعده × ارتفاع",
                "مثلث: (قاعده × ارتفاع) ÷ ۲",
                "لوزی: (قطر بزرگ × قطر کوچک) ÷ ۲"
            ),
            sampleFormula = "A = (8 × 5) ÷ 2 = 20 cm²",
            durationOrSizeFa = "۱.۹ مگابایت • ۶ صفحه",
            isDownloadable = true
        ),

        // کاربرگ‌ها
        LibraryResource(
            id = "lib_3",
            titleFa = "کاربرگ تمرینی هم‌خانواده‌ها و متضادها",
            category = LibraryCategory.WORKSHEETS,
            subjectId = SubjectId.PERSIAN,
            descriptionFa = "۱۵ تمرین جذاب برای پیدا کردن ریشهٔ مشترک و واژه‌های متضاد.",
            contentPreviewFa = "در هر ردیف واژهٔ ناهم‌خانواده را خط بزن و برای بقیه یک جملهٔ کوتاه و زیبا بنویس.",
            highlightsFa = listOf(
                "۱. علم — معلم — قلم — تعلیم",
                "۲. کتاب — مکتوب — دفتر — کاتب",
                "۳. صبر — صبور — آرام — صبوری"
            ),
            answerKeyFa = "پاسخ: ۱) قلم  ۲) دفتر  ۳) آرام",
            durationOrSizeFa = "۰.۹ مگابایت • ۳ صفحه",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_13",
            titleFa = "کاربرگ محاسبه سریع کسر و اعشار",
            category = LibraryCategory.WORKSHEETS,
            subjectId = SubjectId.MATH,
            descriptionFa = "تمرین‌های طبقه‌بندی‌شده از ساده تا پیشرفته همراه با کلید پاسخ.",
            contentPreviewFa = "مجموعهٔ تمرین‌های هفتگی برای تقویت دقت در هم‌مخرج کردن، ساده‌سازی و هم‌ترازی ممیزها.",
            highlightsFa = listOf(
                "تمرین ۱: جمع یک‌چهارم و یک‌دوم را حساب کن",
                "تمرین ۲: تفریق ۵ منهای ۲.۳۵ را به صورت ستونی حل کن",
                "تمرین ۳: اولویت عملیات را در عبارت 12 + 3 × 4 رعایت کن"
            ),
            sampleFormula = "[1/4] + [1/2] = [3/4]   |   5.00 − 2.35 = 2.65",
            answerKeyFa = "پاسخ تمرین‌ها: ۱) سه‌چهارم ([3/4])  ۲) ۲.۶۵  ۳) ۲۴",
            durationOrSizeFa = "۱.۲ مگابایت • ۴ صفحه",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_14",
            titleFa = "کاربرگ اهرم‌ها و ماشین‌های ساده",
            category = LibraryCategory.WORKSHEETS,
            subjectId = SubjectId.SCIENCE,
            descriptionFa = "تشخیص محل تکیه‌گاه، نیرو و جسم در ابزارهای روزمره.",
            contentPreviewFa = "تصویر ابزارها را بررسی کن و مشخص کن کدام یک اهرم، سطح شیب‌دار یا قرقره است.",
            highlightsFa = listOf(
                "قیچی و الاکلنگ: تکیه‌گاه در وسط",
                "فرغون و فندق‌شکن: جسم در وسط",
                "سرسره و رمپ: سطح شیب‌دار"
            ),
            answerKeyFa = "نکته: در پنس و جارو، نیرو در وسط قرار می‌گیرد.",
            durationOrSizeFa = "۱.۰ مگابایت • ۳ صفحه",
            isDownloadable = true
        ),

        // نمونه سؤالات
        LibraryResource(
            id = "lib_4",
            titleFa = "نمونه سؤال نوبت اول ریاضی پنجم",
            category = LibraryCategory.SAMPLE_QUESTIONS,
            subjectId = SubjectId.MATH,
            descriptionFa = "مجموعه سؤالات استاندارد با پاسخنامهٔ راهنمای یوزی.",
            contentPreviewFa = "شامل بخش‌های عددنویسی، ترتیب عملیات، کسرها، نسبت و تناسب با بارم‌بندی رسمی.",
            highlightsFa = listOf(
                "سؤال ۱: عدد چهار میلیون و پنجاه هزار را با رقم بنویس",
                "سؤال ۲: حاصل عبارت 20 − 2 × (3 + 2) را حساب کن",
                "سؤال ۳: مساحت لوزی به قطرهای ۶ و ۸ سانتی‌متر را بیاب"
            ),
            sampleFormula = "20 − 2 × (3 + 2) = 10   |   A = (6 × 8) ÷ 2 = 24 cm²",
            answerKeyFa = "پاسخ: ۱) ۴٬۰۵۰٬۰۰۰  ۲) ۱۰  ۳) ۲۴ سانتی‌متر مربع",
            durationOrSizeFa = "۱.۱ مگابایت • ۴ صفحه",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_15",
            titleFa = "نمونه سؤال نوبت دوم مطالعات اجتماعی",
            category = LibraryCategory.SAMPLE_QUESTIONS,
            subjectId = SubjectId.SOCIAL,
            descriptionFa = "پرسش‌های جای‌خالی، صحیح/غلط و تشریحی جغرافیا و تاریخ ایران.",
            contentPreviewFa = "مرور کامل دریاها، رشته‌کوه‌های البرز و زاگرس، منابع طبیعی و بناهای تاریخی.",
            highlightsFa = listOf(
                "نام بلندترین قلهٔ ایران و رشته‌کوه آن را بنویس",
                "دو نمونه منبع تجدیدپذیر و دو نمونه تجدیدناپذیر نام ببر",
                "میدان نقش جهان و تخت جمشید در کدام استان‌ها هستند؟"
            ),
            answerKeyFa = "قلهٔ دماوند (البرز) • خورشید و باد / نفت و گاز • اصفهان و فارس",
            durationOrSizeFa = "۱.۰ مگابایت • ۴ صفحه",
            isDownloadable = true
        ),

        // ویدئوهای آموزشی
        LibraryResource(
            id = "lib_5",
            titleFa = "ویدئو: پرواز با هواپیما روی نقشه ایران",
            category = LibraryCategory.VIDEOS,
            subjectId = SubjectId.SOCIAL,
            descriptionFa = "آشنایی تصویری با همسایه‌ها، کوه‌های البرز و زاگرس و دریاهای ایران.",
            contentPreviewFa = "یوزی با هواپیمای کاغذی روی نقشهٔ ایران پرواز می‌کند و نواحی آب‌وهوایی کشور را نشان می‌دهد.",
            highlightsFa = listOf(
                "دقیقه ۰ تا ۲: جهت‌های جغرافیایی و مرزهای آبی",
                "دقیقه ۲ تا ۴: رشته‌کوه‌های البرز و زاگرس",
                "دقیقه ۴ تا ۶: مرور سریع نکات امتحانی"
            ),
            durationOrSizeFa = "۰۶:۱۵ دقیقه",
            isDownloadable = false
        ),
        LibraryResource(
            id = "lib_16",
            titleFa = "ویدئو: جادوی ترتیب عملیات و کسرها",
            category = LibraryCategory.VIDEOS,
            subjectId = SubjectId.MATH,
            descriptionFa = "آموزش تصویری و جذاب حل عبارت‌های ترکیبی بدون اشتباه.",
            contentPreviewFa = "با یک نمایش کارتونی یاد می‌گیری چرا همیشه باید اول داخل پرانتز را حل کنیم!",
            highlightsFa = listOf(
                "داستان پرانتزهای رئیس در ریاضی‌کده",
                "تبدیل کسر به درصد با شکل جدول ۱۰۰تایی",
                "حل ۳ مثال واقعی امتحانی"
            ),
            sampleFormula = "12 + 4 × (7 − 2) = 12 + 20 = 32",
            durationOrSizeFa = "۰۵:۴۵ دقیقه",
            isDownloadable = false
        ),
        LibraryResource(
            id = "lib_17",
            titleFa = "ویدئو: سفر کوچک به درون قلب و شش‌ها",
            category = LibraryCategory.VIDEOS,
            subjectId = SubjectId.SCIENCE,
            descriptionFa = "تماشای نحوهٔ گردش خون و تبادل اکسیژن در بدن انسان.",
            contentPreviewFa = "در این فیلم آموزشی با مسیر حرکت خون در سرخرگ‌ها و سیاهرگ‌ها آشنا می‌شوی.",
            highlightsFa = listOf(
                "نقش قلب به‌عنوان تلمبهٔ زندگی",
                "چرا هنگام ورزش ضربان قلب بیشتر می‌شود؟",
                "مراقبت از شش‌ها با ورزش و هوای پاک"
            ),
            durationOrSizeFa = "۰۶:۱۰ دقیقه",
            isDownloadable = false
        ),

        // تحلیل کتاب‌های درسی
        LibraryResource(
            id = "lib_6",
            titleFa = "تحلیل کامل فصل اول کتاب علوم پنجم",
            category = LibraryCategory.TEXTBOOK_ANALYSIS,
            subjectId = SubjectId.SCIENCE,
            descriptionFa = "نکته‌های کلیدی، جدول مقایسه و اشتباهات رایج دانش‌آموزان.",
            contentPreviewFa = "خلاصهٔ خط‌به‌خط زنگ علوم، تغییرهای فیزیکی و شیمیایی و پرسش‌های تفکر انتقادی.",
            highlightsFa = listOf(
                "تفاوت حل شدن (فیزیکی) با سوختن (شیمیایی)",
                "چرا ذوب بستنی مادهٔ جدیدی تولید نمی‌کند؟",
                "پرسش‌های رایج معلمان در ارزشیابی توصیفی"
            ),
            durationOrSizeFa = "۱.۴ مگابایت • ۵ صفحه",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_18",
            titleFa = "تحلیل فصل کسر و اعشار ریاضی پنجم",
            category = LibraryCategory.TEXTBOOK_ANALYSIS,
            subjectId = SubjectId.MATH,
            descriptionFa = "بررسی اشتباهات رایج در جمع کسر و تراز کردن ممیزها.",
            contentPreviewFa = "بیشترین اشتباه دانش‌آموزان جمع زدن مخرج‌ها و قرار دادن اشتباه ممیز در تفریق اعشاری است.",
            highlightsFa = listOf(
                "هرگز در جمع کسرها مخرج را با مخرج جمع نکن",
                "در تفریق عدد صحیح از اعشار، بعد از عدد صحیح ممیز و صفر بگذار",
                "واحد مساحت (cm²) و حجم (cm³) را فراموش نکن"
            ),
            sampleFormula = "3 − 0.75 = 3.00 − 0.75 = 2.25",
            durationOrSizeFa = "۱.۶ مگابایت • ۶ صفحه",
            isDownloadable = true
        ),

        // آزمون‌ها
        LibraryResource(
            id = "lib_7",
            titleFa = "آزمون جامع فارسی فصل اول و دوم",
            category = LibraryCategory.EXAMS,
            subjectId = SubjectId.PERSIAN,
            descriptionFa = "۱۰ سؤال چهارگزینه‌ای و تشریحی برای سنجش درک مطلب و دستور زبان.",
            contentPreviewFa = "شامل هم‌خانواده، تشبیه، ضرب‌المثل، نهاد و گزاره و نشانه‌های نگارشی.",
            highlightsFa = listOf(
                "زمان پیشنهادی: ۱۵ دقیقه",
                "تعداد سؤال: ۱۰ سؤال استاندارد",
                "مناسب برای آمادگی قبل از پرسش کلاسی"
            ),
            answerKeyFa = "نکته: برای نمرهٔ عالی حتماً روی متن درس با دقت تمرکز کن!",
            durationOrSizeFa = "۱۵ دقیقه",
            isDownloadable = false
        ),
        LibraryResource(
            id = "lib_19",
            titleFa = "آزمون تستی جمع‌بندی ریاضی پنجم",
            category = LibraryCategory.EXAMS,
            subjectId = SubjectId.MATH,
            descriptionFa = "۱۲ سؤال دقیق با عبارات استاندارد از کل نیم‌سال اول و دوم.",
            contentPreviewFa = "ارزیابی کامل مهارت در کسرها، اعشار، درصد، اولویت عملیات، مساحت و حجم.",
            highlightsFa = listOf(
                "سؤال نمونه: میانگین ۱۴، ۱۶ و ۱۸ چند است؟",
                "سؤال نمونه: حجم مکعب به ابعاد ۵، ۴ و ۲ سانتی‌متر؟",
                "پیشنهاد یوزی: بعد از مرور این آزمون به «چالش عبارات ریاضی» برو!"
            ),
            sampleFormula = "(14 + 16 + 18) ÷ 3 = 16   |   V = 5 × 4 × 2 = 40 cm³",
            answerKeyFa = "پاسخ: ۱۶ و ۴۰ سانتی‌متر مکعب (40 cm³)",
            durationOrSizeFa = "۲۰ دقیقه",
            isDownloadable = false
        ),

        // منابع کمک‌آموزشی
        LibraryResource(
            id = "lib_8",
            titleFa = "منبع کمک‌آموزشی: دنیای رنگ‌ها و تقارن",
            category = LibraryCategory.SUPPLEMENTARY,
            subjectId = SubjectId.ART,
            descriptionFa = "راهنمای ترکیب رنگ‌ها و طراحی کاشی‌های متقارن ایرانی.",
            contentPreviewFa = "چرخهٔ رنگ را یاد بگیر و با رنگ‌های گرم و سرد یک تابلوی خلاقانه بکش.",
            highlightsFa = listOf(
                "رنگ‌های اصلی: قرمز، آبی، زرد",
                "رنگ‌های مکمل: قرمز/سبز، آبی/نارنجی، زرد/بنفش",
                "ایدهٔ کاردستی: برش کاغذ تاشده برای ساخت ستارهٔ متقارن"
            ),
            durationOrSizeFa = "۳.۰ مگابایت • ۱۰ صفحه",
            isDownloadable = true
        ),
        LibraryResource(
            id = "lib_20",
            titleFa = "کارت‌های خلاصهٔ فرمول‌های ریاضی پنجم",
            category = LibraryCategory.SUPPLEMENTARY,
            subjectId = SubjectId.MATH,
            descriptionFa = "برگهٔ جیبی همهٔ فرمول‌های محیط، مساحت، حجم و میانگین.",
            contentPreviewFa = "تمام فرمول‌های مهم کتاب ریاضی پنجم به شکل استاندارد چپ‌به‌راست در یک صفحه.",
            highlightsFa = listOf(
                "محیط مربع: P = 4 × a",
                "مساحت مثلث: A = (b × h) ÷ 2",
                "مساحت لوزی: A = (d₁ × d₂) ÷ 2",
                "حجم مکعب مستطیل: V = l × w × h"
            ),
            sampleFormula = "A = (b × h) ÷ 2   |   V = l × w × h",
            durationOrSizeFa = "۰.۸ مگابایت • ۲ صفحه",
            isDownloadable = true
        )
    )
}
