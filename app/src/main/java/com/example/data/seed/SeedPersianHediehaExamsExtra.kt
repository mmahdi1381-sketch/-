package com.example.data.seed

import com.example.domain.model.QuizQuestion
import com.example.domain.model.SubjectId

/**
 * Expanded verified interactive quiz questions for Persian (کد ۵۰۳) & Hedieha-ye Asemani (کد ۵۰۲), 1405 editions.
 */
object SeedPersianHediehaExamsExtra {

    val extraPersianQuestions: List<QuizQuestion> = listOf(
        // ─── فصل اول: آفرینش (+۳) ───
        QuizQuestion(
            id = "per_ex_1_1",
            subjectId = SubjectId.PERSIAN,
            chapterTag = "per_ch1",
            promptFa = "در جملهٔ «خورشید در آسمان می‌درخشد.» نهاد و فعل کدام‌اند؟",
            options = listOf("نهاد: آسمان — فعل: خورشید", "نهاد: خورشید — فعل: می‌درخشد", "نهاد: می‌درخشد — فعل: آسمان", "نهاد: در — فعل: خورشید"),
            correctIndex = 1,
            explanationFa = "نهاد کسی یا چیزی است که دربارهٔ آن خبر می‌دهیم (خورشید) و فعل در پایان جمله کار انجام‌شده را نشان می‌دهد (می‌درخشد)."
        ),
        QuizQuestion(
            id = "per_ex_1_2",
            subjectId = SubjectId.PERSIAN,
            chapterTag = "per_ch1",
            promptFa = "کدام گزینه با واژهٔ «شُکر» هم‌خانواده نیست؟",
            options = listOf("شاکر", "تشکر", "مشکور", "شِکَرِستان"),
            correctIndex = 3,
            explanationFa = "شاکر، تشکر و مشکور از ریشهٔ «شکر» به معنای سپاس هستند، اما شکرستان از ریشهٔ شِکر (شیرینی) است."
        ),
        QuizQuestion(
            id = "per_ex_1_3",
            subjectId = SubjectId.PERSIAN,
            chapterTag = "per_ch1",
            promptFa = "شعر «فضل خدا» در فصل آفرینش کتاب فارسی پنجم سرودهٔ کدام شاعر بزرگ ایرانی است؟",
            options = listOf("فردوسی", "سعدی", "مولوی", "حافظ"),
            correctIndex = 1,
            explanationFa = "«بنی‌آدم» و «فضل خدا» از آثار ارزشمند و شیوای سعدی شیرازی است."
        ),

        // ─── فصل دوم: دانایی و هوشیاری (+۳) ───
        QuizQuestion(
            id = "per_ex_2_1",
            subjectId = SubjectId.PERSIAN,
            chapterTag = "per_ch2",
            promptFa = "در درس «رازی و ساخت بیمارستان»، محمد زکریای رازی برای انتخاب جای مناسب بیمارستان از چه روش هوشمندانه‌ای استفاده کرد؟",
            options = listOf("قرعه‌کشی بین محله‌ها", "آویزان کردن قطعه‌های گوشت در محله‌های مختلف و بررسی دیرتر فاسد شدن آن‌ها", "سؤال از رهگذران", "انتخاب مرتفع‌ترین کوه"),
            correctIndex = 1,
            explanationFa = "محله‌ای که گوشت در آن دیرتر فاسد شد نشان‌دهندهٔ هوای پاک‌تر و سالم‌تر برای ساخت بیمارستان بود."
        ),
        QuizQuestion(
            id = "per_ex_2_2",
            subjectId = SubjectId.PERSIAN,
            chapterTag = "per_ch2",
            promptFa = "پیام اصلی داستان «بازرگان و پسران» چیست؟",
            options = listOf("پرهیز از کار و تلاش", "همکاری، اتحاد و پرهیز از اختلاف و جدایی", "سفر به کشورهای دور", "انبار کردن طلا"),
            correctIndex = 1,
            explanationFa = "دستهٔ چوب‌ها وقتی کنار هم بودند نشکستند؛ اتحاد و همدلی باعث قدرت و موفقیت می‌شود."
        ),
        QuizQuestion(
            id = "per_ex_2_3",
            subjectId = SubjectId.PERSIAN,
            chapterTag = "per_ch2",
            promptFa = "داستان «چنار و کدوبن» به ما می‌آموزد که از چه صفت ناپسندی دوری کنیم؟",
            options = listOf("تواضع", "غرور و خودبینی", "دقت و کوشش", "صبر و حوصله"),
            correctIndex = 1,
            explanationFa = "کدوبن مغرور شده بود که در مدتی کوتاه از چنار بلندتر شده، اما در پاییز به سرعت خشک شد."
        ),

        // ─── فصل سوم: ایران من (+۳) ───
        QuizQuestion(
            id = "per_ex_3_1",
            subjectId = SubjectId.PERSIAN,
            chapterTag = "per_ch3",
            promptFa = "کدام نشانهٔ نگارشی در پایان جملهٔ «چه آسمان زیبایی!» قرار می‌گیرد؟",
            options = listOf("نقطه (.)", "علامت سؤال (؟)", "علامت تعجب (!)", "ویرگول (،)"),
            correctIndex = 2,
            explanationFa = "در پایان جمله‌های احساسی، عاطفی و شگفتی از نشانهٔ تعجب (!) استفاده می‌کنیم."
        ),
        QuizQuestion(
            id = "per_ex_3_2",
            subjectId = SubjectId.PERSIAN,
            chapterTag = "per_ch3",
            promptFa = "کدام گزینه متضاد واژهٔ «آبادانی» است؟",
            options = listOf("سرسبزی", "ویرانی", "پیشرفت", "زیبایی"),
            correctIndex = 1,
            explanationFa = "متضاد (مخالف) واژهٔ آبادانی، ویرانی است."
        ),
        QuizQuestion(
            id = "per_ex_3_3",
            subjectId = SubjectId.PERSIAN,
            chapterTag = "per_ch3",
            promptFa = "در جملهٔ «سارا کتاب جدیدی خرید.» کدام کلمه «مفعول» است؟",
            options = listOf("سارا", "کتاب", "جدیدی", "خرید"),
            correctIndex = 1,
            explanationFa = "مفعول کسی یا چیزی است که کار بر روی آن انجام می‌شود؛ با پرسش «چه چیزی خرید؟» به «کتاب» می‌رسیم."
        ),

        // ─── فصل چهارم: نام‌آوران (+۳) ───
        QuizQuestion(
            id = "per_ex_4_1",
            subjectId = SubjectId.PERSIAN,
            chapterTag = "per_ch4",
            promptFa = "جملهٔ «دانش‌آموزان فردا به اردو خواهند رفت.» در چه زمانی است؟",
            options = listOf("گذشته (ماضی)", "حال (مضارع)", "آینده (مستقبل)", "امری"),
            correctIndex = 2,
            explanationFa = "فعل «خواهند رفت» با کمک «خواهند» نشان می‌دهد کار در زمان آینده اتفاق می‌افتد."
        ),
        QuizQuestion(
            id = "per_ex_4_2",
            subjectId = SubjectId.PERSIAN,
            chapterTag = "per_ch4",
            promptFa = "در کدام گزینه «آرایهٔ تشبیه» به کار رفته است؟",
            options = listOf("کتاب روی میز است.", "مادر مانند گل مهربان و خوش‌بو است.", "او دیروز به کتابخانه رفت.", "ما فردا ورزش می‌کنیم."),
            correctIndex = 1,
            explanationFa = "در تشبیه، یک چیز را به خاطر ویژگی مشترک به چیز دیگری مانند می‌کنیم (با کلماتی مثل مانند، مثل، چو)."
        ),
        QuizQuestion(
            id = "per_ex_4_3",
            subjectId = SubjectId.PERSIAN,
            chapterTag = "per_ch4",
            promptFa = "معنی ضرب‌المثل «نابرده رنج، گنج میسّر نمی‌شود» چیست؟",
            options = listOf("همیشه می‌توان بدون کار ثروتمند شد", "برای رسیدن به موفقیت باید زحمت و تلاش کرد", "گنج‌ها در زمین پنهان هستند", "کار سخت فایده‌ای ندارد"),
            correctIndex = 1,
            explanationFa = "هر موفقیت و پیشرفت ارزشمندی نتیجهٔ کوشش، صبر و پشتکار است."
        ),

        // ─── فصل پنجم: راه زندگی (+۳) ───
        QuizQuestion(
            id = "per_ex_5_1",
            subjectId = SubjectId.PERSIAN,
            chapterTag = "per_ch5",
            promptFa = "کدام گزینه هم‌معنی واژهٔ «شجاعت» است؟",
            options = listOf("ترس", "دلیری و جُرأت", "تنبلی", "شتاب"),
            correctIndex = 1,
            explanationFa = "شجاعت یعنی دلیری، نترسی و ایستادگی در برابر کارهای درست."
        ),
        QuizQuestion(
            id = "per_ex_5_2",
            subjectId = SubjectId.PERSIAN,
            chapterTag = "per_ch5",
            promptFa = "در عبارت «سروِ سرفرازِ باغ»، نقش کلمهٔ «سرفراز» چیست؟",
            options = listOf("فعل", "صفت", "نهاد", "نشانهٔ نگارشی"),
            correctIndex = 1,
            explanationFa = "صفت ویژگی یا حالت اسم (سرو) را بیان می‌کند."
        ),
        QuizQuestion(
            id = "per_ex_5_3",
            subjectId = SubjectId.PERSIAN,
            chapterTag = "per_ch5",
            promptFa = "املای کدام واژه درست است؟",
            options = listOf("مهطاب", "قهرمان", "خورشیت", "مدرصه"),
            correctIndex = 1,
            explanationFa = "املای درست واژه‌ها: مهتاب، قهرمان، خورشید، مدرسه."
        ),

        // ─── فصل ششم: علم و عمل (+۳) ───
        QuizQuestion(
            id = "per_ex_6_1",
            subjectId = SubjectId.PERSIAN,
            chapterTag = "per_ch6",
            promptFa = "در درس «وقتی بوعلی کودک بود»، مهم‌ترین راز پیشرفت ابن‌سینا در کودکی چه بود؟",
            options = listOf("کم‌خوابی و بی‌توجهی به سلامتی", "علاقه فراوان به یادگیری، پرسشگری و پشتکار", "فرار از مدرسه", "ترک کتاب‌خوانی"),
            correctIndex = 1,
            explanationFa = "بوعلی سینا از کودکی بسیار کنجکاو و سخت‌کوش بود و همواره برای آموختن تلاش می‌کرد."
        ),
        QuizQuestion(
            id = "per_ex_6_2",
            subjectId = SubjectId.PERSIAN,
            chapterTag = "per_ch6",
            promptFa = "کدام گزینه هم‌خانوادهٔ واژهٔ «عِلم» نیست؟",
            options = listOf("معلم", "تعلیم", "عالم", "قلم"),
            correctIndex = 3,
            explanationFa = "معلم، تعلیم و عالم همگی از ریشهٔ «علم» (دانش) هستند، اما «قلم» از ریشهٔ دیگری است."
        ),
        QuizQuestion(
            id = "per_ex_6_3",
            subjectId = SubjectId.PERSIAN,
            chapterTag = "per_ch6",
            promptFa = "در بیت «تن آدمی شریف است به جان آدمیت / نه همین لباس زیباست نشان آدمیت» معیار ارزش انسان چیست؟",
            options = listOf("لباس گران‌قیمت", "اخلاق نیک، خرد و انسانیت", "ظاهر زیبا", "ثروت فراوان"),
            correctIndex = 1,
            explanationFa = "سعدی در این بیت یادآوری می‌کند ارزش واقعی انسان به شخصیت، خرد و رفتار نیک اوست."
        )
    )

    val extraHediehaQuestions: List<QuizQuestion> = listOf(
        // ─── بخش اول: قرآن، خداشناسی و پیامبران (+۳) ───
        QuizQuestion(
            id = "hed_ex_1_1",
            subjectId = SubjectId.HEDIEHA,
            chapterTag = "hed_ch1",
            promptFa = "برای انس گرفتن با قرآن کریم و بهره‌مندی بیشتر از آن، چه کاری بهترین است؟",
            options = listOf("فقط گذاشتن قرآن روی طاقچه", "تلاوت آرام، گوش دادن با دقت و عمل به پیام‌های آن", "خواندن با عجله بدون توجه به معنا", "باز نکردن آن در طول سال"),
            correctIndex = 1,
            explanationFa = "قرآن کتاب هدایت و زندگی است؛ خواندن منظم، درک پیام و عمل به آن بهترین نشانهٔ دوستی با قرآن است."
        ),
        QuizQuestion(
            id = "hed_ex_1_2",
            subjectId = SubjectId.HEDIEHA,
            chapterTag = "hed_ch1",
            promptFa = "دیدن نظم شگفت‌انگیز آسمان، فصل‌ها و آفرینش جانداران ما را به چه حقیقتی راهنمایی می‌کند؟",
            options = listOf("همه چیز تصادفی است", "جهان آفریدگاری حکیم، دانا و مهربان دارد", "طبیعت بدون نظم است", "آفرینش هدفی ندارد"),
            correctIndex = 1,
            explanationFa = "نظم و زیبایی شگفت‌انگیز جهان نشانهٔ علم، قدرت و مهربانی خداوند آفریدگار است."
        ),
        QuizQuestion(
            id = "hed_ex_1_3",
            subjectId = SubjectId.HEDIEHA,
            chapterTag = "hed_ch1",
            promptFa = "چرا خداوند پیامبران را برای هدایت انسان‌ها فرستاده است؟",
            options = listOf("تا راه درست زندگی، یکتاپرستی و مهربانی را آموزش دهند", "فقط برای داستان‌گویی", "تا مردم از هم دور شوند", "فقط برای زمان‌های گذشته"),
            correctIndex = 0,
            explanationFa = "پیامبران راهنمایان الهی هستند که انسان‌ها را به سوی خدا، عدالت و خوشبختی هدایت می‌کنند."
        ),

        // ─── بخش دوم: اخلاق، نماز جمعه و غدیر (+۳) ───
        QuizQuestion(
            id = "hed_ex_2_1",
            subjectId = SubjectId.HEDIEHA,
            chapterTag = "hed_ch2",
            promptFa = "وقتی وسیله یا مالی از دیگران به عنوان «امانت» دست ما است، وظیفهٔ ما چیست؟",
            options = listOf("هرطور خواستیم مصرف کنیم", "به‌خوبی از آن مراقبت کنیم و سالم به صاحبش برگردانیم", "آن را به نفر سوم ببخشیم", "پس ندهیم"),
            correctIndex = 1,
            explanationFa = "امانت‌داری و احترام به مال مردم از زیباترین ویژگی‌های اخلاقی یک مسلمان است."
        ),
        QuizQuestion(
            id = "hed_ex_2_2",
            subjectId = SubjectId.HEDIEHA,
            chapterTag = "hed_ch2",
            promptFa = "نماز جمعه چند رکعت دارد و پیش از آن چند خطبه خوانده می‌شود؟",
            options = listOf("۴ رکعت و ۱ خطبه", "۲ رکعت و ۲ خطبه", "۳ رکعت و ۲ خطبه", "۲ رکعت بدون خطبه"),
            correctIndex = 1,
            explanationFa = "نماز جمعه مانند نماز صبح ۲ رکعت دارد و پیش از آن امام جمعه ۲ خطبه ایراد می‌کند."
        ),
        QuizQuestion(
            id = "hed_ex_2_3",
            subjectId = SubjectId.HEDIEHA,
            chapterTag = "hed_ch2",
            promptFa = "در واقعهٔ بزرگ «غدیر خم»، پیامبر اکرم (ص) چه کسی را به عنوان جانشین خود معرفی کردند؟",
            options = listOf("سلمان فارسی", "حضرت علی (ع)", "ابوذر غفاری", "عمار یاسر"),
            correctIndex = 1,
            explanationFa = "در ۱۸ ذی‌الحجه سال ۱۰ هجری در غدیر خم، پیامبر (ص) حضرت علی (ع) را به فرمان خدا به جانشینی خود معرفی کردند."
        ),

        // ─── بخش سوم: امامان سامرا و خورشید پشت ابر (+۳) ───
        QuizQuestion(
            id = "hed_ex_3_1",
            subjectId = SubjectId.HEDIEHA,
            chapterTag = "hed_ch3",
            promptFa = "حرم مطهر امام هادی (ع) و امام حسن عسکری (ع) در کدام شهر قرار دارد؟",
            options = listOf("کربلا", "نجف", "سامرا", "مدینه"),
            correctIndex = 2,
            explanationFa = "امام دهم و امام یازدهم (ع) در شهر سامرا در کنار رود دجله به خاک سپرده شده‌اند."
        ),
        QuizQuestion(
            id = "hed_ex_3_2",
            subjectId = SubjectId.HEDIEHA,
            chapterTag = "hed_ch3",
            promptFa = "منظور از تشبیه امام زمان (عج) به «خورشید پشت ابر» چیست؟",
            options = listOf("خورشید دیگر نور ندارد", "اگرچه ایشان را نمی‌بینیم، اما از وجود و برکات ایشان بهره‌مندیم", "ابرها همیشه باقی می‌مانند", "فقط در روز اثر دارند"),
            correctIndex = 1,
            explanationFa = "همانند خورشید که پشت ابر هم گرما و روشنایی می‌بخشد، امام زمان (عج) نیز در دوران غیبت راهنما و یاور مردمند."
        ),
        QuizQuestion(
            id = "hed_ex_3_3",
            subjectId = SubjectId.HEDIEHA,
            chapterTag = "hed_ch3",
            promptFa = "یک «منتظر واقعی» امام زمان (عج) در زندگی روزمره چگونه رفتار می‌کند؟",
            options = listOf("تلاش برای علم‌آموزی، راست‌گویی، کمک به دیگران و انجام واجبات", "بی‌تفاوتی به کارهای نیک", "ترک درس و تلاش", "ناامیدی از آینده"),
            correctIndex = 0,
            explanationFa = "انتظار واقعی یعنی خودسازی، امید به آینده و کوشش برای ساختن جامعه‌ای آباد و مهربان."
        ),

        // ─── بخش چهارم: درست مصرف کردن، انقلاب و آخرت (+۳) ───
        QuizQuestion(
            id = "hed_ex_4_1",
            subjectId = SubjectId.HEDIEHA,
            chapterTag = "hed_ch4",
            promptFa = "کدام رفتار نمونهٔ «درست مصرف کردن و پرهیز از اسراف» است؟",
            options = listOf("باز گذاشتن شیر آب هنگام مسواک زدن", "خاموش کردن چراغ اتاق‌های خالی و استفاده به اندازه از آب و نان", "دور ریختن نان تازه", "روشن گذاشتن همهٔ وسایل برقی"),
            correctIndex = 1,
            explanationFa = "صرفه‌جویی در آب، برق، نان و کاغذ نشان‌دهندهٔ شکرگزاری از نعمت‌های خدا و حفظ حقوق دیگران است."
        ),
        QuizQuestion(
            id = "hed_ex_4_2",
            subjectId = SubjectId.HEDIEHA,
            chapterTag = "hed_ch4",
            promptFa = "آیا «کارهای کوچک نیک» مانند لبخند مهربانانه یا برداشتن مانع از سر راه هم ارزش دارند؟",
            options = listOf("خیر، فقط کارهای بزرگ مهم‌اند", "بله، کارهای نیک کوچک هم نزد خداوند بسیار ارزشمند و اثرگذارند", "فقط در روزهای تعطیل مهم‌اند", "اصلاً مهم نیستند"),
            correctIndex = 1,
            explanationFa = "در درس «کوچک‌های بزرگ» می‌آموزیم هیچ کار خیری را کوچک نشماریم."
        ),
        QuizQuestion(
            id = "hed_ex_4_3",
            subjectId = SubjectId.HEDIEHA,
            chapterTag = "hed_ch4",
            promptFa = "نتیجهٔ کارهای نیک یا ناپسند ما در این دنیا چگونه آشکار می‌شود؟",
            options = listOf("همه چیز فراموش می‌شود", "در آخرت نتیجهٔ دقیق همهٔ اعمال خود را می‌بینیم", "تنها کارهای بزرگ ثبت می‌شوند", "فقط اعمال ظاهر مهم است"),
            correctIndex = 1,
            explanationFa = "باور به معاد و آخرت به ما انگیزه می‌دهد که در همه حال به درستی و نیکی عمل کنیم."
        )
    )
}
