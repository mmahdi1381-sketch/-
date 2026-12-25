package com.example.data.seed

import com.example.domain.model.QuizQuestion
import com.example.domain.model.SubjectId

/**
 * Chapter-by-chapter official exam bank for the 1405 Iranian 5th-grade Social Studies textbook
 * (مطالعات اجتماعی پنجم دبستان، کد ۵۰۷، چاپ دوازدهم ۱۴۰۵).
 * Covers all 5 chapters and all 21 lessons (30 questions total, 6 per chapter).
 */
object SeedSocialExamsBank {

    val chapterExamQuestions: List<QuizQuestion> = listOf(
        // ═══════════════════════════════════════════════════════════════
        // فصل ۱: زندگی با دیگران (soc_ch1) — درس‌های ۱ تا ۴
        // ═══════════════════════════════════════════════════════════════
        QuizQuestion(
            id = "soc_q1_1",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch1",
            promptFa = "کدام مورد از نشانه‌های «ارتباط غیرکلامی» در گفت‌وگو است؟",
            options = listOf(
                "نوشتن پیامک بلند",
                "حالت چهره و حرکات دست و سر",
                "صحبت کردن با صدای خیلی بلند",
                "استفاده از ضمیر «شما»"
            ),
            correctIndex = 1,
            explanationFa = "در ارتباط غیرکلامی پیام ما به کمک حالت چهره، نگاه و حرکات بدن منتقل می‌شود."
        ),
        QuizQuestion(
            id = "soc_q1_2",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch1",
            promptFa = "کدام رفتار به «حریم شخصی» دیگران احترام می‌گذارد؟",
            options = listOf(
                "ورود به اتاق برادر بدون در زدن",
                "پرسیدن اجازه پیش از برداشتن وسیلهٔ دوست",
                "انتشار عکس دوستان در فضای مجازی بدون اجازه",
                "خواندن دفترچه خاطرات همکلاسی"
            ),
            correctIndex = 1,
            explanationFa = "در زندگی روزمره و فضای آنلاین باید پیش از ورود به حریم شخصی دیگران اجازه بگیریم."
        ),
        QuizQuestion(
            id = "soc_q1_3",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch1",
            promptFa = "کدام گزینه نمونهٔ یک «ترس نابه‌جا» است؟",
            options = listOf(
                "ترس از نزدیک شدن به حیوانات موذی",
                "ترس از ایستادن در لبهٔ پرتگاه بلند",
                "ترس از هیولای خیالی یا تاریکی اتاق",
                "مراقبت و احتیاط در برابر افراد غریبه"
            ),
            correctIndex = 2,
            explanationFa = "ترس‌های نابه‌جا مانند تاریکی یا هیولاهای خیالی خطر واقعی ندارند و با شناخت و مشورت برطرف می‌شوند."
        ),
        QuizQuestion(
            id = "soc_q1_4",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch1",
            promptFa = "افراد سالم از چند سالگی می‌توانند به‌صورت داوطلبانه در سازمان انتقال خون، خون اهدا کنند؟",
            options = listOf("۱۲ سالگی", "۱۵ سالگی", "۱۸ سالگی", "۲۵ سالگی"),
            correctIndex = 2,
            explanationFa = "اهدای خون داوطلبانه در سازمان انتقال خون ایران برای افراد سالم بالای ۱۸ سال انجام می‌شود."
        ),
        QuizQuestion(
            id = "soc_q1_5",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch1",
            promptFa = "آیهٔ شریفهٔ «وَ اَمرُهُم شوریٰ بَینَهُم» در سورهٔ شوریٰ بر چه چیزی تأکید دارد؟",
            options = listOf(
                "ورزش کردن گروهی",
                "مشورت و همفکری با یکدیگر",
                "سفر کردن در تابستان",
                "مطالعهٔ فردی"
            ),
            correctIndex = 1,
            explanationFa = "اسلام به مشورت و همفکری در کارهای گروهی و اجتماعی اهمیت بسیار داده است."
        ),
        QuizQuestion(
            id = "soc_q1_6",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch1",
            promptFa = "انتخابات «شورای دانش‌آموزی» هر سال در چه زمانی در مدارس برگزار می‌شود؟",
            options = listOf(
                "هفتهٔ اول مهرماه",
                "نیمهٔ اول آبان‌ماه",
                "پایان دی‌ماه",
                "اواخر اسفندماه"
            ),
            correctIndex = 1,
            explanationFa = "دانش‌آموزان هر سال در نیمهٔ اول آبان‌ماه نمایندگان خود را برای شورای دانش‌آموزی انتخاب می‌کنند."
        ),

        // ═══════════════════════════════════════════════════════════════
        // فصل ۲: سرزمین ما (soc_ch2) — درس‌های ۵ تا ۱۰
        // ═══════════════════════════════════════════════════════════════
        QuizQuestion(
            id = "soc_q2_1",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch2",
            promptFa = "کدام ناحیه در ایران به دلیل بارندگی کم و خاک شور، کم‌جمعیت‌ترین یا خالی از سکنه است؟",
            options = listOf(
                "کرانهٔ دریای خزر",
                "تهران و اطراف آن",
                "دشت کویر و دشت لوت",
                "کوهپایه‌های البرز و زاگرس"
            ),
            correctIndex = 2,
            explanationFa = "نواحی داخلی ایران مثل دشت کویر و دشت لوت بارندگی بسیار کمی دارند و جمعیت کمی در آن‌ها زندگی می‌کند."
        ),
        QuizQuestion(
            id = "soc_q2_2",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch2",
            promptFa = "بیشترین مصرف روزانهٔ آب یک نفر در خانه معمولاً در کدام فعالیت انجام می‌شود؟",
            options = listOf("نوشیدن آب", "استفاده از کولر", "حمام کردن (حدود ۵۰ لیتر)", "شستن دست و صورت"),
            correctIndex = 2,
            explanationFa = "طبق الگوی مصرف کتاب، حمام حدود ۵۰ لیتر و دستشویی حدود ۳۰ لیتر بیشترین مصرف و آشامیدن و کولر حدود ۵ لیتر کمترین مصرف را دارند."
        ),
        QuizQuestion(
            id = "soc_q2_3",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch2",
            promptFa = "کدام گزینه جزء «صنایع مادر» ایران به شمار می‌رود؟",
            options = listOf("فرش‌بافی", "تولید کفش", "ذوب‌آهن، فولاد و پتروشیمی", "قند و شکر"),
            correctIndex = 2,
            explanationFa = "صنایع مادر کالاهایی تولید می‌کنند که برای کارخانه‌های دیگر مواد اولیه یا ابزار می‌سازند."
        ),
        QuizQuestion(
            id = "soc_q2_4",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch2",
            promptFa = "مهم‌ترین ویژگی «آزادراه» برای کاهش خطر تصادف روبه‌رو چیست؟",
            options = listOf(
                "نداشتن تابلوهای راهنمایی",
                "جدا بودن مسیر رفت و برگشت با مانع",
                "یک‌طرفه بودن در کل کشور",
                "عبور نکردن خودروهای سواری"
            ),
            correctIndex = 1,
            explanationFa = "در آزادراه مسیر رفت و برگشت با مانع از هم جدا شده‌اند تا تصادف‌های روبه‌رو رخ ندهد."
        ),
        QuizQuestion(
            id = "soc_q2_5",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch2",
            promptFa = "یک قطار پس از اینکه لوکوموتیوران ترمز می‌گیرد، به طور تقریبی چقدر جلو می‌رود تا بایستد؟",
            options = listOf("۱۰ تا ۲۰ متر", "۵۰ تا ۱۰۰ متر", "۸۰۰ تا ۱۰۰۰ متر", "۵ کیلومتر"),
            correctIndex = 2,
            explanationFa = "به دلیل جرم و وزن بسیار زیاد قطار، مسافت توقف آن بین ۸۰۰ تا ۱۰۰۰ متر است."
        ),
        QuizQuestion(
            id = "soc_q2_6",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch2",
            promptFa = "کدام قوه وظیفهٔ «تصویب و وضع قوانین» کشور را بر عهده دارد؟",
            options = listOf(
                "قوهٔ مقنّنه (مجلس شورای اسلامی و شورای نگهبان)",
                "قوهٔ مجریّه (رئیس‌جمهور و وزیران)",
                "قوهٔ قضائیّه (دادگاه‌ها و دادسراها)",
                "شورای شهر"
            ),
            correctIndex = 0,
            explanationFa = "مجلس شورای اسلامی قانون می‌گذارد و شورای نگهبان بر تطابق آن با اسلام و قانون اساسی نظارت می‌کند."
        ),

        // ═══════════════════════════════════════════════════════════════
        // فصل ۳: زندگی در نواحی دیگر جهان (soc_ch3) — درس‌های ۱۱ تا ۱۳
        // ═══════════════════════════════════════════════════════════════
        QuizQuestion(
            id = "soc_q3_1",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch3",
            promptFa = "کشور ایران چند همسایهٔ خشکی دارد و پرجمعیت‌ترین آن‌ها کدام است؟",
            options = listOf(
                "۵ همسایه — ترکیه",
                "۷ همسایه — پاکستان",
                "۶ همسایه — عراق",
                "۸ همسایه — ترکمنستان"
            ),
            correctIndex = 1,
            explanationFa = "ایران ۷ همسایهٔ خشکی دارد و پاکستان با بیش از ۲۳۱ میلیون نفر پرجمعیت‌ترین همسایه است."
        ),
        QuizQuestion(
            id = "soc_q3_2",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch3",
            promptFa = "دریاچهٔ آب شیرین «سِوان» در کدام کشور همسایهٔ شمال‌غربی ایران قرار دارد؟",
            options = listOf("ترکمنستان", "ارمنستان", "پاکستان", "جمهوری آذربایجان"),
            correctIndex = 1,
            explanationFa = "ارمنستان کشوری کوهستانی و کوچک‌ترین همسایهٔ ایران است که دریاچهٔ سوان در آن قرار دارد."
        ),
        QuizQuestion(
            id = "soc_q3_3",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch3",
            promptFa = "بیابان خشک «قره‌قوم» و پرورش اسب‌های اصیل و فرش‌بافی ویژگی کدام همسایهٔ ایران است؟",
            options = listOf("عراق", "ترکمنستان", "ارمنستان", "افغانستان"),
            correctIndex = 1,
            explanationFa = "ترکمنستان در شمال‌شرق ایران قرار دارد و تولیدکنندهٔ بزرگ گاز طبیعی، فرش و اسب ترکمنی است."
        ),
        QuizQuestion(
            id = "soc_q3_4",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch3",
            promptFa = "«حرکت انتقالی» زمین به دور خورشید چقدر طول می‌کشد و چه پدیده‌ای ایجاد می‌کند؟",
            options = listOf(
                "۲۴ ساعت — شب و روز",
                "۳۶۵ روز (۱ سال) — تغییر فصل‌ها",
                "۳۰ روز — طلوع و غروب خورشید",
                "۷ روز — هفته"
            ),
            correctIndex = 1,
            explanationFa = "گردش زمین به دور خورشید (حرکت انتقالی) در ۳۶۵ روز باعث پدید آمدن چهار فصل می‌شود."
        ),
        QuizQuestion(
            id = "soc_q3_5",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch3",
            promptFa = "نصف‌النهار مبدأ (گرینویچ) کرهٔ زمین را به کدام دو نیمکره تقسیم می‌کند؟",
            options = listOf(
                "شمالی و جنوبی",
                "شرقی و غربی",
                "خشکی و آبی",
                "گرم و سرد"
            ),
            correctIndex = 1,
            explanationFa = "خط استوا زمین را به شمالی و جنوبی و نصف‌النهار مبدأ (از نزدیکی لندن) زمین را به شرقی و غربی تقسیم می‌کند."
        ),
        QuizQuestion(
            id = "soc_q3_6",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch3",
            promptFa = "کدام اقیانوس در نقشهٔ مسطح زمین در دو طرف نقشه دیده می‌شود و علت آن چیست؟",
            options = listOf(
                "اقیانوس هند — به دلیل آب زیاد",
                "اقیانوس اطلس — به دلیل سرمای قطب",
                "اقیانوس آرام — به دلیل گرد بودن کرهٔ زمین",
                "اقیانوس منجمد شمالی — به دلیل یخ‌بندان"
            ),
            correctIndex = 2,
            explanationFa = "چون زمین گرد است، هنگام باز کردن نقشهٔ کره روی صفحهٔ صاف، اقیانوس آرام در دو لبهٔ نقشه قرار می‌گیرد."
        ),

        // ═══════════════════════════════════════════════════════════════
        // فصل ۴: زیارت مکان‌های مقدّس (soc_ch4) — درس‌های ۱۴ تا ۱۷
        // ═══════════════════════════════════════════════════════════════
        QuizQuestion(
            id = "soc_q4_1",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch4",
            promptFa = "به سرزمینی که از سه طرف به آب و از یک طرف به خشکی متصل است چه می‌گویند؟",
            options = listOf("جزیره", "شبه‌جزیره", "جلگه", "فلات"),
            correctIndex = 1,
            explanationFa = "عربستان نمونه‌ای از یک شبه‌جزیره است که از سه طرف با دریا احاطه شده است."
        ),
        QuizQuestion(
            id = "soc_q4_2",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch4",
            promptFa = "پیامبر اکرم (ص) در کدام مکان به پیامبری مبعوث شدند؟",
            options = listOf("مسجدالنبی", "غار حرا", "شِعب ابی‌طالب", "سرزمین حبشه"),
            correctIndex = 1,
            explanationFa = "نخستین وحی در غار حرا بر پیامبر اسلام (ص) نازل شد."
        ),
        QuizQuestion(
            id = "soc_q4_3",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch4",
            promptFa = "نام قدیمی شهر «مدینه» پیش از هجرت پیامبر (ص) چه بود؟",
            options = listOf("بغداد", "کوفه", "یَثرب", "جده"),
            correctIndex = 2,
            explanationFa = "شهر یثرب پس از ورود پیامبر (ص) «مدینةالنبی» یعنی شهر پیامبر نامیده شد."
        ),
        QuizQuestion(
            id = "soc_q4_4",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch4",
            promptFa = "فتح مکه توسط مسلمانان (بدون خون‌ریزی) در کدام سال هجری انجام شد؟",
            options = listOf("سال ۱ هجری", "سال ۸ هجری", "سال ۱۱ هجری", "سال ۳۵ هجری"),
            correctIndex = 1,
            explanationFa = "در سال ۸ هجری مکه بدون خون‌ریزی فتح شد و بت‌ها از خانهٔ کعبه پاک‌سازی شدند."
        ),
        QuizQuestion(
            id = "soc_q4_5",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch4",
            promptFa = "مهم‌ترین محصول کشاورزی کشور عراق و بندر مهم این کشور در نزدیکی خلیج فارس کدام‌اند؟",
            options = listOf(
                "چای و بندر انزلی",
                "خرما و بندر بصره",
                "برنج و بندر کراچی",
                "انگور و بندر باکو"
            ),
            correctIndex = 1,
            explanationFa = "عراق یکی از بزرگ‌ترین تولیدکنندگان خرماست و بندر بصره بندر مهم آن به شمار می‌رود."
        ),
        QuizQuestion(
            id = "soc_q4_6",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch4",
            promptFa = "امام علی (ع) کدام شهر را در سال ۳۵ هجری مرکز خلافت ۵ سالهٔ خود قرار دادند؟",
            options = listOf("دمشق", "کوفه", "سامرا", "مکه"),
            correctIndex = 1,
            explanationFa = "در دوران خلافت امام علی (ع) شهر کوفه پایتخت حکومت اسلامی بود."
        ),

        // ═══════════════════════════════════════════════════════════════
        // فصل ۵: ایران بعد از اسلام (soc_ch5) — درس‌های ۱۸ تا ۲۱
        // ═══════════════════════════════════════════════════════════════
        QuizQuestion(
            id = "soc_q5_1",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch5",
            promptFa = "کدام حکومت ایرانی اوایل قرن سوم و چهارم هجری پایتختش بخارا بود و «رودکی» در زمان آن می‌زیست؟",
            options = listOf("طاهریان", "سامانیان", "علویان", "صفاریان"),
            correctIndex = 1,
            explanationFa = "در دورهٔ سامانیان (پایتخت بخارا) زبان و ادب فارسی رونق گرفت و رودکی پدر شعر فارسی نامیده شد."
        ),
        QuizQuestion(
            id = "soc_q5_2",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch5",
            promptFa = "پادشاهان کدام سلسلهٔ شیعهٔ ایرانی بغداد را فتح کردند و عضدالدوله بند امیر فارس را ساخت؟",
            options = listOf("آل بویه", "غزنویان", "سلجوقیان", "تیموریان"),
            correctIndex = 0,
            explanationFa = "آل بویه در شیراز، ری و اصفهان حکومت کردند و ابوعلی سینا نیز مدتی وزیر یکی از شاهزادگان آن بود."
        ),
        QuizQuestion(
            id = "soc_q5_3",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch5",
            promptFa = "حکیم «ابوالقاسم فردوسی» در روزگار کدام سلسله شاهنامه را به نظم درآورد؟",
            options = listOf("غزنویان", "ایلخانان", "خوارزمشاهیان", "طاهریان"),
            correctIndex = 0,
            explanationFa = "فردوسی شاعر بزرگ حماسی ایران در دورهٔ سلطان محمود غزنوی می‌زیست."
        ),
        QuizQuestion(
            id = "soc_q5_4",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch5",
            promptFa = "کدام شاهزاده در برابر حملهٔ مغولان به ایران دلیرانه ایستادگی کرد؟",
            options = listOf(
                "غایر خان",
                "سلطان جلال‌الدین خوارزمشاه",
                "امیر اسماعیل سامانی",
                "شاهرخ"
            ),
            correctIndex = 1,
            explanationFa = "پس از فرار سلطان محمد خوارزمشاه، پسرش جلال‌الدین با شجاعت در برابر سپاه چنگیز مقاومت کرد."
        ),
        QuizQuestion(
            id = "soc_q5_5",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch5",
            promptFa = "بنای زیبای «مسجد گوهرشاد» در مشهد در زمان کدام فرمانروای نیکوکار ساخته شد؟",
            options = listOf(
                "سلطان ملکشاه سلجوقی",
                "شاهرخ و همسرش گوهرشاد",
                "هلاکوخان ایلخانی",
                "یعقوب لیث صفاری"
            ),
            correctIndex = 1,
            explanationFa = "شاهرخ پسر تیمور و همسرش گوهرشاد به آبادی کشور پرداختند و مسجد گوهرشاد مشهد یادگار آن‌هاست."
        ),
        QuizQuestion(
            id = "soc_q5_6",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch5",
            promptFa = "کدام گروه از شاعران بزرگ ایران در دوران پرآشوب مغولان تا تیموریان می‌زیستند؟",
            options = listOf(
                "رودکی و فردوسی",
                "عطّار نیشابوری، مولوی، سعدی و حافظ",
                "پروین اعتصامی و نیما یوشیج",
                "خواجه نظام‌الملک و ابوعلی سینا"
            ),
            correctIndex = 1,
            explanationFa = "عطار، مولوی، سعدی و حافظ در این دوره آثار جاودانه‌ای برای فرهنگ ایران و جهان آفریدند."
        )
    )
}
