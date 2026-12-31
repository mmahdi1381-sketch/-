package com.example.data.seed

import com.example.domain.model.QuizQuestion
import com.example.domain.model.SubjectId

/**
 * Lesson-by-lesson question expansion covering EVERY lesson of Math (28 lessons)
 * and Science (12 lessons) in the 5th-grade Iranian curriculum.
 */
object SeedMathSciExpansionBank {

    val mathLessonQuestions: List<QuizQuestion> = listOf(
        // ─── فصل ۱: عددنویسی و الگوها (۴ درس) ───
        QuizQuestion(
            id = "exp_math_ch1_l1", subjectId = SubjectId.MATH, chapterTag = "math_ch1",
            promptFa = "حاصل ضرب ذهنی «۳۴۰ × ۱۰۰» کدام است؟",
            mathFormula = "340 × 100 = ?",
            options = listOf("۳,۴۰۰", "۳۴۰,۰۰۰", "۳۴,۰۰۰", "۳,۴۰۱"),
            correctIndex = 2,
            explanationFa = "برای ضرب عدد در ۱۰۰ دو صفر به سمت راست آن اضافه می‌کنیم: ۳۴,۰۰۰."
        ),
        QuizQuestion(
            id = "exp_math_ch1_l2", subjectId = SubjectId.MATH, chapterTag = "math_ch1",
            promptFa = "عدد «یک میلیارد» چند صفر دارد؟",
            mathFormula = "1,000,000,000",
            options = listOf("۹ صفر", "۶ صفر", "۷ صفر", "۸ صفر"),
            correctIndex = 0,
            explanationFa = "میلیون ۶ صفر و میلیارد ۱,۰۰۰ میلیون است، پس دقیقاً ۹ صفر دارد."
        ),
        QuizQuestion(
            id = "exp_math_ch1_l3", subjectId = SubjectId.MATH, chapterTag = "math_ch1",
            promptFa = "جمع ۲ ساعت و ۴۵ دقیقه با ۱ ساعت و ۳۰ دقیقه چقدر است؟",
            mathFormula = "2:45 + 1:30 = ?",
            options = listOf("۳ ساعت و ۱۵ دقیقه", "۳ ساعت و ۷۵ دقیقه", "۴ ساعت و ۳۰ دقیقه", "۴ ساعت و ۱۵ دقیقه"),
            correctIndex = 3,
            explanationFa = "۴۵ + ۳۰ = ۷۵ دقیقه که برابر ۱ ساعت و ۱۵ دقیقه است؛ جمع کل ۴ ساعت و ۱۵ دقیقه می‌شود."
        ),
        QuizQuestion(
            id = "exp_math_ch1_l4", subjectId = SubjectId.MATH, chapterTag = "math_ch1",
            promptFa = "شکل پنجم در الگوی عددهای مربعی (۱، ۴، ۹، ۱۶، ...) کدام عدد است؟",
            mathFormula = "1, 4, 9, 16, ?",
            options = listOf("۲۰", "۲۵", "۲۴", "۳۶"),
            correctIndex = 1,
            explanationFa = "در الگوی مربعی، جملهٔ nاُم برابر n × n است؛ پس ۵ × ۵ = ۲۵."
        ),

        // ─── فصل ۲: کسر (۵ درس) ───
        QuizQuestion(
            id = "exp_math_ch2_l1", subjectId = SubjectId.MATH, chapterTag = "math_ch2",
            promptFa = "کسر بزرگ‌تر از واحد [11/4] برابر با کدام عدد مخلوط است؟",
            mathFormula = "[11/4] = ?",
            options = listOf("[2 3/4]", "[3 1/4]", "[2 1/4]", "[1 3/4]"),
            correctIndex = 0,
            explanationFa = "تقسیم ۱۱ بر ۴ برابر ۲ و باقی‌مانده ۳ است؛ پس می‌شود ۲ و سه‌چهارم."
        ),
        QuizQuestion(
            id = "exp_math_ch2_l2", subjectId = SubjectId.MATH, chapterTag = "math_ch2",
            promptFa = "برای جمع کردن دو کسر با مخرج‌های متفاوت ابتدا چه کاری انجام می‌دهیم؟",
            options = listOf("مخرج‌ها را با هم جمع می‌کنیم", "مخرج مشترک می‌گیریم", "صورت‌ها را ضرب می‌کنیم", "مخرج بزرگ را حذف می‌کنیم"),
            correctIndex = 1,
            explanationFa = "با پیدا کردن کوچک‌ترین مخرج مشترک، برش‌های دو کسر هم‌اندازه می‌شوند."
        ),
        QuizQuestion(
            id = "exp_math_ch2_l3", subjectId = SubjectId.MATH, chapterTag = "math_ch2",
            promptFa = "حاصل ضرب [2/3] × [3/4] پس از ساده‌سازی کدام است؟",
            mathFormula = "[2/3] × [3/4] = ?",
            options = listOf("[5/7]", "[6/7]", "[1/2]", "[2/4]"),
            correctIndex = 2,
            explanationFa = "صورت در صورت و مخرج در مخرج: ۶ دوازدهم که ساده می‌شود و به یک‌دوم می‌رسد."
        ),
        QuizQuestion(
            id = "exp_math_ch2_l4", subjectId = SubjectId.MATH, chapterTag = "math_ch2",
            promptFa = "حاصل تقسیم 6 ÷ [1/2] برابر کدام عدد است؟",
            mathFormula = "6 ÷ [1/2] = ?",
            options = listOf("۳", "۶", "۱۲", "۹"),
            correctIndex = 2,
            explanationFa = "در تقسیم کسرها، عدد اول را در معکوس دومی ضرب می‌کنیم: ۶ × ۲ = ۱۲."
        ),
        QuizQuestion(
            id = "exp_math_ch2_l5", subjectId = SubjectId.MATH, chapterTag = "math_ch2",
            promptFa = "گام اول برای ضرب دو عدد مخلوط مانند [1 1/2] × [2 1/3] چیست؟",
            options = listOf("جمع عددهای صحیح", "حذف صورت کسرها", "تبدیل هر دو به کسر بزرگ‌تر از واحد", "جمع مخرج‌ها"),
            correctIndex = 2,
            explanationFa = "ابتدا هر عدد مخلوط را به کسر تبدیل می‌کنیم، سپس صورت در صورت و مخرج در مخرج ضرب می‌شود."
        ),

        // ─── فصل ۳: نسبت، تناسب و درصد (۴ درس) ───
        QuizQuestion(
            id = "exp_math_ch3_l1", subjectId = SubjectId.MATH, chapterTag = "math_ch3",
            promptFa = "اگر ۳ دفتر ۶۰ هزار تومان باشد، نرخ واحد (قیمت یک دفتر) چند تومان است؟",
            mathFormula = "60,000 ÷ 3 = ?",
            options = listOf("۱۵,۰۰۰ تومان", "۲۵,۰۰۰ تومان", "۲۰,۰۰۰ تومان", "۳۰,۰۰۰ تومان"),
            correctIndex = 2,
            explanationFa = "با تقسیم قیمت کل بر تعداد دفترها: ۶۰,۰۰۰ ÷ ۳ = ۲۰,۰۰۰ تومان."
        ),
        QuizQuestion(
            id = "exp_math_ch3_l2", subjectId = SubjectId.MATH, chapterTag = "math_ch3",
            promptFa = "کدام نسبت با نسبت [2/5] مساوی است؟",
            options = listOf("[3/6]", "[5/2]", "[4/10]", "[4/7]"),
            correctIndex = 2,
            explanationFa = "اگر صورت و مخرج [2/5] را در ۲ ضرب کنیم به [4/10] می‌رسیم."
        ),
        QuizQuestion(
            id = "exp_math_ch3_l3", subjectId = SubjectId.MATH, chapterTag = "math_ch3",
            promptFa = "در جدول تناسب، اگر ۲ لیتر رنگ برای ۸ متر مربع دیوار کافی باشد، برای ۲۰ متر مربع چند لیتر لازم است؟",
            mathFormula = "2 : 8 = ? : 20",
            options = listOf("۴ لیتر", "۵ لیتر", "۶ لیتر", "۸ لیتر"),
            correctIndex = 1,
            explanationFa = "هر لیتر ۴ متر مربع را رنگ می‌زند؛ پس ۲۰ ÷ ۴ = ۵ لیتر لازم است."
        ),
        QuizQuestion(
            id = "exp_math_ch3_l4", subjectId = SubjectId.MATH, chapterTag = "math_ch3",
            promptFa = "۲۵٪ از ۴۰۰ متر کدام مقدار است؟",
            mathFormula = "25% × 400 = ?",
            options = listOf("۵۰ متر", "۸۰ متر", "۱۲۵ متر", "۱۰۰ متر"),
            correctIndex = 3,
            explanationFa = "۲۵٪ یعنی یک‌چهارم؛ یک‌چهارم ۴۰۰ برابر ۱۰۰ متر است."
        ),

        // ─── فصل ۴: تقارن و چندضلعی‌ها (۴ درس) ───
        QuizQuestion(
            id = "exp_math_ch4_l1", subjectId = SubjectId.MATH, chapterTag = "math_ch4",
            promptFa = "یک مثلث متساوی‌الاضلاع چند خط تقارن محوری دارد؟",
            options = listOf("۱ خط", "۳ خط", "۲ خط", "۶ خط"),
            correctIndex = 1,
            explanationFa = "در مثلث متساوی‌الاضلاع هر ارتفاع خط تقارن است؛ پس ۳ خط تقارن دارد."
        ),
        QuizQuestion(
            id = "exp_math_ch4_l2", subjectId = SubjectId.MATH, chapterTag = "math_ch4",
            promptFa = "اگر شکلی را به اندازهٔ ۱۸۰ درجه حول یک نقطه بچرخانیم و روی خودش منطبق شود، چه تقارنی دارد؟",
            options = listOf("فقط خط تقارن عمودی", "بدون تقارن", "تقارن مرکزی", "تقارن ۶۰ درجه"),
            correctIndex = 2,
            explanationFa = "انطباق کامل پس از چرخش نیم‌دور (۱۸۰ درجه) تعریف تقارن مرکزی است."
        ),
        QuizQuestion(
            id = "exp_math_ch4_l3", subjectId = SubjectId.MATH, chapterTag = "math_ch4",
            promptFa = "نیم‌ساز یک زاویهٔ ۱۲۰ درجه، آن را به دو زاویهٔ چند درجه‌ای تقسیم می‌کند؟",
            mathFormula = "120° ÷ 2 = ?",
            options = listOf("۴۰ درجه", "۵۰ درجه", "۹۰ درجه", "۶۰ درجه"),
            correctIndex = 3,
            explanationFa = "نیم‌ساز زاویه را دقیقاً نصف می‌کند؛ پس هر بخش ۶۰ درجه است."
        ),
        QuizQuestion(
            id = "exp_math_ch4_l4", subjectId = SubjectId.MATH, chapterTag = "math_ch4",
            promptFa = "مجموع زاویه‌های داخلی یک چهارضلعی همیشه چند درجه است؟",
            options = listOf("۱۸۰ درجه", "۲۷۰ درجه", "۳۶۰ درجه", "۵۴۰ درجه"),
            correctIndex = 2,
            explanationFa = "هر چهارضلعی به دو مثلث تقسیم می‌شود و ۲ × ۱۸۰ = ۳۶۰ درجه است."
        ),

        // ─── فصل ۵: عددهای اعشاری (۴ درس) ───
        QuizQuestion(
            id = "exp_math_ch5_l1", subjectId = SubjectId.MATH, chapterTag = "math_ch5",
            promptFa = "ارزش مکانی رقم ۷ در عدد اعشاری «۴.۳۷۵» چیست؟",
            mathFormula = "4.375",
            options = listOf("صدم", "دهم", "هزارم", "یکان"),
            correctIndex = 0,
            explanationFa = "رقم اول بعد از ممیز دهم (۳) و رقم دوم صدم (۷) است."
        ),
        QuizQuestion(
            id = "exp_math_ch5_l2", subjectId = SubjectId.MATH, chapterTag = "math_ch5",
            promptFa = "حاصل جمع «۲.۶ + ۱.۷» کدام است؟",
            mathFormula = "2.6 + 1.7 = ?",
            options = listOf("۴.۳", "۳.۳", "۴.۱۳", "۳.۱۳"),
            correctIndex = 0,
            explanationFa = "۶ دهم + ۷ دهم = ۱۳ دهم (۱ واحد و ۳ دهم)؛ جمع کل ۴.۳ می‌شود."
        ),
        QuizQuestion(
            id = "exp_math_ch5_l3", subjectId = SubjectId.MATH, chapterTag = "math_ch5",
            promptFa = "حاصل تفریق «۵.۴ − ۲.۸» برابر کدام عدد است؟",
            mathFormula = "5.4 − 2.8 = ?",
            options = listOf("۳.۴", "۳.۶", "۲.۶", "۲.۴"),
            correctIndex = 2,
            explanationFa = "ممیزها را زیر هم می‌نویسیم و با انتقال ۱ واحد: ۵.۴ − ۲.۸ = ۲.۶."
        ),
        QuizQuestion(
            id = "exp_math_ch5_l4", subjectId = SubjectId.MATH, chapterTag = "math_ch5",
            promptFa = "در ضرب «۰.۴ × ۰.۵» نتیجه چند است؟",
            mathFormula = "0.4 × 0.5 = ?",
            options = listOf("۲", "۰.۲", "۰.۰۲", "۰.۹"),
            correctIndex = 1,
            explanationFa = "۴ × ۵ = ۲۰ و با ۲ رقم اعشار می‌شود ۰.۲۰ که برابر ۰.۲ است."
        ),

        // ─── فصل ۶: اندازه‌گیری (۴ درس) ───
        QuizQuestion(
            id = "exp_math_ch6_l1", subjectId = SubjectId.MATH, chapterTag = "math_ch6",
            promptFa = "مساحت لوزی به قطرهای ۶ و ۸ سانتی‌متر چقدر است؟",
            mathFormula = "(6 × 8) ÷ 2 = ?",
            options = listOf("۲۴ سانتی‌متر مربع", "۱۲ سانتی‌متر مربع", "۴۸ سانتی‌متر مربع", "۱۴ سانتی‌متر مربع"),
            correctIndex = 0,
            explanationFa = "مساحت لوزی برابر حاصل‌ضرب دو قطر تقسیم بر ۲ است: ۴۸ ÷ ۲ = ۲۴."
        ),
        QuizQuestion(
            id = "exp_math_ch6_l2", subjectId = SubjectId.MATH, chapterTag = "math_ch6",
            promptFa = "اگر قطر دایره‌ای ۱۰ سانتی‌متر باشد، محیط تقریبی آن (با عدد پی ۳.۱۴) چقدر است؟",
            mathFormula = "C = 10 × 3.14",
            options = listOf("۳.۱۴ سانتی‌متر", "۶۲.۸ سانتی‌متر", "۳۱.۴ سانتی‌متر", "۱۳.۱۴ سانتی‌متر"),
            correctIndex = 2,
            explanationFa = "محیط دایره = قطر × ۳.۱۴؛ پس ۱۰ × ۳.۱۴ = ۳۱.۴ سانتی‌متر."
        ),
        QuizQuestion(
            id = "exp_math_ch6_l3", subjectId = SubjectId.MATH, chapterTag = "math_ch6",
            promptFa = "حجم یک مکعب مستطیل به ابعاد ۴، ۵ و ۳ سانتی‌متر کدام است؟",
            mathFormula = "V = 4 × 5 × 3",
            options = listOf("۱۲ سانتی‌متر مکعب", "۶۰ سانتی‌متر مکعب", "۲۰ سانتی‌متر مکعب", "۴۰ سانتی‌متر مکعب"),
            correctIndex = 1,
            explanationFa = "حجم مکعب مستطیل برابر طول × عرض × ارتفاع = ۶۰ سانتی‌متر مکعب است."
        ),
        QuizQuestion(
            id = "exp_math_ch6_l4", subjectId = SubjectId.MATH, chapterTag = "math_ch6",
            promptFa = "هر ۲ لیتر برابر با چند سانتی‌متر مکعب است؟",
            mathFormula = "2 L = ? cm³",
            options = listOf("۲,۰۰۰", "۲۰۰", "۱,۰۰۰", "۲۰,۰۰۰"),
            correctIndex = 0,
            explanationFa = "هر ۱ لیتر برابر ۱,۰۰۰ سانتی‌متر مکعب (سی‌سی) است؛ پس ۲ لیتر می‌شود ۲,۰۰۰."
        ),

        // ─── فصل ۷: آمار و احتمال (۳ درس) ───
        QuizQuestion(
            id = "exp_math_ch7_l1", subjectId = SubjectId.MATH, chapterTag = "math_ch7",
            promptFa = "برای نمایش سریع درصد سهم بخش‌های یک کل، کدام نمودار مناسب‌تر است؟",
            options = listOf("خط تقارن", "جدول ارزش مکانی", "محور اعداد", "نمودار دایره‌ای"),
            correctIndex = 3,
            explanationFa = "نمودار دایره‌ای نسبت و درصد هر بخش به کل را به‌خوبی نشان می‌دهد."
        ),
        QuizQuestion(
            id = "exp_math_ch7_l2", subjectId = SubjectId.MATH, chapterTag = "math_ch7",
            promptFa = "میانگین چهار عدد ۱۲، ۱۶، ۱۸ و ۱۴ کدام است؟",
            mathFormula = "(12 + 16 + 18 + 14) ÷ 4",
            options = listOf("۱۴", "۱۶", "۱۷", "۱۵"),
            correctIndex = 3,
            explanationFa = "مجموع اعداد ۶۰ است و با تقسیم بر تعداد (۴)، میانگین برابر ۱۵ می‌شود."
        ),
        QuizQuestion(
            id = "exp_math_ch7_l3", subjectId = SubjectId.MATH, chapterTag = "math_ch7",
            promptFa = "در پرتاب یک تاس معمولی، احتمال آمدن عدد زوج (۲، ۴ یا ۶) کدام است؟",
            options = listOf("[1/6]", "[1/3]", "[2/3]", "[1/2]"),
            correctIndex = 3,
            explanationFa = "از ۶ حالت ممکن، ۳ حالت زوج هستند؛ پس احتمال سه‌ششم یا یک‌دوم است."
        )
    )

    val scienceLessonQuestions: List<QuizQuestion> = listOf(
        // ─── بخش ۱: کاوشگری، ماده و نور (۳ درس) ───
        QuizQuestion(
            id = "exp_sci_ch1_l1", subjectId = SubjectId.SCIENCE, chapterTag = "sci_ch1",
            promptFa = "در مسابقه فرفره‌های چرخان، اگر بخواهیم اثر «طول بال» را بررسی کنیم، کدام عامل را باید تغییر دهیم؟",
            options = listOf("همهٔ ویژگی‌ها با هم", "فقط طول بال فرفره‌ها", "فقط رنگ مداد", "نام دانش‌آموز"),
            correctIndex = 1,
            explanationFa = "برای آزمایش عادلانه، تنها عامل مورد بررسی (طول بال) را تغییر می‌دهیم و بقیه را ثابت نگه می‌داریم."
        ),
        QuizQuestion(
            id = "exp_sci_ch1_l2", subjectId = SubjectId.SCIENCE, chapterTag = "sci_ch1",
            promptFa = "کدام گزینه یک «تغییر فیزیکی» است و مادهٔ جدیدی ساخته نمی‌شود؟",
            options = listOf("سوختن چوب", "زنگ زدن آهن", "ذوب شدن یخ", "فاسد شدن میوه"),
            correctIndex = 2,
            explanationFa = "در ذوب شدن یخ فقط حالت آب عوض می‌شود و ماهیت ماده تغییر نمی‌کند."
        ),
        QuizQuestion(
            id = "exp_sci_ch1_l3", subjectId = SubjectId.SCIENCE, chapterTag = "sci_ch1",
            promptFa = "کدام وسیله می‌تواند نور سفید خورشید را به هفت رنگ رنگین‌کمان تجزیه کند؟",
            options = listOf("آینهٔ سیاه", "کاغذ مقوایی", "منشور شیشه‌ای", "تخته چوبی"),
            correctIndex = 2,
            explanationFa = "منشور و قطره‌های باران نور سفید را می‌شکنند و به رنگ‌های طیف رنگین‌کمان تجزیه می‌کنند."
        ),

        // ─── بخش ۲: تاریخ زمین و بدن انسان (۴ درس) ───
        QuizQuestion(
            id = "exp_sci_ch2_l4", subjectId = SubjectId.SCIENCE, chapterTag = "sci_ch2",
            promptFa = "پیدا شدن فسیل ماهی در یک منطقهٔ کوهستانی نشان می‌دهد که آنجا در گذشته چه بوده است؟",
            options = listOf("بیابان خشک", "جنگل سوزنی‌برگ", "آتشفشان فعال", "دریا یا اقیانوس"),
            correctIndex = 3,
            explanationFa = "فسیل‌های دریایی ثابت می‌کنند که آن منطقه میلیون‌ها سال پیش زیر آب دریا بوده است."
        ),
        QuizQuestion(
            id = "exp_sci_ch2_l5", subjectId = SubjectId.SCIENCE, chapterTag = "sci_ch2",
            promptFa = "کدام بخش از دستگاه حرکتی با انقباض خود استخوان‌ها را به حرکت درمی‌آورد؟",
            options = listOf("پوست", "ناخن", "مو", "ماهیچه‌ها"),
            correctIndex = 3,
            explanationFa = "ماهیچه‌ها به کمک زردپی‌ها به استخوان متصل‌اند و با کوتاه و کشیده شدن حرکت می‌سازند."
        ),
        QuizQuestion(
            id = "exp_sci_ch2_l6", subjectId = SubjectId.SCIENCE, chapterTag = "sci_ch2",
            promptFa = "کدام قسمت چشم مانند عدسی نور را روی پردهٔ شبکیه متمرکز می‌کند؟",
            options = listOf("ابرو", "عدسی چشم", "پلک", "مژه"),
            correctIndex = 1,
            explanationFa = "عدسی چشم نور ورودی از مردمک را تنظیم می‌کند تا تصویر واضح روی شبکیه بیفتد."
        ),
        QuizQuestion(
            id = "exp_sci_ch2_l7", subjectId = SubjectId.SCIENCE, chapterTag = "sci_ch2",
            promptFa = "مرکز اصلی فرماندهی و پردازش پیام‌های حسی در بدن انسان کدام اندام است؟",
            options = listOf("معده", "ریه", "کلیه", "مغز"),
            correctIndex = 3,
            explanationFa = "مغز پیام‌های رسیده از اعصاب حواس پنج‌گانه را تحلیل می‌کند و دستور مناسب می‌دهد."
        ),

        // ─── بخش ۳: ماشین‌های ساده (۲ درس) ───
        QuizQuestion(
            id = "exp_sci_ch3_l8", subjectId = SubjectId.SCIENCE, chapterTag = "sci_ch3",
            promptFa = "در یک اهرم مانند «قیچی»، تکیه‌گاه در کجا قرار دارد؟",
            options = listOf("بین دست (نیرو) و کاغذ (جسم)", "در نوک تیغه", "در انتهای دسته", "بیرون از قیچی"),
            correctIndex = 0,
            explanationFa = "پیچ وسط قیچی تکیه‌گاه است که بین نیرو و جسم قرار می‌گیرد."
        ),
        QuizQuestion(
            id = "exp_sci_ch3_l9", subjectId = SubjectId.SCIENCE, chapterTag = "sci_ch3",
            promptFa = "کدام ابزار روزمره نمونه‌ای از «سطح شیب‌دار» است؟",
            options = listOf("رمپ ویلچر", "آینه", "خط‌کش صاف", "شیشه پنجره"),
            correctIndex = 0,
            explanationFa = "سطح شیب‌دار مانند رمپ بالا بردن اجسام سنگین را با نیروی کمتر آسان‌تر می‌کند."
        ),

        // ─── بخش ۴: خاک و گیاهان (۳ درس) ───
        QuizQuestion(
            id = "exp_sci_ch4_l10", subjectId = SubjectId.SCIENCE, chapterTag = "sci_ch4",
            promptFa = "وجود کدام ماده در خاک آن را برای رشد گیاهان حاصل‌خیز و تیره‌رنگ‌تر می‌کند؟",
            options = listOf("گیاخاک (هوموس)", "پلاستیک خردشده", "شن خالص خشک", "شیشه"),
            correctIndex = 0,
            explanationFa = "بقایای پوسیدهٔ گیاهان و جانداران که گیاخاک نام دارد سرشار از مواد غذایی است."
        ),
        QuizQuestion(
            id = "exp_sci_ch4_l11", subjectId = SubjectId.SCIENCE, chapterTag = "sci_ch4",
            promptFa = "کدام گیاهان برای رشد مناسب به آب و هوای گرم‌تر یا مراقبت بیشتر در فصل سرد نیاز دارند؟",
            options = listOf("فقط سنگ‌های آذرین", "گیاهان گلخانه‌ای و گرمسیری", "قارچ‌های مصنوعی", "شن‌های ساحلی"),
            correctIndex = 1,
            explanationFa = "در کشاورزی و گلخانه دما، نور و رطوبت را متناسب با نیاز هر گیاه تنظیم می‌کنیم."
        ),
        QuizQuestion(
            id = "exp_sci_ch4_l12", subjectId = SubjectId.SCIENCE, chapterTag = "sci_ch4",
            promptFa = "وظیفهٔ اصلی «آوندها» در ساقهٔ گیاه چیست؟",
            options = listOf("تولید سنگ در زمین", "انتقال آب و مواد غذایی بین ریشه و برگ", "جلوگیری از رشد برگ", "ساختن خاک جدید"),
            correctIndex = 1,
            explanationFa = "آوندها مانند لوله‌های بسیار نازک آب و املاح جذب‌شده توسط ریشه را به برگ می‌رسانند."
        )
    )
}
