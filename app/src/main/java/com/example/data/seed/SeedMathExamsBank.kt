package com.example.data.seed

import com.example.R
import com.example.domain.model.QuizQuestion
import com.example.domain.model.SubjectId

/**
 * Chapter-by-chapter official exam bank for the 1405 Iranian 5th-grade Math textbook (کد ۵۰۵).
 * Includes cropped textbook images for fraction addition & subtraction expressions.
 */
object SeedMathExamsBank {

    val fractionImageQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "fi1",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "حاصل جمع کسرهای تصویر برش‌خورده از کتاب (صفحه ۴۷) کدام است؟",
            formulaImageRes = R.drawable.img_frac_q_1_6_plus_1_5,
            formulaImageCaptionFa = "برش مستقیم از کار در کلاس صفحه ۴۷ کتاب ریاضی",
            options = listOf("[2/11]", "[11/30]", "[1/30]", "[2/30]"),
            correctIndex = 1,
            explanationFa = "مخرج مشترک ۶ و ۵ برابر ۳۰ است؛ پس صورت‌ها را تبدیل کرده و جمع می‌کنیم:",
            explanationFormula = "[5/30] + [6/30] = [11/30]"
        ),
        QuizQuestion(
            id = "fi2",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "حاصل عبارت داخل تصویر کتاب به صورت عدد مخلوط کدام است؟",
            formulaImageRes = R.drawable.img_frac_q_3_5_plus_2_3,
            formulaImageCaptionFa = "برش مستقیم از کار در کلاس صفحه ۴۷ کتاب ریاضی",
            options = listOf("[5/8]", "[1 4/15]", "[1 1/15]", "[15/19]"),
            correctIndex = 1,
            explanationFa = "مخرج مشترک ۵ و ۳ عدد ۱۵ است و پاسخ بزرگ‌تر از واحد می‌شود:",
            explanationFormula = "[9/15] + [10/15] = [19/15] = [1 4/15]"
        ),
        QuizQuestion(
            id = "fi3",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "حاصل تفریق تصویر زیر (صفحه ۴۷) کدام گزینه است؟",
            formulaImageRes = R.drawable.img_frac_q_7_4_minus_2_5,
            formulaImageCaptionFa = "برش مستقیم از کار در کلاس صفحه ۴۷ کتاب ریاضی",
            options = listOf("[1 7/20]", "[5/1]", "[27/9]", "[1 3/20]"),
            correctIndex = 0,
            explanationFa = "مخرج مشترک ۴ و ۵ برابر ۲۰ است:",
            explanationFormula = "[35/20] − [8/20] = [27/20] = [1 7/20]"
        ),
        QuizQuestion(
            id = "fi4",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "حاصل تفریق دو عدد مخلوط در تصویر کتاب (صفحه ۵۱) کدام است؟",
            formulaImageRes = R.drawable.img_frac_q_5_1_2_minus_1_1_3,
            formulaImageCaptionFa = "برش مستقیم از کار در کلاس صفحه ۵۱ کتاب ریاضی",
            options = listOf("[4 1/6]", "[4 1/3]", "[3 5/6]", "[4 5/6]"),
            correctIndex = 0,
            explanationFa = "صحیح‌ها از هم و کسرها با مخرج مشترک ۶ کم می‌شوند:",
            explanationFormula = "(5 − 1) + ([3/6] − [2/6]) = [4 1/6]"
        ),
        QuizQuestion(
            id = "fi5",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "حاصل تفریق نشان‌داده‌شده در تصویر زیر (صفحه ۵۱) چیست؟",
            formulaImageRes = R.drawable.img_frac_q_14_minus_1_4,
            formulaImageCaptionFa = "برش مستقیم از کار در کلاس صفحه ۵۱ کتاب ریاضی",
            options = listOf("[14 1/4]", "[13 1/4]", "[13 3/4]", "[12 3/4]"),
            correctIndex = 2,
            explanationFa = "۱ واحد از ۱۴ قرض می‌گیریم و به شکل چهارچهارم می‌نویسیم:",
            explanationFormula = "[13 4/4] − [1/4] = [13 3/4]"
        ),
        QuizQuestion(
            id = "fi6",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "حاصل تفریق با قرض گرفتن در تمرین صفحه ۵۱ کدام است؟",
            formulaImageRes = R.drawable.img_frac_q_5_2_5_minus_2_4_5,
            formulaImageCaptionFa = "برش مستقیم از تمرین ۱ صفحه ۵۱ کتاب ریاضی",
            options = listOf("[3 2/5]", "[2 3/5]", "[2 2/5]", "[3 3/5]"),
            correctIndex = 1,
            explanationFa = "چون ۲ از ۴ کمتر است، ۱ واحد از ۵ قرض می‌گیریم تا بشود ۴ و هفت‌پنجم:",
            explanationFormula = "[4 7/5] − [2 4/5] = [2 3/5]"
        ),
        QuizQuestion(
            id = "fi7",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "حاصل تفریق تصویر تمرین صفحه ۵۱ کدام است؟",
            formulaImageRes = R.drawable.img_frac_q_8_minus_3_1_4,
            formulaImageCaptionFa = "برش مستقیم از تمرین ۱ صفحه ۵۱ کتاب ریاضی",
            options = listOf("[5 1/4]", "[4 3/4]", "[5 3/4]", "[4 1/4]"),
            correctIndex = 1,
            explanationFa = "عدد ۸ را به ۷ و چهارچهارم تبدیل می‌کنیم و تفریق می‌زنیم:",
            explanationFormula = "[7 4/4] − [3 1/4] = [4 3/4]"
        ),
        QuizQuestion(
            id = "fi8",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "در تمرین ۶ صفحه ۵۲ کتاب، کدام روش حل نادرست است؟",
            formulaImageRes = R.drawable.img_frac_p52_tamrin6,
            formulaImageCaptionFa = "سه روش حل ارائه‌شده در کتاب درسی (صفحه ۵۲)",
            options = listOf("روش سمت راست", "روش وسطی", "روش سمت چپ", "هر سه درست هستند"),
            correctIndex = 1,
            explanationFa = "در روش وسطی، به جای قرض گرفتن، ۲ را با ۱ جابه‌جا تفریق کرده‌اند! پاسخ درست ۲ و چهارپنجم است:",
            explanationFormula = "[2 6/5] − [2/5] = [2 4/5]"
        )
    )

    val chapterExamQuestions: List<QuizQuestion> = listOf(
        // ─── فصل ۱: عددنویسی و الگوها ───
        QuizQuestion(
            id = "mch1_q1",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch1",
            promptFa = "ده‌تا ۱۰۰ میلیون برابر با کدام عدد است؟",
            mathFormula = "10 × 100,000,000 = ?",
            options = listOf("10,000,000", "100,000,000", "1,000,000,000", "10,000,000,000"),
            correctIndex = 2,
            explanationFa = "ده‌تا ۱۰۰ میلیون برابر با یک میلیارد (عدد ۱ با ۹ صفر) است."
        ),
        QuizQuestion(
            id = "mch1_q2",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch1",
            promptFa = "تقریب عدد ۶٬۴۲۰٬۰۰۰٬۰۰۰ تا یک میلیارد کدام است؟",
            mathFormula = "6,420,000,000 ≈ ?",
            options = listOf("6,000,000,000", "6,500,000,000", "7,000,000,000", "6,400,000,000"),
            correctIndex = 0,
            explanationFa = "رقم صدگان میلیون ۴ است (کمتر از ۵)؛ پس عدد به ۶ میلیارد نزدیک‌تر است."
        ),
        QuizQuestion(
            id = "mch1_q3",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch1",
            promptFa = "حاصل جمع دو عدد مرکّب زمانی زیر کدام است؟",
            mathFormula = "1h 50m + 2h 25m = ?",
            options = listOf("3h 75m", "4h 15m", "4h 25m", "3h 15m"),
            correctIndex = 1,
            explanationFa = "۵۰ + ۲۵ = ۷۵ دقیقه که برابر ۱ ساعت و ۱۵ دقیقه است؛ جمع کل می‌شود ۴ ساعت و ۱۵ دقیقه."
        ),
        QuizQuestion(
            id = "mch1_q4",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch1",
            promptFa = "پنجمین عدد در الگوی عددهای مثلثی (۱، ۳، ۶، ۱۰، ...) کدام است؟",
            mathFormula = "1 + 2 + 3 + 4 + 5 = ?",
            options = listOf("12", "14", "15", "20"),
            correctIndex = 2,
            explanationFa = "در الگوی مثلثی، جملهٔ پنجم جمع عددهای ۱ تا ۵ است که برابر ۱۵ می‌شود."
        ),
        QuizQuestion(
            id = "mch1_q5",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch1",
            promptFa = "هفتمین عدد در الگوی عددهای مربعی (۱، ۴، ۹، ۱۶، ...) کدام است؟",
            mathFormula = "7 × 7 = ?",
            options = listOf("36", "42", "49", "56"),
            correctIndex = 2,
            explanationFa = "هر جملهٔ الگوی مربعی برابر است با ضرب شمارهٔ جمله در خودش: ۷ × ۷ = ۴۹."
        ),

        // ─── فصل ۲: کسر (همراه با سؤالات تصویری برش‌خورده) ───
        QuizQuestion(
            id = "mch2_q1",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "عدد مخلوط زیر برابر با کدام کسر بزرگ‌تر از واحد است؟",
            mathFormula = "[3 2/5] = ?",
            options = listOf("[11/5]", "[17/5]", "[13/5]", "[15/5]"),
            correctIndex = 1,
            explanationFa = "عدد صحیح در مخرج ضرب و با صورت جمع می‌شود: (۳ × ۵) + ۲ = ۱۷.",
            explanationFormula = "[3 2/5] = [17/5]"
        ),
        QuizQuestion(
            id = "mch2_q2",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "حاصل تقسیم عدد ۳ بر کسر یک‌چهارم چند است؟",
            mathFormula = "3 ÷ [1/4] = ?",
            options = listOf("[3/4]", "[4/3]", "12", "7"),
            correctIndex = 2,
            explanationFa = "در هر واحد ۴ تا یک‌چهارم هست؛ پس در ۳ واحد ۱۲ تا یک‌چهارم داریم!"
        ),
        QuizQuestion(
            id = "mch2_q3",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "حاصل ضرب دو عدد مخلوط زیر کدام است؟",
            mathFormula = "[1 1/3] × [1 1/2] = ?",
            options = listOf("[1 1/6]", "2", "[2 1/2]", "[3/2]"),
            correctIndex = 1,
            explanationFa = "ابتدا هر دو را به کسر تبدیل می‌کنیم و سپس ساده می‌کنیم:",
            explanationFormula = "[4/3] × [3/2] = [12/6] = 2"
        ),

        // ─── فصل ۳: نسبت، تناسب و درصد ───
        QuizQuestion(
            id = "mch3_q1",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch3",
            promptFa = "در باغی ۱۰ درخت سیب و ۱۵ درخت گلابی هست. نسبت سیب به گلابی در ساده‌ترین شکل کدام است؟",
            mathFormula = "[10/15] = ?",
            options = listOf("[3/2]", "[2/3]", "[2/5]", "[1/3]"),
            correctIndex = 1,
            explanationFa = "صورت و مخرج را بر ۵ ساده می‌کنیم: ۱۰ ÷ ۵ = ۲ و ۱۵ ÷ ۵ = ۳."
        ),
        QuizQuestion(
            id = "mch3_q2",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch3",
            promptFa = "اگر خودرویی در ۳ ساعت ۱۸۰ کیلومتر طی کند، سرعت متوسط آن چند کیلومتر بر ساعت است؟",
            mathFormula = "180 ÷ 3 = ?",
            options = listOf("50 km/h", "60 km/h", "65 km/h", "90 km/h"),
            correctIndex = 1,
            explanationFa = "سرعت برابر است با مسافت طی‌شده تقسیم بر زمان حرکت."
        ),
        QuizQuestion(
            id = "mch3_q3",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch3",
            promptFa = "اگر ۲ مداد ۱۴٬۰۰۰ تومان باشد، قیمت ۵ مداد چقدر است؟",
            mathFormula = "[2/14,000] = [5/?]",
            options = listOf("28,000", "30,000", "35,000", "42,000"),
            correctIndex = 2,
            explanationFa = "قیمت ۱ مداد = ۷٬۰۰۰ تومان؛ پس قیمت ۵ مداد = ۵ × ۷٬۰۰۰ = ۳۵٬۰۰۰ تومان."
        ),
        QuizQuestion(
            id = "mch3_q4",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch3",
            promptFa = "تخفیف ۳۰ درصدی روی کتابی به قیمت ۲۰۰٬۰۰۰ تومان چقدر است؟",
            mathFormula = "30% × 200,000 = ?",
            options = listOf("30,000", "50,000", "60,000", "140,000"),
            correctIndex = 2,
            explanationFa = "۱۰٪ برابر ۲۰٬۰۰۰ تومان است؛ پس ۳۰٪ برابر ۳ × ۲۰٬۰۰۰ = ۶۰٬۰۰۰ تومان."
        ),

        // ─── فصل ۴: تقارن و چندضلعی‌ها ───
        QuizQuestion(
            id = "mch4_q1",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch4",
            promptFa = "یک مستطیل غیرمربع دقیقاً چند خط تقارن محوری دارد؟",
            options = listOf("0", "2", "3", "4"),
            correctIndex = 1,
            explanationFa = "مستطیل فقط ۲ خط تقارن محوری دارد که از وسط اضلاع روبه‌رو می‌گذرند (قطرها خط تقارن نیستند!)."
        ),
        QuizQuestion(
            id = "mch4_q2",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch4",
            promptFa = "کدام شکل هندسی مرکز تقارن ندارد؟",
            options = listOf("مربع", "مستطیل", "متوازی‌الاضلاع", "مثلث متساوی‌الاضلاع"),
            correctIndex = 3,
            explanationFa = "مثلث متساوی‌الاضلاع با ۱۸۰ درجه چرخش روی خودش نمی‌افتد، پس مرکز تقارن ندارد."
        ),
        QuizQuestion(
            id = "mch4_q3",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch4",
            promptFa = "نیمساز یک زاویهٔ ۱۲۰ درجه، آن را به دو زاویهٔ چند درجه‌ای تقسیم می‌کند؟",
            mathFormula = "120° ÷ 2 = ?",
            options = listOf("30°", "45°", "60°", "90°"),
            correctIndex = 2,
            explanationFa = "نیمساز زاویه را دقیقاً به دو زاویهٔ مساوی تقسیم می‌کند."
        ),
        QuizQuestion(
            id = "mch4_q4",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch4",
            promptFa = "سه زاویهٔ یک چهارضلعی ۸۰°، ۱۰۰° و ۱۲۰° هستند. زاویهٔ چهارم چند درجه است؟",
            mathFormula = "360° − (80° + 100° + 120°) = ?",
            options = listOf("50°", "60°", "70°", "80°"),
            correctIndex = 1,
            explanationFa = "مجموع زاویه‌های داخلی هر چهارضلعی ۳۶۰° است: ۳۶۰ − ۳۰۰ = ۶۰°."
        ),

        // ─── فصل ۵: عددهای اعشاری ───
        QuizQuestion(
            id = "mch5_q1",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch5",
            promptFa = "کدام عدد اعشاری از بقیه بزرگ‌تر است؟",
            options = listOf("0.45", "0.5", "0.409", "0.099"),
            correctIndex = 1,
            explanationFa = "۰.۵ برابر با ۰.۵۰ است که از ۰.۴۵ بزرگ‌تر می‌باشد."
        ),
        QuizQuestion(
            id = "mch5_q2",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch5",
            promptFa = "حاصل ضرب زیر برابر با کدام عدد است؟",
            mathFormula = "2.4 × 100 = ?",
            options = listOf("24", "240", "0.024", "2400"),
            correctIndex = 1,
            explanationFa = "در ضرب در ۱۰۰، ممیز دو مرتبه به سمت راست منتقل می‌شود: ۲۴۰."
        ),
        QuizQuestion(
            id = "mch5_q3",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch5",
            promptFa = "حاصل ضرب دو عدد اعشاری زیر کدام است؟",
            mathFormula = "0.2 × 0.3 = ?",
            options = listOf("0.6", "0.06", "6", "0.5"),
            correctIndex = 1,
            explanationFa = "۲ × ۳ = ۶ و چون مجموع رقم‌های اعشار ۲ رقم است، پاسخ ۰.۰۶ می‌شود."
        ),
        QuizQuestion(
            id = "mch5_q4",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch5",
            promptFa = "۷۵ سانتی‌متر برابر با چند متر است؟",
            mathFormula = "75 cm = ? m",
            options = listOf("7.5 m", "0.75 m", "0.075 m", "750 m"),
            correctIndex = 1,
            explanationFa = "هر متر ۱۰۰ سانتی‌متر است؛ بنابراین ۷۵ ÷ ۱۰۰ = ۰.۷۵ متر."
        ),

        // ─── فصل ۶: اندازه‌گیری ───
        QuizQuestion(
            id = "mch6_q1",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch6",
            promptFa = "مساحت ذوزنقه‌ای با قاعده‌های ۵ و ۹ سانتی‌متر و ارتفاع ۶ سانتی‌متر کدام است؟",
            mathFormula = "A = ((5 + 9) × 6) ÷ 2 = ?",
            options = listOf("28 cm²", "42 cm²", "54 cm²", "84 cm²"),
            correctIndex = 1,
            explanationFa = "۵ + ۹ = ۱۴؛ سپس ۱۴ × ۶ = ۸۴؛ و ۸۴ ÷ ۲ = ۴۲ سانتی‌متر مربع."
        ),
        QuizQuestion(
            id = "mch6_q2",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch6",
            promptFa = "محیط دایره‌ای با قطر ۱۰ سانتی‌متر (با تقریب π ≈ 3.14) کدام است؟",
            mathFormula = "C = 10 × 3.14 = ?",
            options = listOf("3.14 cm", "31.4 cm", "62.8 cm", "314 cm"),
            correctIndex = 1,
            explanationFa = "محیط دایره برابر قطر ضرب در ۳.۱۴ است: ۱۰ × ۳.۱۴ = ۳۱.۴ سانتی‌متر."
        ),
        QuizQuestion(
            id = "mch6_q3",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch6",
            promptFa = "۳ لیتر آب دقیقاً برابر با چند سانتی‌متر مکعب (یا سی‌سی) است؟",
            mathFormula = "3 L = ? cm³",
            options = listOf("30 cm³", "300 cm³", "3,000 cm³", "30,000 cm³"),
            correctIndex = 2,
            explanationFa = "هر لیتر برابر با ۱٬۰۰۰ سانتی‌متر مکعب (۱٬۰۰۰ میلی‌لیتر) است."
        ),
        QuizQuestion(
            id = "mch6_q4",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch6",
            promptFa = "حجم یک مکعب به ضلع ۵ سانتی‌متر چند سانتی‌متر مکعب است؟",
            mathFormula = "V = 5 × 5 × 5 = ?",
            options = listOf("25 cm³", "75 cm³", "100 cm³", "125 cm³"),
            correctIndex = 3,
            explanationFa = "۵ × ۵ = ۲۵ و ۲۵ × ۵ = ۱۲۵ سانتی‌متر مکعب."
        ),

        // ─── فصل ۷: آمار و احتمال ───
        QuizQuestion(
            id = "mch7_q1",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch7",
            promptFa = "برای نمایش تغییرات قد یک دانش‌آموز در طول ۵ سال کدام نمودار بهترین است؟",
            options = listOf("نمودار خط شکسته", "نمودار دایره‌ای", "شکل مثلثی", "خط تقارن"),
            correctIndex = 0,
            explanationFa = "نمودار خط شکسته تغییرات یک مقدار را در گذر زمان به وضوح نشان می‌دهد."
        ),
        QuizQuestion(
            id = "mch7_q2",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch7",
            promptFa = "میانگین پنج عدد ۱۰، ۱۲، ۱۴، ۱۶ و ۱۸ کدام است؟",
            mathFormula = "(10 + 12 + 14 + 16 + 18) ÷ 5 = ?",
            options = listOf("12", "13", "14", "15"),
            correctIndex = 2,
            explanationFa = "مجموع اعداد ۷۰ است و ۷۰ تقسیم بر ۵ برابر با ۱۴ می‌شود."
        ),
        QuizQuestion(
            id = "mch7_q3",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch7",
            promptFa = "در یک پرتاب تاس سالم، احتمال آمدن عدد ۷ کدام است؟",
            options = listOf("حتمی", "بیشتر", "برابر", "ناممکن"),
            correctIndex = 3,
            explanationFa = "روی تاس استاندارد فقط عددهای ۱ تا ۶ وجود دارد؛ پس آمدن ۷ ناممکن است."
        ),
        QuizQuestion(
            id = "mch7_q4",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch7",
            promptFa = "در کیسه‌ای ۴ مهرهٔ آبی و ۱ مهرهٔ قرمز هست. احتمال بیرون آمدن کدام مهره بیشتر است؟",
            options = listOf("آبی", "قرمز", "شانس برابر است", "ناممکن"),
            correctIndex = 0,
            explanationFa = "چون تعداد مهره‌های آبی بیشتر است، احتمال انتخاب آن هم بیشتر است."
        )
    )
}
