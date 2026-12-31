package com.example.data.seed

import com.example.domain.model.QuizQuestion
import com.example.domain.model.SubjectId

/**
 * Lesson-by-lesson question expansion covering EVERY lesson of Persian (17 lessons)
 * and Social Studies (21 lessons) in the 5th-grade Iranian curriculum.
 */
object SeedPersianSocialExpansionBank {

    val persianLessonQuestions: List<QuizQuestion> = listOf(
        // ─── فصل اول: آفرینش (۲ درس) ───
        QuizQuestion(
            id = "exp_per_ch1_l1", subjectId = SubjectId.PERSIAN, chapterTag = "per_ch1",
            promptFa = "در درس «تماشاخانه»، مقصود از «تماشاخانه» چیست؟",
            options = listOf("فروشگاه کتاب", "سالن ورزش مدرسه", "ایستگاه قطار", "جهان هستی و طبیعت زیبا"),
            correctIndex = 3,
            explanationFa = "نویسنده همهٔ شگفتی‌های طبیعت و آفرینش خداوند را به تماشاخانه‌ای بزرگ تشبیه کرده است."
        ),
        QuizQuestion(
            id = "exp_per_ch1_l2", subjectId = SubjectId.PERSIAN, chapterTag = "per_ch1",
            promptFa = "در درس «فضل خدا»، سپاسگزاری از نعمت‌های الهی نشانهٔ چیست؟",
            options = listOf("ناسپاسی", "تنبلی", "بی‌توجهی", "شکرگزاری و خداشناسی"),
            correctIndex = 3,
            explanationFa = "توجه به فضل و بخشش خداوند انسان را به شکرگزاری و رفتار نیک فرامی‌خواند."
        ),

        // ─── فصل دوم: دانایی و هوشیاری (۳ درس) ───
        QuizQuestion(
            id = "exp_per_ch2_l3", subjectId = SubjectId.PERSIAN, chapterTag = "per_ch2",
            promptFa = "محمد بن زکریای رازی برای انتخاب جای مناسب ساخت بیمارستان چه آزمایش هوشمندانه‌ای انجام داد؟",
            options = listOf("چند کتاب را در باغچه چید", "تکه‌های گوشت را در نقاط مختلف شهر آویخت", "ارتفاع کوه‌ها را شمرد", "سقف خانه‌ها را رنگ کرد"),
            correctIndex = 1,
            explanationFa = "رازی جایی را که گوشت دیرتر فاسد شد (پاک‌ترین هوا) برای ساخت بیمارستان برگزید."
        ),
        QuizQuestion(
            id = "exp_per_ch2_l4", subjectId = SubjectId.PERSIAN, chapterTag = "per_ch2",
            promptFa = "پیام اصلی داستان «بازرگان و پسران» دربارهٔ چه موضوعی است؟",
            options = listOf("فایدهٔ اتحاد، همدلی و همکاری", "رقابت منفی بین برادران", "ترک تلاش و کار", "پنهان کردن حقیقت"),
            correctIndex = 0,
            explanationFa = "پدر با دستهٔ چوب‌ها نشان داد که هنگام اتحاد کسی نمی‌تواند بر آن‌ها غلبه کند."
        ),
        QuizQuestion(
            id = "exp_per_ch2_l5", subjectId = SubjectId.PERSIAN, chapterTag = "per_ch2",
            promptFa = "در واژه‌آموزی درس «چنار و کدوبن»، پسوند «بُن» در کلماتی مانند گلبن و چناربن به چه معناست؟",
            options = listOf("بوته و درخت", "رود و دریا", "ستاره و ماه", "کوه و دشت"),
            correctIndex = 0,
            explanationFa = "«بُن» به معنای بوته، ریشه و درخت است (مانند گلبُن، سروبُن و خاربُن)."
        ),

        // ─── فصل سوم: ایران من (۳ درس) ───
        QuizQuestion(
            id = "exp_per_ch3_l6", subjectId = SubjectId.PERSIAN, chapterTag = "per_ch3",
            promptFa = "زبان فارسی در کنار پرچم و سرود ملّی چه نقشی در ایران دارد؟",
            options = listOf("فقط مختص یک شهر", "جداکنندهٔ استان‌ها", "پیونددهندهٔ اقوام ایرانی و مایهٔ وحدت", "فراموش‌کنندهٔ فرهنگ بومی"),
            correctIndex = 2,
            explanationFa = "زبان ملی فارسی همهٔ اقوام ایران را در کنار زبان‌های محلی ارزشمند با هم پیوند می‌دهد."
        ),
        QuizQuestion(
            id = "exp_per_ch3_l7", subjectId = SubjectId.PERSIAN, chapterTag = "per_ch3",
            promptFa = "در «درس آزاد» کتاب فارسی، دانش‌آموزان بیشتر دربارهٔ چه موضوعی می‌نویسند؟",
            options = listOf("فقط جدول ضرب", "فرهنگ بومی، آداب‌ورسوم و طبیعت شهر خود", "زبان خارجی نامرتبط", "اخبار کهن دیگر کشورها"),
            correctIndex = 1,
            explanationFa = "هدف درس آزاد شناخت و معرفی آداب، جشن‌ها، غذاها و گویش‌های بومی هر منطقه است."
        ),
        QuizQuestion(
            id = "exp_per_ch3_l8", subjectId = SubjectId.PERSIAN, chapterTag = "per_ch3",
            promptFa = "بیت «چو ایران نباشد تن من مباد» سرودهٔ کدام شاعر بزرگ ایرانی است؟",
            options = listOf("پروین اعتصامی", "ابوالقاسم فردوسی", "نظامی گنجوی", "باباطاهر"),
            correctIndex = 1,
            explanationFa = "فردوسی در شاهنامه عشق به میهن و پایداری در برابر دشمن را با این بیت حماسی جاودانه کرد."
        ),

        // ─── فصل چهارم: نام‌آوران (۴ درس) ───
        QuizQuestion(
            id = "exp_per_ch4_l9", subjectId = SubjectId.PERSIAN, chapterTag = "per_ch4",
            promptFa = "آوردن توصیف‌های زنده از مکان، صدا و رنگ در نوشته چه نام دارد؟",
            options = listOf("فضاسازی در سخن", "حذف فعل", "غلط املایی", "تکرار بی‌هدف"),
            correctIndex = 0,
            explanationFa = "فضاسازی کمک می‌کند خواننده خود را درون صحنهٔ داستان احساس کند."
        ),
        QuizQuestion(
            id = "exp_per_ch4_l10", subjectId = SubjectId.PERSIAN, chapterTag = "per_ch4",
            promptFa = "در درس «نام نیکو»، چه چیزی از انسان پس از پایان زندگی باقی می‌ماند؟",
            options = listOf("فقط سکه‌های طلا", "لباس‌های گران‌قیمت", "کارهای نیک و نام خوش", "خودخواهی و خشم"),
            correctIndex = 2,
            explanationFa = "نیکی کردن به مردم بهترین یادگار انسان برای همیشه است."
        ),
        QuizQuestion(
            id = "exp_per_ch4_l11", subjectId = SubjectId.PERSIAN, chapterTag = "per_ch4",
            promptFa = "پیام اصلی درس «نقش خردمندان» دربارهٔ چیست؟",
            options = listOf("تصمیم گرفتن از روی عصبانیت", "دوری از دانشمندان", "رها کردن مطالعه", "استفاده از خرد، مشورت و تدبیر در کارها"),
            correctIndex = 3,
            explanationFa = "خردمندی و مشورت با دانایان راه حل مشکلات بزرگ را آسان‌تر می‌کند."
        ),
        QuizQuestion(
            id = "exp_per_ch4_l12", subjectId = SubjectId.PERSIAN, chapterTag = "per_ch4",
            promptFa = "برای نوشتن یک انشای خواندنی در درس آزاد دربارهٔ یک مکان دیدنی، چه کاری مفید است؟",
            options = listOf("نوشتن یک جملهٔ تکراری", "حذف نشانه‌های نگارشی", "بهره‌گیری از حواس و توصیف دقیق جزئیات", "استفاده از کلمات نامفهوم"),
            correctIndex = 2,
            explanationFa = "توصیف زیبایی‌ها، صداها و احساس خودمان نوشته را زنده و جذاب می‌کند."
        ),

        // ─── فصل پنجم: راه زندگی (۳ درس) ───
        QuizQuestion(
            id = "exp_per_ch5_l13", subjectId = SubjectId.PERSIAN, chapterTag = "per_ch5",
            promptFa = "در جملهٔ «بارانِ بهاری بر برگ‌ها بارید»، زمان فعل «بارید» چیست؟",
            options = listOf("گذشته (ماضی)", "حال (مضارع)", "آینده (مستقبل)", "امری"),
            correctIndex = 0,
            explanationFa = "«بارید» نشان می‌دهد عمل باریدن در زمان گذشته انجام شده است."
        ),
        QuizQuestion(
            id = "exp_per_ch5_l14", subjectId = SubjectId.PERSIAN, chapterTag = "per_ch5",
            promptFa = "شجاعت واقعی در درس «شجاعت» به چه معناست؟",
            options = listOf("دعوا و بی‌احترامی", "ایستادگی بر سر حق و انجام کار درست با آرامش", "نترسیدن از خطرهای بی‌دلیل", "لجبازی با دیگران"),
            correctIndex = 1,
            explanationFa = "شجاعت حقیقی یعنی ترس را مدیریت کنیم و کار درست و اخلاقی را انجام دهیم."
        ),
        QuizQuestion(
            id = "exp_per_ch5_l15", subjectId = SubjectId.PERSIAN, chapterTag = "per_ch5",
            promptFa = "شعر «کاجستان» بیشتر دربارهٔ کدام ارزش اخلاقی سخن می‌گوید؟",
            options = listOf("تسلیم شدن در برابر سختی", "غرور بی‌جا", "پشتکار، پایداری و امید", "فراموشی دوستان"),
            correctIndex = 2,
            explanationFa = "کاج در سرمای زمستان همچنان سرسبز و استوار است و نماد پایداری است."
        ),

        // ─── فصل ششم: علم و عمل (۲ درس) ───
        QuizQuestion(
            id = "exp_per_ch6_l16", subjectId = SubjectId.PERSIAN, chapterTag = "per_ch6",
            promptFa = "کدام ویژگی در کودکی بوعلی‌سینا باعث پیشرفت شگفت‌انگیز او در دانش شد؟",
            options = listOf("فقط بازی بدون برنامه", "ترک کلاس‌های درس", "تلاش پیوسته، مطالعهٔ فراوان و کنجکاوی", "دوری از کتابخانه"),
            correctIndex = 2,
            explanationFa = "ابوعلی سینا با پشتکار و مطالعهٔ شبانه‌روزی به دانشمندی بزرگ در جهان تبدیل شد."
        ),
        QuizQuestion(
            id = "exp_per_ch6_l17", subjectId = SubjectId.PERSIAN, chapterTag = "per_ch6",
            promptFa = "ضرب‌المثل «نابرده رنج، گنج میسّر نمی‌شود» چه پیامی دارد؟",
            options = listOf("گنج بدون زحمت پیدا می‌شود", "باید از کار کردن ترسید", "موفقیت و پیروزی نتیجهٔ تلاش و کوشش است", "تنها شانس مهم است"),
            correctIndex = 2,
            explanationFa = "برای رسیدن به هر هدف بزرگی باید با برنامه‌ریزی تلاش کنیم."
        )
    )

    val socialLessonQuestions: List<QuizQuestion> = listOf(
        // ─── فصل ۱: زندگی با دیگران (۴ درس) ───
        QuizQuestion(
            id = "exp_soc_ch1_l1", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch1",
            promptFa = "کدام مورد نمونه‌ای از «ارتباط غیرکلامی» است؟",
            options = listOf("تلفن زدن", "نامه نوشتن", "سخنرانی در کلاس", "لبخند زدن و تکان دادن سر"),
            correctIndex = 3,
            explanationFa = "حالت چهره، نگاه و حرکت دست بدون گفتن کلمه پیام منتقل می‌کنند."
        ),
        QuizQuestion(
            id = "exp_soc_ch1_l2", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch1",
            promptFa = "بهترین راه برخورد با احساس خشم چیست؟",
            options = listOf("فریاد زدن سر دیگران", "شکستن وسایل", "آرام ماندن، نفس عمیق کشیدن و گفت‌وگو", "توهین به دوستان"),
            correctIndex = 2,
            explanationFa = "کنترل خشم با نفس عمیق و آرامش از آسیب به خود و دیگران جلوگیری می‌کند."
        ),
        QuizQuestion(
            id = "exp_soc_ch1_l3", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch1",
            promptFa = "«همدلی» با یک دوست ناراحت یعنی چه؟",
            options = listOf("خود را به جای او گذاشتن و درک احساسش", "مسخره کردن مشکل او", "بی‌تفاوت رد شدن", "فاش کردن راز او"),
            correctIndex = 0,
            explanationFa = "همدلی یعنی احساس دیگران را بفهمیم و با مهربانی کنارشان باشیم."
        ),
        QuizQuestion(
            id = "exp_soc_ch1_l4", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch1",
            promptFa = "برای موفقیت در یک «کار گروهی» در مدرسه چه چیزی ضروری است؟",
            options = listOf("انجام همه کارها با دعوا", "تقسیم عادلانه کارها و احترام به نظر اعضا", "گوش ندادن به دیگران", "رها کردن وظیفهٔ خود"),
            correctIndex = 1,
            explanationFa = "همکاری و پذیرش مسئولیت باعث می‌شود گروه به نتیجهٔ عالی برسد."
        ),

        // ─── فصل ۲: سرزمین ما (۶ درس) ───
        QuizQuestion(
            id = "exp_soc_ch2_l5", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch2",
            promptFa = "چرا جمعیت در نواحی شمالی و دشت‌های خوش‌آب‌وهوای ایران بیشتر است؟",
            options = listOf("کمبود کامل آب", "آب و هوای مناسب، خاک حاصل‌خیز و زمین هموار", "سرمای شدید همیشگی", "بیابانی بودن خاک"),
            correctIndex = 1,
            explanationFa = "شرایط مناسب طبیعی و کشاورزی باعث تراکم بیشتر جمعیت در آن مناطق شده است."
        ),
        QuizQuestion(
            id = "exp_soc_ch2_l6", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch2",
            promptFa = "کدام مورد از منابع آبی شیرین و قابل استفاده برای زندگی و کشاورزی است؟",
            options = listOf("آب شور اقیانوس‌ها بدون تصفیه", "بخار سمی کارخانه‌ها", "رودخانه‌ها و آب‌های زیرزمینی", "خاک رس خشک"),
            correctIndex = 2,
            explanationFa = "ایران کشوری کم‌بارش است و باید در مصرف آب رودها و چاه‌ها صرفه‌جویی کنیم."
        ),
        QuizQuestion(
            id = "exp_soc_ch2_l7", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch2",
            promptFa = "نواحی صنعتی بزرگ ایران بیشتر در نزدیکی چه مکان‌هایی ساخته می‌شوند؟",
            options = listOf("قله‌های برفی غیرقابل دسترس", "میان باتلاق‌ها", "دور از هر جاده و نیروگاه", "راه‌های ارتباطی، آب، انرژی و بازار مصرف"),
            correctIndex = 3,
            explanationFa = "دسترسی به حمل‌ونقل، مواد اولیه و انرژی هزینه تولید را کاهش می‌دهد."
        ),
        QuizQuestion(
            id = "exp_soc_ch2_l8", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch2",
            promptFa = "کدام نوع حمل‌ونقل برای جابه‌جایی بارهای بسیار سنگین در مسیر طولانی روی خشکی به‌صرفه است؟",
            options = listOf("حمل‌ونقل ریلی (قطار)", "دوچرخه", "قایق پارویی", "پیاده‌روی"),
            correctIndex = 0,
            explanationFa = "قطار امنیت بالا، مصرف سوخت کمتر و ظرفیت حمل بار سنگین دارد."
        ),
        QuizQuestion(
            id = "exp_soc_ch2_l9", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch2",
            promptFa = "کدام بندر مهم در جنوب ایران در کنار خلیج فارس قرار دارد؟",
            options = listOf("بندر انزلی", "بندر ترکمن", "بندرعباس", "نوشهر"),
            correctIndex = 2,
            explanationFa = "بندرعباس بزرگ‌ترین بندر تجاری ایران در حاشیهٔ خلیج فارس و تنگهٔ هرمز است."
        ),
        QuizQuestion(
            id = "exp_soc_ch2_l10", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch2",
            promptFa = "تصویب قوانین جدید کشور بر عهدهٔ کدام قوه است؟",
            options = listOf("قوهٔ مقننه (مجلس شورای اسلامی)", "شهرداری", "ادارهٔ پست", "فروشگاه‌های شهر"),
            correctIndex = 0,
            explanationFa = "مجلس شورای اسلامی قانون می‌گذارد، قوهٔ مجریه اجرا می‌کند و قوهٔ قضاییه داوری می‌کند."
        ),

        // ─── فصل ۳: زندگی در نواحی دیگر جهان (۳ درس) ───
        QuizQuestion(
            id = "exp_soc_ch3_l11", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch3",
            promptFa = "کدام کشورها در همسایگی «شرقی» ایران قرار دارند؟",
            options = listOf("ترکیه و عراق", "ارمنستان و آذربایجان", "عمان و قطر", "افغانستان و پاکستان"),
            correctIndex = 3,
            explanationFa = "ایران از سمت شرق با افغانستان و پاکستان مرز خاکی مشترک دارد."
        ),
        QuizQuestion(
            id = "exp_soc_ch3_l12", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch3",
            promptFa = "پدید آمدن «شب و روز» نتیجهٔ کدام حرکت زمین است؟",
            options = listOf("حرکت وضعی زمین به دور خودش (۲۴ ساعت)", "حرکت انتقالی زمین", "حرکت ماه به دور مریخ", "وزش بادهای فصلی"),
            correctIndex = 0,
            explanationFa = "چرخش زمین به دور محور خودش در ۲۴ ساعت شب و روز را ایجاد می‌کند."
        ),
        QuizQuestion(
            id = "exp_soc_ch3_l13", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch3",
            promptFa = "زندگی مردم در نواحی نزدیک خط استوا معمولاً با چه آب‌وهوایی همراه است؟",
            options = listOf("قطبی و پوشیده از یخ دائمی", "بسیار سرد در کل سال", "بدون تابش خورشید", "گرم و مرطوب همراه با جنگل‌های انبوه"),
            correctIndex = 3,
            explanationFa = "در نزدیکی خط استوا تابش خورشید مستقیم‌تر است و بارش زیاد جنگل استوایی می‌سازد."
        ),

        // ─── فصل ۴: زیارت مکان‌های مقدّس (۴ درس) ───
        QuizQuestion(
            id = "exp_soc_ch4_l14", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch4",
            promptFa = "خانهٔ خدا (کعبه) که قبلهٔ مسلمانان جهان است در کدام شهر قرار دارد؟",
            options = listOf("مکهٔ مکرمه", "دمشق", "تهران", "استانبول"),
            correctIndex = 0,
            explanationFa = "مسجدالحرام و خانهٔ کعبه در شهر مقدس مکه در شبه‌جزیرهٔ عربستان قرار دارند."
        ),
        QuizQuestion(
            id = "exp_soc_ch4_l15", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch4",
            promptFa = "نام قدیمی شهر «مدینه» پیش از هجرت پیامبر اکرم (ص) چه بود؟",
            options = listOf("کوفه", "سامرا", "بصره", "یثرب"),
            correctIndex = 3,
            explanationFa = "پس از هجرت پیامبر (ص)، یثرب به «مدینةالنبی» (شهر پیامبر) معروف شد."
        ),
        QuizQuestion(
            id = "exp_soc_ch4_l16", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch4",
            promptFa = "حرم مطهر حضرت امام حسین (ع) در کدام شهر کشور عراق قرار دارد؟",
            options = listOf("مکه", "مدینه", "قاهره", "کربلا"),
            correctIndex = 3,
            explanationFa = "سرزمین کربلا محل شهادت و زیارتگاه امام حسین (ع) و یاران باوفای ایشان است."
        ),
        QuizQuestion(
            id = "exp_soc_ch4_l17", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch4",
            promptFa = "در سفر زیارتی و بازدید از مکان‌های مقدس چه آدابی باید رعایت شود؟",
            options = listOf("ریختن زباله و سر و صدا", "بی‌توجهی به قوانین سفر", "تنه زدن به دیگران", "پاکیزگی، احترام به زائران و آرامش"),
            correctIndex = 3,
            explanationFa = "رعایت ادب، نظم و نظافت احترام به مکان‌های مقدس و هم‌سفران است."
        ),

        // ─── فصل ۵: ایران بعد از اسلام (۴ درس) ───
        QuizQuestion(
            id = "exp_soc_ch5_l18", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch5",
            promptFa = "سامانیان در دورهٔ ایران پس از اسلام به کدام کار بزرگ شهرت یافتند؟",
            options = listOf("گسترش زبان فارسی و حمایت از دانشمندان", "ویرانی کتابخانه‌ها", "تعطیلی مدارس", "حذف زبان فارسی"),
            correctIndex = 0,
            explanationFa = "دورهٔ سامانیان عصر شکوفایی شعر و دانش و حمایت از رودکی و بوعلی‌سینا بود."
        ),
        QuizQuestion(
            id = "exp_soc_ch5_l19", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch5",
            promptFa = "مدارس بزرگ «نظامیه» در دورهٔ سلجوقیان به همت کدام وزیر کاردان ساخته شد؟",
            options = listOf("اسکندر مقدونی", "چنگیز خان", "خواجه نظام‌الملک طوسی", "تیمور لنگ"),
            correctIndex = 2,
            explanationFa = "خواجه نظام‌الملک برای پیشرفت دانش و تربیت دانشمندان مدارس نظامیه را بنیان گذاشت."
        ),
        QuizQuestion(
            id = "exp_soc_ch5_l20", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch5",
            promptFa = "حملهٔ کدام کشورگشایان باعث ویرانی بسیاری از شهرها و کتابخانه‌های ایران شد؟",
            options = listOf("مغولان", "سامانیان", "دانشمندان جندی‌شاپور", "هنرمندان کاشان"),
            correctIndex = 0,
            explanationFa = "یورش مغولان به شهرهای آباد ایران آسیب‌ها و ویرانی‌های بسیار سنگینی وارد کرد."
        ),
        QuizQuestion(
            id = "exp_soc_ch5_l21", subjectId = SubjectId.SOCIAL, chapterTag = "soc_ch5",
            promptFa = "ایرانیان پس از ویرانی‌ها چگونه دوباره سرزمین خود را آباد کردند؟",
            options = listOf("با ترک کامل علم و هنر", "با نابودی مزارع", "با همت، ساخت مدرسه و رصدخانه و حفظ فرهنگ", "با دوری از همکاری"),
            correctIndex = 2,
            explanationFa = "دانشمندانی چون خواجه نصیرالدین طوسی با ساخت رصدخانهٔ مراغه علم را دوباره زنده کردند."
        )
    )
}
