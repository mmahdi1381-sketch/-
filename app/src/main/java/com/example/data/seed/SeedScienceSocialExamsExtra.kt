package com.example.data.seed

import com.example.domain.model.QuizQuestion
import com.example.domain.model.SubjectId

/**
 * Expanded verified interactive quiz questions for Science (کد ۵۰۶) & Social Studies (کد ۵۰۷), 1405 editions.
 * All Science facts are directly verified against the attached 1405 Science textbook pages.
 */
object SeedScienceSocialExamsExtra {

    val extraScienceQuestions: List<QuizQuestion> = listOf(
        // ─── بخش ۱: کاوشگری، ماده و نور (+۳) ───
        QuizQuestion(
            id = "sci_ex_1_1",
            subjectId = SubjectId.SCIENCE,
            chapterTag = "sci_ch1",
            promptFa = "در آزمایش بررسی اثر «پهنای بال فرفره» بر زمان فرود، کدام مورد را «باید تغییر داد»؟",
            options = listOf("ارتفاع رها کردن فرفره", "جرم و جنس کاغذ", "پهنای بال فرفره", "طول دم فرفره"),
            correctIndex = 2,
            explanationFa = "طبق صفحهٔ ۲ کتاب علوم، برای آزمایش منصفانه فقط پهنای بال تغییر می‌کند و بقیهٔ عوامل ثابت می‌مانند."
        ),
        QuizQuestion(
            id = "sci_ex_1_2",
            subjectId = SubjectId.SCIENCE,
            chapterTag = "sci_ch1",
            promptFa = "کدام گزینه مثال یک «تغییر فیزیکی» است و مادهٔ جدیدی نمی‌سازد؟",
            options = listOf("سوختن چوب کبریت", "پختن نان", "حل شدن قند در چای", "زنگ زدن میخ آهنی"),
            correctIndex = 2,
            explanationFa = "طبق صفحهٔ ۱۰ کتاب علوم، در حل شدن قند در چای جنس ماده عوض نمی‌شود و تغییر فیزیکی است."
        ),
        QuizQuestion(
            id = "sci_ex_1_3",
            subjectId = SubjectId.SCIENCE,
            chapterTag = "sci_ch1",
            promptFa = "در آزمایشگاه، با کدام وسیله نور خورشید را به رنگ‌های رنگین‌کمان تجزیه می‌کنیم؟",
            options = listOf("منشور", "آینهٔ تخت", "قطب‌نما", "دماسنج"),
            correctIndex = 0,
            explanationFa = "طبق صفحهٔ ۱۹ کتاب علوم، منشور نور سفید را تجزیه می‌کند و رنگ‌های سازندهٔ آن را جدا می‌سازد."
        ),

        // ─── بخش ۲: تاریخ زمین و بدن انسان (+۳) ───
        QuizQuestion(
            id = "sci_ex_2_1",
            subjectId = SubjectId.SCIENCE,
            chapterTag = "sci_ch2",
            promptFa = "چرا با وجود اینکه تعداد حشره‌ها بیشتر از بقیهٔ جانداران است، فسیل‌های آن‌ها خیلی کمتر است؟",
            options = listOf("حشره‌ها در آب زندگی نمی‌کنند", "بیشتر بخش‌های بدن آن‌ها نرم است و زود از بین می‌رود", "حشره‌ها روی خاک راه نمی‌روند", "اندازهٔ آن‌ها در تاریخ تغییری نکرده"),
            correctIndex = 1,
            explanationFa = "طبق صفحهٔ ۳۲ و ۳۳ کتاب علوم، بخش‌های سخت مثل استخوان، دندان و صدف شانس بیشتری برای فسیل شدن دارند."
        ),
        QuizQuestion(
            id = "sci_ex_2_2",
            subjectId = SubjectId.SCIENCE,
            chapterTag = "sci_ch2",
            promptFa = "کدام بخش استخوانی از «نخاع» مراقبت می‌کند و لوله‌ای درون آن تشکیل می‌دهد؟",
            options = listOf("جمجمه", "قفسهٔ سینه", "ستون مهره‌ها", "استخوان‌های مچ دست"),
            correctIndex = 2,
            explanationFa = "طبق صفحهٔ ۴۱ کتاب علوم، مهره‌ها روی هم قرار می‌گیرند و لوله‌ای می‌سازند که نخاع درون آن محافظت می‌شود."
        ),
        QuizQuestion(
            id = "sci_ex_2_3",
            subjectId = SubjectId.SCIENCE,
            chapterTag = "sci_ch2",
            promptFa = "چرا افراد نابینا برای خواندن خط بریل از «سرانگشتان» خود استفاده می‌کنند؟",
            options = listOf("چون گرمای پوست آنجا کمتر است", "چون تعداد گیرنده‌های لمسی در نوک انگشتان بیشتر است", "چون پوست نوک انگشت ضخیم‌تر است", "چون غدهٔ عرق ندارد"),
            correctIndex = 1,
            explanationFa = "طبق صفحهٔ ۶۲ کتاب علوم، هر جا تعداد گیرنده‌های لمسی بیشتر باشد، پوست آن قسمت حساس‌تر است."
        ),

        // ─── بخش ۳: ماشین‌های ساده (+۳) ───
        QuizQuestion(
            id = "sci_ex_3_1",
            subjectId = SubjectId.SCIENCE,
            chapterTag = "sci_ch3",
            promptFa = "در کدام یک از ابزارهای زیر «جسم» بین تکیه‌گاه و نیرو قرار دارد؟",
            options = listOf("قیچی", "الاکلنگ", "فندق‌شکن", "منگنه"),
            correctIndex = 2,
            explanationFa = "طبق صفحهٔ ۶۸ کتاب علوم، در فندق‌شکن و فرغون محل قرار گرفتن جسم بین تکیه‌گاه و نیرو است."
        ),
        QuizQuestion(
            id = "sci_ex_3_2",
            subjectId = SubjectId.SCIENCE,
            chapterTag = "sci_ch3",
            promptFa = "اگر ارتفاع یک سطح شیب‌دار را «کمتر» کنیم (شیب را ملایم‌تر کنیم)، برای بالا بردن جسم چه تغییری رخ می‌دهد؟",
            options = listOf("نیروی بیشتری لازم است", "نیروی کمتری لازم است", "تغییری در نیرو ایجاد نمی‌شود", "جسم بالا نمی‌رود"),
            correctIndex = 1,
            explanationFa = "طبق فعالیت صفحهٔ ۷۲ کتاب علوم، هر چه شیب ملایم‌تر باشد، کشیدن جسم به نیروی کمتری نیاز دارد."
        ),
        QuizQuestion(
            id = "sci_ex_3_3",
            subjectId = SubjectId.SCIENCE,
            chapterTag = "sci_ch3",
            promptFa = "دندان‌های پیشِ انسان و جانوران گوشت‌خوار شبیه کدام ماشین ساده عمل می‌کنند؟",
            options = listOf("قرقره", "گوه", "پیچ", "چرخ و محور"),
            correctIndex = 1,
            explanationFa = "طبق «شگفتی‌های آفرینش» صفحهٔ ۷۵ کتاب علوم، این دندان‌ها لبهٔ تیزی دارند و مانند گوه بریدن غذا را آسان می‌کنند."
        ),

        // ─── بخش ۴: خاک و گیاهان (+۳) ───
        QuizQuestion(
            id = "sci_ex_4_1",
            subjectId = SubjectId.SCIENCE,
            chapterTag = "sci_ch4",
            promptFa = "کدام نوع خاک هم مواد غذایی لازم را فراهم می‌کند و هم مقدار مناسبی آب در خود نگه می‌دارد؟",
            options = listOf("خاک رس خالص", "ماسهٔ خالص", "خاک باغچه", "سنگ‌ریزه"),
            correctIndex = 2,
            explanationFa = "طبق صفحهٔ ۹۶ کتاب علوم، خاک باغچه مخلوط مناسبی از رس، ماسه و کود (گیاخاک) است و برای رشد گیاه مناسب‌ترین است."
        ),
        QuizQuestion(
            id = "sci_ex_4_2",
            subjectId = SubjectId.SCIENCE,
            chapterTag = "sci_ch4",
            promptFa = "اگر بر رو و پشت برگ‌های گیاه مقداری وازلین بمالیم چه اتفاقی می‌افتد؟",
            options = listOf("برگ بزرگ‌تر و سبزتر می‌شود", "راه ورود و خروج هوا از روزنه‌ها بسته می‌شود و برگ پژمرده می‌شود", "آب بیشتری از ریشه جذب می‌شود", "هیچ تغییری رخ نمی‌دهد"),
            correctIndex = 1,
            explanationFa = "طبق صفحهٔ ۱۰۴ کتاب علوم، روزنه‌های ریز رو و پشت برگ محل تنفس گیاه هستند و با بسته شدن آن‌ها برگ پژمرده می‌شود."
        ),
        QuizQuestion(
            id = "sci_ex_4_3",
            subjectId = SubjectId.SCIENCE,
            chapterTag = "sci_ch4",
            promptFa = "هنگام بررسی ذره‌های خاک در آب، کدام ذره‌ها زودتر ته‌نشین می‌شوند؟",
            options = listOf("ذره‌های بسیار ریز خاک رس", "ذره‌های درشت‌تر (مانند ماسه)", "برگ‌های خشک", "تکهٔ چوب سبک"),
            correctIndex = 1,
            explanationFa = "طبق صفحهٔ ۸۴ کتاب علوم، هر چه ذره‌های خاک درشت‌تر باشند زودتر ته‌نشین می‌شوند و خاک ریزتر آب را بیشتر گل‌آلود می‌کند."
        )
    )

    val extraSocialQuestions: List<QuizQuestion> = listOf(
        // ─── فصل ۱: زندگی با دیگران (+۳) ───
        QuizQuestion(
            id = "soc_ex_1_1",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch1",
            promptFa = "کدام مورد بهترین روش برای مدیریت احساس خشم است؟",
            options = listOf("فریاد زدن سر دوستان", "شمردن آرام، نفس عمیق و گفت‌وگوی محترمانه", "شکستن وسایل", "قهر کردن همیشگی"),
            correctIndex = 1,
            explanationFa = "شناخت احساسات و کنترل خشم با آرامش و گفت‌وگو باعث حفظ دوستی‌ها و سلامت روان می‌شود."
        ),
        QuizQuestion(
            id = "soc_ex_1_2",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch1",
            promptFa = "«همدلی» با دیگران به چه معنا است؟",
            options = listOf("دخالت در کارهای شخصی آن‌ها", "قرار دادن خود جای دیگری و درک احساسات او", "بی‌تفاوتی به ناراحتی دوستان", "تمسخر کردن اشتباهات دیگران"),
            correctIndex = 1,
            explanationFa = "همدلی یعنی بتوانیم احساس دیگران را درک کنیم و با مهربانی به آن‌ها کمک نماییم."
        ),
        QuizQuestion(
            id = "soc_ex_1_3",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch1",
            promptFa = "برای موفقیت در یک کار گروهی، اعضای گروه باید چه رفتاری داشته باشند؟",
            options = listOf("همه یک نفر را مجبور به کار کنند", "تقسیم عادلانهٔ وظایف و گوش دادن به نظر یکدیگر", "با هم مشورت نکنند", "فقط نظر رئیس گروه اجرا شود"),
            correctIndex = 1,
            explanationFa = "مشورت، تقسیم کار و احترام به نظر اعضا رمز موفقیت گروه‌های آموزشی و اجتماعی است."
        ),

        // ─── فصل ۲: سرزمین ما (+۳) ───
        QuizQuestion(
            id = "soc_ex_2_1",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch2",
            promptFa = "کدام دو استان در شمال ایران به دلیل آب‌وهوای معتدل و مرطوب، پرتراکم‌ترین جمعیت را دارند؟",
            options = listOf("یزد و سمنان", "گیلان و مازندران", "سیستان و بلوچستان", "خراسان جنوبی و یزد"),
            correctIndex = 1,
            explanationFa = "دشت‌های ساحلی دریای خزر در گیلان و مازندران به دلیل بارش فراوان و خاک حاصلخیز پرجمعیت‌اند."
        ),
        QuizQuestion(
            id = "soc_ex_2_2",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch2",
            promptFa = "کدام قوه وظیفهٔ «رسیدگی به شکایت‌ها و اجرای عدالت» را بر عهده دارد؟",
            options = listOf("قوهٔ مقننه", "قوهٔ مجریه", "قوهٔ قضاییه", "شورای دانش‌آموزی"),
            correctIndex = 2,
            explanationFa = "قوهٔ قضاییه مسئول قضاوت و حل اختلافات و قوهٔ مجریه مسئول اجرای قوانین و ادارهٔ کشور است."
        ),
        QuizQuestion(
            id = "soc_ex_2_3",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch2",
            promptFa = "کدام روش حمل‌ونقل برای جابه‌جایی سریع مسافران در مسافت‌های بسیار طولانی مناسب‌تر است؟",
            options = listOf("دوچرخه", "حمل‌ونقل هوایی (هواپیما)", "اتوبوس شهری", "قایق پارویی"),
            correctIndex = 1,
            explanationFa = "هواپیما سریع‌ترین وسیلهٔ حمل‌ونقل عمومی برای پیمودن مسافت‌های طولانی است."
        ),

        // ─── فصل ۳: زندگی در نواحی دیگر جهان (+۳) ───
        QuizQuestion(
            id = "soc_ex_3_1",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch3",
            promptFa = "«حرکت وضعی» زمین (چرخش به دور محور خودش) چقدر طول می‌کشد و چه پدیده‌ای ایجاد می‌کند؟",
            options = listOf("یک سال — تغییر فصل‌ها", "۲۴ ساعت (یک شبانه‌روز) — پیدایش شب و روز", "یک ماه — چرخهٔ ماه", "یک هفته — تغییرات آب‌وهوا"),
            correctIndex = 1,
            explanationFa = "زمین هر ۲۴ ساعت یک بار به دور خودش می‌چرخد و باعث پیدایش شب و روز می‌شود."
        ),
        QuizQuestion(
            id = "soc_ex_3_2",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch3",
            promptFa = "خط «استوا» کرهٔ زمین را به کدام دو نیمکره تقسیم می‌کند؟",
            options = listOf("شرقی و غربی", "شمالی و جنوبی", "آبی و خاکی", "سرد و گرم"),
            correctIndex = 1,
            explanationFa = "خط استوا مدار صفر درجه است و زمین را به نیمکره‌های شمالی و جنوبی تقسیم می‌کند."
        ),
        QuizQuestion(
            id = "soc_ex_3_3",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch3",
            promptFa = "کدام کشور در همسایگی «شرقی» ایران قرار دارد؟",
            options = listOf("ترکیه", "عراق", "افغانستان", "ارمنستان"),
            correctIndex = 2,
            explanationFa = "افغانستان و پاکستان همسایگان شرقی ایران، و عراق و ترکیه همسایگان غربی ایران هستند."
        ),

        // ─── فصل ۴: زیارت مکان‌های مقدّس (+۳) ───
        QuizQuestion(
            id = "soc_ex_4_1",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch4",
            promptFa = "مهم‌ترین عبادت دسته‌جمعی مسلمانان که سالانه در شهر مکه انجام می‌شود چیست؟",
            options = listOf("حج", "روزهٔ ماه رمضان", "اقامهٔ نماز آیات", "قرائت دعا"),
            correctIndex = 0,
            explanationFa = "حج عبادت بزرگ و باشکوهی است که مسلمانان از سراسر جهان در ذی‌الحجه در مکه انجام می‌دهند."
        ),
        QuizQuestion(
            id = "soc_ex_4_2",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch4",
            promptFa = "مسجدالنبی (ص) و حرم مطهر پیامبر اکرم (ص) در کدام شهر قرار دارند؟",
            options = listOf("مکه", "مدینه", "نجف", "کوفه"),
            correctIndex = 1,
            explanationFa = "پس از هجرت پیامبر (ص) به مدینه، مسجدالنبی در این شهر ساخته شد و مزار شریف ایشان در آنجاست."
        ),
        QuizQuestion(
            id = "soc_ex_4_3",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch4",
            promptFa = "کدام دو شهر در کشور عراق میزبان حرم مطهر امام علی (ع) و امام حسین (ع) هستند؟",
            options = listOf("مکه و مدینه", "نجف اشرف و کربلای معلا", "مشهد و قم", "بغداد و بصره"),
            correctIndex = 1,
            explanationFa = "حرم مطهر امام علی (ع) در نجف اشرف و حرم مطهر امام حسین (ع) در کربلای معلا قرار دارد."
        ),

        // ─── فصل ۵: ایران بعد از اسلام (+۳) ───
        QuizQuestion(
            id = "soc_ex_5_1",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch5",
            promptFa = "کدام وزیر کاردان و دانشمند ایرانی در روزگار سلجوقیان مدارس «نظامیه» را تأسیس کرد؟",
            options = listOf("خواجه نظام‌الملک طوسی", "ابوعلی سینا", "رودکی", "فردوسی"),
            correctIndex = 0,
            explanationFa = "خواجه نظام‌الملک وزیر دانشمند سلجوقی برای پیشرفت علم و آموزش، مدارس نظامیه را بنیان نهاد."
        ),
        QuizQuestion(
            id = "soc_ex_5_2",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch5",
            promptFa = "در دوران سلجوقیان، کدام دانشمند و شاعر ایرانی تقویم دقیق «جلالی» را اصلاح و تنظیم کرد؟",
            options = listOf("حافظ شیرازی", "عمر خیام نیشابوری", "جلال‌الدین خوارزمشاه", "مولوی"),
            correctIndex = 1,
            explanationFa = "حکیم عمر خیام نیشابوری همراه با گروهی از ستاره‌شناسان تقویم دقیق جلالی را تدوین کرد."
        ),
        QuizQuestion(
            id = "soc_ex_5_3",
            subjectId = SubjectId.SOCIAL,
            chapterTag = "soc_ch5",
            promptFa = "چرا دوران حکومت‌های ایرانی پس از اسلام مانند سامانیان و آل‌بویه به پیشرفت علمی کمک کرد؟",
            options = listOf("به دلیل بستن کتابخانه‌ها", "به دلیل احترام به دانشمندان، ساخت مدرسه و حمایت از زبان فارسی", "به دلیل منع آموزش", "به دلیل بی‌توجهی به آبادانی"),
            correctIndex = 1,
            explanationFa = "فرمانروایان و وزیران کاردان با ساخت کتابخانه، مدرسه و رصدخانه، علم و فرهنگ ایران را شکوفا کردند."
        )
    )
}
