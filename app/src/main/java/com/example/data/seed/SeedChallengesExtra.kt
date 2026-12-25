package com.example.data.seed

import com.example.domain.model.QuizQuestion
import com.example.domain.model.SubjectId
import com.example.domain.model.WordPuzzleModel

/**
 * Expanded interactive challenges (True/False, Word Puzzles, and Memory Decks)
 * covering ALL 6 subjects including Social Studies and Hedieha-ye Asemani.
 */
object SeedChallengesExtra {

    val extraTrueFalseQuestions: List<QuizQuestion> = listOf(
        // ─── ریاضی ───
        QuizQuestion(
            id = "tf13",
            subjectId = SubjectId.MATH,
            promptFa = "قطرهای یک مستطیل غیرمربع، خط تقارن آن محسوب می‌شوند.",
            options = listOf("درست", "نادرست"),
            correctIndex = 1,
            explanationFa = "نادرست! وقتی مستطیل غیرمربع را روی قطرش تا می‌زنیم، گوشه‌های آن روی هم منطبق نمی‌شوند؛ فقط ۲ خط تقارن دارد.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf14",
            subjectId = SubjectId.MATH,
            promptFa = "هر لیتر آب دقیقاً برابر با ۱٬۰۰۰ سانتی‌متر مکعب (سی‌سی) است.",
            mathFormula = "1 L = 1,000 cm³",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "درست! هر ظرف مکعبی به ضلع ۱۰ سانتی‌متر دقیقاً ۱ لیتر گنجایش دارد.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf15",
            subjectId = SubjectId.MATH,
            promptFa = "عدد اعشاری ۰.۵ از عدد اعشاری ۰.۴۸ بزرگ‌تر است.",
            mathFormula = "0.5 > 0.48",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "درست! ۰.۵ همان ۰.۵۰ است که از ۰.۴۸ بزرگ‌تر است.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf16",
            subjectId = SubjectId.MATH,
            promptFa = "در جمع دو کسر با مخرج مختلف، می‌توانیم صورت‌ها را با هم و مخرج‌ها را با هم جمع کنیم.",
            options = listOf("درست", "نادرست"),
            correctIndex = 1,
            explanationFa = "نادرست! ابتدا باید مخرج مشترک بگیریم و سپس فقط صورت‌ها را جمع کنیم.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf17",
            subjectId = SubjectId.MATH,
            promptFa = "مجموع زاویه‌های داخلی هر چهارضلعی محدّب برابر ۳۶۰ درجه است.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "درست! هر چهارضلعی به ۲ مثلث تقسیم می‌شود: ۲ × ۱۸۰° = ۳۶۰°.",
            isTrueFalse = true
        ),

        // ─── علوم ───
        QuizQuestion(
            id = "tf18",
            subjectId = SubjectId.SCIENCE,
            promptFa = "برای تشکیل تنها یک سانتی‌متر خاک در طبیعت، حدود ۲۰۰ سال زمان لازم است.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "درست! طبق صفحهٔ ۸۱ کتاب علوم، خاک بسیار کُند تشکیل می‌شود پس باید از آن مراقبت کنیم.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf19",
            subjectId = SubjectId.SCIENCE,
            promptFa = "ماهیچهٔ قلب و معده با ارادهٔ ما کار می‌کنند.",
            options = listOf("درست", "نادرست"),
            correctIndex = 1,
            explanationFa = "نادرست! ماهیچه‌های قلب و معده غیرارادی هستند و حتی در خواب به فعالیت خود ادامه می‌دهند.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf20",
            subjectId = SubjectId.SCIENCE,
            promptFa = "در گوش انسان، پردهٔ گوش پس از برخورد صدا می‌لرزد و لرزش را به استخوان‌های کوچک پشت خود منتقل می‌کند.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "درست! سپس لرزش به بخش حلزونی می‌رسد و از طریق عصب شنوایی به مغز فرستاده می‌شود.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf21",
            subjectId = SubjectId.SCIENCE,
            promptFa = "تارهای کشنده روی ریشهٔ گیاه آب و مواد محلول خاک را جذب می‌کنند.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "درست! اگر تارهای کشنده آسیب ببینند، رشد گیاه کم یا متوقف می‌شود.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf22",
            subjectId = SubjectId.SCIENCE,
            promptFa = "پیچ در واقع شبیه یک سطح شیب‌دار مارپیچ است که کار وصل کردن قطعه‌ها را آسان می‌کند.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "درست! شیارهای مارپیچ دور پیچ مثل سطح شیب‌دار کوچک عمل می‌کنند.",
            isTrueFalse = true
        ),

        // ─── فارسی ───
        QuizQuestion(
            id = "tf23",
            subjectId = SubjectId.PERSIAN,
            promptFa = "واژه‌های «علم، معلم و تعلیم» با هم هم‌خانواده هستند.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "درست! هر سه واژه از یک ریشهٔ مشترک (ع ل م) ساخته شده‌اند.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf24",
            subjectId = SubjectId.PERSIAN,
            promptFa = "در جملهٔ «پرنده بر شاخه نشست.» زمان فعل، آینده است.",
            options = listOf("درست", "نادرست"),
            correctIndex = 1,
            explanationFa = "نادرست! «نشست» فعل گذشته (ماضی) است؛ شکل آیندهٔ آن «خواهد نشست» است.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf25",
            subjectId = SubjectId.PERSIAN,
            promptFa = "کتاب «شاهنامه» سرودهٔ حکیم ابوالقاسم فردوسی است.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "درست! شاهنامه بزرگ‌ترین حماسهٔ زبان فارسی اثر فردوسی طوسی است.",
            isTrueFalse = true
        ),

        // ─── مطالعات اجتماعی ───
        QuizQuestion(
            id = "tf26",
            subjectId = SubjectId.SOCIAL,
            promptFa = "چرخش زمین به دور خورشید (حرکت انتقالی) یک سال طول می‌کشد و فصل‌ها را پدید می‌آورد.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "درست! اما چرخش زمین به دور خودش (حرکت وضعی) ۲۴ ساعت طول می‌کشد و شب و روز را می‌سازد.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf27",
            subjectId = SubjectId.SOCIAL,
            promptFa = "دریاچهٔ «سِوان» در کشور همسایهٔ جنوبی ایران یعنی عمان قرار دارد.",
            options = listOf("درست", "نادرست"),
            correctIndex = 1,
            explanationFa = "نادرست! دریاچهٔ آب شیرین سِوان در کشور ارمنستان در شمال‌غرب ایران است.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf28",
            subjectId = SubjectId.SOCIAL,
            promptFa = "نام قدیمی شهر مدینه پیش از هجرت پیامبر اکرم (ص)، «یَثرب» بود.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "درست! پس از هجرت پیامبر (ص)، آن شهر به «مدینةالنبی» مشهور شد.",
            isTrueFalse = true
        ),

        // ─── هدیه‌های آسمان ───
        QuizQuestion(
            id = "tf29",
            subjectId = SubjectId.HEDIEHA,
            promptFa = "نماز جمعه ۲ رکعت دارد و پیش از آن ۲ خطبه خوانده می‌شود.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "درست! خطبه‌های نماز جمعه دربارهٔ اخلاق، خداشناسی و مسائل مهم جامعه هستند.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf30",
            subjectId = SubjectId.HEDIEHA,
            promptFa = "حرم مطهر امام هادی (ع) و امام حسن عسکری (ع) در شهر سامرا قرار دارد.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "درست! شهر سامرا در کنار رود دجله در کشور عراق است.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf31",
            subjectId = SubjectId.HEDIEHA,
            promptFa = "دور ریختن نان سالم و هدر دادن آب آشامیدنی نمونهٔ شکرگزاری است.",
            options = listOf("درست", "نادرست"),
            correctIndex = 1,
            explanationFa = "نادرست! این کار اسراف است؛ شکرگزاری واقعی یعنی درست مصرف کردن نعمت‌ها.",
            isTrueFalse = true
        ),

        // ─── هنر ───
        QuizQuestion(
            id = "tf32",
            subjectId = SubjectId.ART,
            promptFa = "از ترکیب دو رنگ اصلی «زرد» و «آبی»، رنگ فرعی «سبز» به دست می‌آید.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "درست! زرد + آبی = سبز، قرمز + زرد = نارنجی، قرمز + آبی = بنفش.",
            isTrueFalse = true
        )
    )

    val extraWordPuzzles: List<WordPuzzleModel> = listOf(
        WordPuzzleModel(
            id = "wp7",
            subjectId = SubjectId.SCIENCE,
            clueFa = "مخلوط تیره‌رنگ و پوسیدهٔ گیاهان در خاک که آن را حاصلخیز می‌کند",
            answerFa = "گیاخاک",
            letters = listOf("گ", "ی", "ا", "خ", "ا", "ک", "ر", "س"),
            explanationFa = "گیاخاک مواد غذایی لازم برای رشد گیاهان را فراهم می‌سازد."
        ),
        WordPuzzleModel(
            id = "wp8",
            subjectId = SubjectId.SCIENCE,
            clueFa = "وسیله‌ای شفاف در آزمایشگاه که نور سفید را به رنگ‌های رنگین‌کمان تجزیه می‌کند",
            answerFa = "منشور",
            letters = listOf("م", "ن", "ش", "و", "ر", "ل", "ک"),
            explanationFa = "منشور پرتوهای رنگین نور خورشید را از یکدیگر جدا می‌کند."
        ),
        WordPuzzleModel(
            id = "wp9",
            subjectId = SubjectId.SCIENCE,
            clueFa = "سوراخ‌های بسیار ریز در رو و پشت برگ که هوا از آن‌ها رفت‌وآمد می‌کند",
            answerFa = "روزنه",
            letters = listOf("ر", "و", "ز", "ن", "ه", "س", "پ"),
            explanationFa = "گیاهان از راه روزنه‌ها اکسیژن دریافت و کربن‌دی‌اکسید دفع می‌کنند."
        ),
        WordPuzzleModel(
            id = "wp10",
            subjectId = SubjectId.MATH,
            clueFa = "خطی که یک زاویه را دقیقاً به دو زاویهٔ مساوی تقسیم می‌کند",
            answerFa = "نیمساز",
            letters = listOf("ن", "ی", "م", "س", "ا", "ز", "ق", "ط"),
            explanationFa = "نیمساز زاویهٔ ۱۲۰ درجه دو زاویهٔ ۶۰ درجه‌ای می‌سازد."
        ),
        WordPuzzleModel(
            id = "wp11",
            subjectId = SubjectId.MATH,
            clueFa = "یک چهارضلعی با دو ضلع موازی و دو ضلع غیرموازی",
            answerFa = "ذوزنقه",
            letters = listOf("ذ", "و", "ز", "ن", "ق", "ه", "م", "ر"),
            explanationFa = "مساحت ذوزنقه برابر (مجموع دو قاعده × ارتفاع) ÷ ۲ است."
        ),
        WordPuzzleModel(
            id = "wp12",
            subjectId = SubjectId.MATH,
            clueFa = "عدد ۱ با ۹ صفر در کنارش (ده‌تا صد میلیون)",
            answerFa = "میلیارد",
            letters = listOf("م", "ی", "ل", "ی", "ا", "ر", "د", "ک"),
            explanationFa = "هر ۱۰ تا ۱۰۰ میلیون برابر با یک میلیارد است."
        ),
        WordPuzzleModel(
            id = "wp13",
            subjectId = SubjectId.PERSIAN,
            clueFa = "شاعر بزرگ شیرازی و سرایندهٔ شعر «فضل خدا» در فارسی پنجم",
            answerFa = "سعدی",
            letters = listOf("س", "ع", "د", "ی", "ح", "ف", "ظ"),
            explanationFa = "سعدی شیرازی از بزرگ‌ترین شاعران و نویسندگان ادب فارسی است."
        ),
        WordPuzzleModel(
            id = "wp14",
            subjectId = SubjectId.PERSIAN,
            clueFa = "پزشک و دانشمند نامدار ایرانی که روش هوشمندانه‌ای برای ساخت بیمارستان به کار برد",
            answerFa = "رازی",
            letters = listOf("ر", "ا", "ز", "ی", "س", "ی", "ن"),
            explanationFa = "محمد زکریای رازی از بزرگ‌ترین پزشکان و شیمی‌دانان ایران و جهان است."
        ),
        WordPuzzleModel(
            id = "wp15",
            subjectId = SubjectId.SOCIAL,
            clueFa = "نام قدیمی شهر مدینه پیش از هجرت پیامبر اکرم (ص)",
            answerFa = "یثرب",
            letters = listOf("ی", "ث", "ر", "ب", "م", "ک", "ه"),
            explanationFa = "پس از هجرت پیامبر اکرم (ص) این شهر «مدینةالنبی» نام گرفت."
        ),
        WordPuzzleModel(
            id = "wp16",
            subjectId = SubjectId.SOCIAL,
            clueFa = "بلندترین قلهٔ ایران که در رشته‌کوه البرز جای دارد",
            answerFa = "دماوند",
            letters = listOf("د", "م", "ا", "و", "ن", "د", "س", "ب"),
            explanationFa = "قلهٔ دماوند نماد استواری ایران و بلندترین قلهٔ کشورمان است."
        ),
        WordPuzzleModel(
            id = "wp17",
            subjectId = SubjectId.HEDIEHA,
            clueFa = "شهری در کنار رود دجله که حرم مطهر امامان دهم و یازدهم در آن است",
            answerFa = "سامرا",
            letters = listOf("س", "ا", "م", "ر", "ا", "ن", "ج"),
            explanationFa = "حرم مطهر امام هادی (ع) و امام حسن عسکری (ع) در سامرا است."
        ),
        WordPuzzleModel(
            id = "wp18",
            subjectId = SubjectId.HEDIEHA,
            clueFa = "مکانی که پیامبر (ص) در ۱۸ ذی‌الحجه حضرت علی (ع) را جانشین خود معرفی کردند",
            answerFa = "غدیر",
            letters = listOf("غ", "د", "ی", "ر", "م", "ک", "ه"),
            explanationFa = "عید بزرگ غدیر خم یادآور معرفی ولایت حضرت علی (ع) است."
        )
    )

    val extraMemoryDecks: Map<String, List<Pair<String, String>>> = mapOf(
        "هندسه و اعشار" to listOf(
            "0.75" to "۳/۴",
            "0.25" to "۲۵٪",
            "۳۶۰°" to "مجموع زاویه چهارضلعی",
            "۱٬۰۰۰ cm³" to "۱ لیتر"
        ),
        "مطالعات اجتماعی" to listOf(
            "حرکت وضعی" to "شب و روز",
            "حرکت انتقالی" to "چهار فصل",
            "یثرب" to "نام قدیم مدینه",
            "فردوسی" to "شاهنامه"
        ),
        "هدیه‌های آسمان" to listOf(
            "غدیر خم" to "۱۸ ذی‌الحجه",
            "سامرا" to "امام هادی و عسکری (ع)",
            "نماز جمعه" to "۲ رکعت و ۲ خطبه",
            "خورشید پشت ابر" to "امام زمان (عج)"
        ),
        "شعر و ادب فارسی" to listOf(
            "سعدی" to "فضل خدا",
            "پروین اعتصامی" to "کار و تلاش",
            "قهرمان" to "شجاع و دلیر",
            "هم‌خانوادهٔ علم" to "معلم و تعلیم"
        )
    )
}
