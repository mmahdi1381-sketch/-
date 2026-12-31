package com.example.data.seed

import com.example.domain.model.QuizQuestion
import com.example.domain.model.SubjectId

/**
 * Lesson-by-lesson question expansion covering EVERY lesson of Hedieha (17 lessons)
 * in the 5th-grade Iranian curriculum.
 */
object SeedHediehaExpansionBank {

    val hediehaLessonQuestions: List<QuizQuestion> = listOf(
        // ─── بخش اول: قرآن، خداشناسی و پیامبران (۵ درس) ───
        QuizQuestion(
            id = "exp_hed_ch1_l1", subjectId = SubjectId.HEDIEHA, chapterTag = "hed_ch1",
            promptFa = "در درس «دسته‌گلی از آسمان»، شاخه‌های قرآن کریم ما را به چه کارهایی دعوت می‌کنند؟",
            options = listOf("دروغ و تنبلی", "عبادت خدا، رفتار زیبا و اندیشهٔ نیک", "اسراف و قهر", "بی‌توجهی به خانواده"),
            correctIndex = 1,
            explanationFa = "قرآن کریم هدایتگر انسان در عبادت، اخلاق نیکو و تفکر صحیح است."
        ),
        QuizQuestion(
            id = "exp_hed_ch1_l2", subjectId = SubjectId.HEDIEHA, chapterTag = "hed_ch1",
            promptFa = "درس «تنها او» دربارهٔ کدام اصل مهم اعتقادی ماست؟",
            options = listOf("پرستش بت‌ها", "توحید و یکتاپرستی", "ترس از طبیعت", "فراموشی نعمت‌ها"),
            correctIndex = 1,
            explanationFa = "تنها خداوند آفریننده و سزاوار پرستش در تمام جهان هستی است."
        ),
        QuizQuestion(
            id = "exp_hed_ch1_l3", subjectId = SubjectId.HEDIEHA, chapterTag = "hed_ch1",
            promptFa = "کدام بانوی بزرگوار در قرآن به‌عنوان الگوی ایمان و پاکی معرفی شده است؟",
            options = listOf("حضرت مریم (س)", "هیچ بانویی", "زن بدکار قصه", "ملکهٔ ستمگر"),
            correctIndex = 0,
            explanationFa = "حضرت مریم (س) مادر حضرت عیسی (ع) الگوی بانوان مؤمن در تاریخ است."
        ),
        QuizQuestion(
            id = "exp_hed_ch1_l4", subjectId = SubjectId.HEDIEHA, chapterTag = "hed_ch1",
            promptFa = "معجزهٔ حضرت عیسی (ع) در گهواره در درس «از نوزاد بپرسید!» چه بود؟",
            options = listOf("پرواز با هواپیما", "سخن گفتن در نوزادی به اذن خداوند", "ساختن کشتی بزرگ", "شکافتن کوه"),
            correctIndex = 1,
            explanationFa = "حضرت عیسی (ع) در گهواره سخن گفت و پیامبری خود و پاکی مادرش را اعلام کرد."
        ),
        QuizQuestion(
            id = "exp_hed_ch1_l5", subjectId = SubjectId.HEDIEHA, chapterTag = "hed_ch1",
            promptFa = "«گل صدبرگ» در این درس اشاره به چه کتاب یا شخصیتی دارد؟",
            options = listOf("گل‌های پیام و زیبایی‌های قرآن و اهل‌بیت", "فقط یک گل کاغذی", "داستان‌های خشم و جنگ", "ترس از دیگران"),
            correctIndex = 0,
            explanationFa = "درس گل صدبرگ جلوه‌ای از معنویت، محبت و راهنمایی‌های ارزشمند دینی است."
        ),

        // ─── بخش دوم: اخلاق، نماز جمعه و غدیر (۴ درس) ───
        QuizQuestion(
            id = "exp_hed_ch2_l6", subjectId = SubjectId.HEDIEHA, chapterTag = "hed_ch2",
            promptFa = "وظیفهٔ ما دربارهٔ «مال مردم» و امانتی که به ما سپرده می‌شود چیست؟",
            options = listOf("استفاده بدون اجازه", "خراب کردن و پنهان کردن", "دادن به شخص دیگر", "مراقبت دقیق و بازگرداندن سالم به صاحبش"),
            correctIndex = 3,
            explanationFa = "امانت‌داری و احترام به مال دیگران از مهم‌ترین سفارش‌های اسلام است."
        ),
        QuizQuestion(
            id = "exp_hed_ch2_l7", subjectId = SubjectId.HEDIEHA, chapterTag = "hed_ch2",
            promptFa = "نماز جمعه شامل چند رکعت نماز و چند خطبه است؟",
            options = listOf("۲ رکعت نماز و ۲ خطبه", "۴ رکعت نماز بدون خطبه", "۱ رکعت نماز و ۳ خطبه", "۳ رکعت نماز و ۱ خطبه"),
            correctIndex = 0,
            explanationFa = "امام جمعه دو خطبه می‌خواند و سپس مردم ۲ رکعت نماز جمعه را به جماعت اقامه می‌کنند."
        ),
        QuizQuestion(
            id = "exp_hed_ch2_l8", subjectId = SubjectId.HEDIEHA, chapterTag = "hed_ch2",
            promptFa = "در درس «دو نامه»، پیامبر اکرم (ص) با ارسال نامه‌های دوستانه به سران کشورها چه هدفی داشتند؟",
            options = listOf("دعوت آنان به خداپرستی، عدالت و صلح", "تهدید مردم بی‌گناه", "قطع ارتباط با همه", "جمع‌آوری مالیات"),
            correctIndex = 0,
            explanationFa = "پیامبر اکرم (ص) پیام جهانی اسلام را با منطق و ادب به همه ملت‌ها رساندند."
        ),
        QuizQuestion(
            id = "exp_hed_ch2_l9", subjectId = SubjectId.HEDIEHA, chapterTag = "hed_ch2",
            promptFa = "در روز عید غدیر خم، پیامبر اکرم (ص) چه کسی را به‌عنوان جانشین خود معرفی کردند؟",
            options = listOf("حضرت علی (ع)", "ابولهب", "ابوسفیان", "حاکم روم"),
            correctIndex = 0,
            explanationFa = "در غدیر خم پیامبر (ص) دست حضرت علی (ع) را بالا بردند و ایشان را رهبر مسلمانان معرفی کردند."
        ),

        // ─── بخش سوم: امامان سامرا و خورشید پشت ابر (۳ درس) ───
        QuizQuestion(
            id = "exp_hed_ch3_l10", subjectId = SubjectId.HEDIEHA, chapterTag = "hed_ch3",
            promptFa = "شهر «سامرا» که حرم مطهر امام هادی (ع) در آن قرار دارد کنار کدام رود است؟",
            options = listOf("رود کارون", "رود دجله", "رود زاینده‌رود", "رود نیل"),
            correctIndex = 1,
            explanationFa = "سامرا در کشور عراق و در حاشیهٔ رود پرآب دجله واقع شده است."
        ),
        QuizQuestion(
            id = "exp_hed_ch3_l11", subjectId = SubjectId.HEDIEHA, chapterTag = "hed_ch3",
            promptFa = "امام یازدهم مسلمانان که لقب «سرو سربلند سامرا» اشاره به ایشان دارد کیست؟",
            options = listOf("امام حسن عسکری (ع)", "امام سجاد (ع)", "امام باقر (ع)", "امام رضا (ع)"),
            correctIndex = 0,
            explanationFa = "حضرت امام حسن عسکری (ع) پدر گرامی حضرت مهدی (عج) در سامرا به شهادت رسیدند."
        ),
        QuizQuestion(
            id = "exp_hed_ch3_l12", subjectId = SubjectId.HEDIEHA, chapterTag = "hed_ch3",
            promptFa = "تشبیه امام زمان (عج) به «خورشید پشت ابر» چه پیامی دارد؟",
            options = listOf("خورشید خاموش شده است", "هیچ امیدی باقی نمانده", "نیاز به دعای سلامتی نیست", "مردم حتی در غیبت هم از نور هدایت ایشان بهره‌مندند"),
            correctIndex = 3,
            explanationFa = "همانطور که خورشید پشت ابر همچنان گرما و نور می‌دهد، وجود امام زمان (عج) مایهٔ هدایت است."
        ),

        // ─── بخش چهارم: درست مصرف کردن، انقلاب و آخرت (۵ درس) ───
        QuizQuestion(
            id = "exp_hed_ch4_l13", subjectId = SubjectId.HEDIEHA, chapterTag = "hed_ch4",
            promptFa = "درس «کوچک‌های بزرگ!» بر چه رفتار مهمی تأکید می‌کند؟",
            options = listOf("دور ریختن نان و آب", "روشن گذاشتن لامپ‌های اضافی", "صرفه‌جویی در کارهای ساده و پرهیز از اسراف", "بی‌توجهی به طبیعت"),
            correctIndex = 2,
            explanationFa = "صرفه‌جویی‌های کوچک روزانه مانند بستن شیر آب، نتیجه‌ای بسیار بزرگ برای جامعه دارد."
        ),
        QuizQuestion(
            id = "exp_hed_ch4_l14", subjectId = SubjectId.HEDIEHA, chapterTag = "hed_ch4",
            promptFa = "پیام درس «نمایش واقعی» دربارهٔ روز قیامت چیست؟",
            options = listOf("فراموش شدن کارهای نیک", "آشکار شدن نتیجهٔ همهٔ کارهای خوب و بد ما", "یکسان بودن نیکی و بدی", "نبودن پاداش و حسابرسی"),
            correctIndex = 1,
            explanationFa = "در جهان آخرت هر انسان ثمرهٔ کارهای کوچک و بزرگ خود را به‌وضوح می‌بیند."
        ),
        QuizQuestion(
            id = "exp_hed_ch4_l15", subjectId = SubjectId.HEDIEHA, chapterTag = "hed_ch4",
            promptFa = "در درس «این داستان را دو بار باید خواند»، کدام رفتار باعث برکت و دوستی می‌شود؟",
            options = listOf("بخل و خودخواهی", "غیبت کردن", "حسد ورزیدن", "انفاق، بخشش و یاری رساندن به نیازمندان"),
            correctIndex = 3,
            explanationFa = "مهربانی و کمک کردن به دیگران رضایت خداوند را جلب می‌کند."
        ),
        QuizQuestion(
            id = "exp_hed_ch4_l16", subjectId = SubjectId.HEDIEHA, chapterTag = "hed_ch4",
            promptFa = "همدلی و همکاری دانش‌آموزان در فعالیت‌های گروهی مانند ساخت روزنامه دیواری نشانگر چیست؟",
            options = listOf("اختلاف و قهر", "بی‌علاقگی به مطالعه", "روحیهٔ مشارکت، آگاهی و همبستگی", "تنبلی در مدرسه"),
            correctIndex = 2,
            explanationFa = "آگاهی و مشارکت دسته‌جمعی زمینه‌ساز رشد و پیروزی جامعه است."
        ),
        QuizQuestion(
            id = "exp_hed_ch4_l17", subjectId = SubjectId.HEDIEHA, chapterTag = "hed_ch4",
            promptFa = "بهترین حالت هنگام «نیایش و دعا» با خداوند چیست؟",
            options = listOf("توجه قلبی، امید، ادب و شکرگزاری", "شتاب‌زدگی بدون فکر", "بی‌توجهی به معنی دعا", "ناامیدی از رحمت خدا"),
            correctIndex = 0,
            explanationFa = "دعا گفت‌وگوی صمیمانه با خدای مهربان است و دل را آرام می‌کند."
        )
    )
}
