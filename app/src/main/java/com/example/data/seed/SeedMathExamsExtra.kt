package com.example.data.seed

import com.example.domain.model.QuizQuestion
import com.example.domain.model.SubjectId

/**
 * Expanded interactive Math quiz bank & expression challenges for the 1405 5th-grade Math textbook (کد ۵۰۵).
 * Every calculation and answer index has been strictly verified against the official curriculum.
 */
object SeedMathExamsExtra {

    val extraMathExpressions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "me13",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "حاصل جمع دو کسر هم‌مخرج زیر در ساده‌ترین شکل کدام است؟",
            mathFormula = "[3/8] + [1/8] = ?",
            options = listOf("[4/16]", "[1/2]", "[3/8]", "[1/4]"),
            correctIndex = 1,
            explanationFa = "مخرج ثابت می‌ماند و صورت‌ها جمع می‌شوند: ۳ + ۱ = ۴؛ سپس ساده می‌کنیم.",
            explanationFormula = "[4/8] = [1/2]"
        ),
        QuizQuestion(
            id = "me14",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "حاصل جمع دو عدد مخلوط زیر کدام است؟",
            mathFormula = "[1 2/5] + [2 1/5] = ?",
            options = listOf("[3 3/10]", "[3 3/5]", "[2 3/5]", "[4 1/5]"),
            correctIndex = 1,
            explanationFa = "عددهای صحیح با هم (۱ + ۲ = ۳) و کسرهای هم‌مخرج با هم جمع می‌شوند.",
            explanationFormula = "(1 + 2) + ([2/5] + [1/5]) = [3 3/5]"
        ),
        QuizQuestion(
            id = "me15",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "حاصل ضرب کسر در عدد صحیح زیر کدام است؟",
            mathFormula = "6 × [2/3] = ?",
            options = listOf("[2/18]", "4", "[12/18]", "6"),
            correctIndex = 1,
            explanationFa = "۶ در صورت ضرب و بر مخرج تقسیم می‌شود: (۶ × ۲) ÷ ۳ = ۱۲ ÷ ۳ = ۴.",
            explanationFormula = "[12/3] = 4"
        ),
        QuizQuestion(
            id = "me16",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "حاصل تقسیم دو کسر زیر برابر با کدام عدد است؟",
            mathFormula = "[3/4] ÷ [1/4] = ?",
            options = listOf("[3/16]", "3", "[1/3]", "4"),
            correctIndex = 1,
            explanationFa = "در سه‌چهارم دقیقاً ۳ تا یک‌چهارم وجود دارد!",
            explanationFormula = "[3/4] × [4/1] = [12/4] = 3"
        ),
        QuizQuestion(
            id = "me17",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch1",
            promptFa = "حاصل عبارت ترکیبی زیر با رعایت ترتیب عملیات کدام است؟",
            mathFormula = "(9 + 6) ÷ 3 + 4 = ?",
            options = listOf("9", "15", "7", "11"),
            correctIndex = 0,
            explanationFa = "اول داخل پرانتز (۹ + ۶ = ۱۵)، سپس تقسیم (۱۵ ÷ ۳ = ۵) و در آخر جمع (۵ + ۴ = ۹).",
            explanationFormula = "15 ÷ 3 + 4 = 5 + 4 = 9"
        ),
        QuizQuestion(
            id = "me18",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch5",
            promptFa = "حاصل جمع دو عدد اعشاری زیر کدام است؟",
            mathFormula = "3.7 + 1.25 = ?",
            options = listOf("4.32", "4.95", "5.05", "4.85"),
            correctIndex = 1,
            explanationFa = "ممیزها را زیر هم می‌گذاریم: ۳.۷۰ + ۱.۲۵ = ۴.۹۵.",
            explanationFormula = "3.70 + 1.25 = 4.95"
        ),
        QuizQuestion(
            id = "me19",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch5",
            promptFa = "حاصل تقسیم عدد اعشاری زیر بر ۱۰ کدام است؟",
            mathFormula = "45.6 ÷ 10 = ?",
            options = listOf("456", "4.56", "0.456", "45.06"),
            correctIndex = 1,
            explanationFa = "در تقسیم بر ۱۰، ممیز یک مرتبه به سمت چپ جابه‌جا می‌شود."
        ),
        QuizQuestion(
            id = "me20",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch3",
            promptFa = "کسر دوپنجم برابر با چند درصد است؟",
            mathFormula = "[2/5] = ? %",
            options = listOf("20%", "25%", "40%", "45%"),
            correctIndex = 2,
            explanationFa = "صورت و مخرج را در ۲۰ ضرب می‌کنیم تا مخرج ۱۰۰ شود:",
            explanationFormula = "[2/5] = [40/100] = 40%"
        ),
        QuizQuestion(
            id = "me21",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch3",
            promptFa = "۱۵ درصد از عدد ۲۰۰ برابر با چند است؟",
            mathFormula = "15% × 200 = ?",
            options = listOf("15", "20", "30", "35"),
            correctIndex = 2,
            explanationFa = "۱۰٪ از ۲۰۰ برابر ۲۰ و ۵٪ از ۲۰۰ برابر ۱۰ است؛ جمع آن‌ها ۳۰ می‌شود.",
            explanationFormula = "20 + 10 = 30"
        ),
        QuizQuestion(
            id = "me22",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch6",
            promptFa = "مساحت یک متوازی‌الاضلاع با قاعدهٔ ۹ و ارتفاع ۴ سانتی‌متر کدام است؟",
            mathFormula = "A = 9 × 4 = ?",
            options = listOf("13 cm²", "18 cm²", "26 cm²", "36 cm²"),
            correctIndex = 3,
            explanationFa = "مساحت متوازی‌الاضلاع برابر قاعده × ارتفاع است: ۹ × ۴ = ۳۶ سانتی‌متر مربع."
        ),
        QuizQuestion(
            id = "me23",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch6",
            promptFa = "مساحت لوزی به قطرهای ۱۰ و ۶ سانتی‌متر چند سانتی‌متر مربع است؟",
            mathFormula = "A = (10 × 6) ÷ 2 = ?",
            options = listOf("16 cm²", "30 cm²", "32 cm²", "60 cm²"),
            correctIndex = 1,
            explanationFa = "ضرب دو قطر تقسیم بر ۲: (۱۰ × ۶) ÷ ۲ = ۶۰ ÷ ۲ = ۳۰ سانتی‌متر مربع."
        ),
        QuizQuestion(
            id = "me24",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch7",
            promptFa = "میانگین چهار عدد ۸، ۱۲، ۱۶ و ۲۰ کدام است؟",
            mathFormula = "(8 + 12 + 16 + 20) ÷ 4 = ?",
            options = listOf("12", "13", "14", "16"),
            correctIndex = 2,
            explanationFa = "مجموع چهار عدد برابر ۵۶ است و ۵۶ تقسیم بر ۴ برابر با ۱۴ می‌شود.",
            explanationFormula = "56 ÷ 4 = 14"
        )
    )

    val extraChapterExamQuestions: List<QuizQuestion> = listOf(
        // ─── فصل ۱: عددنویسی و الگوها (+۵ سؤال) ───
        QuizQuestion(
            id = "mext_ch1_1",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch1",
            promptFa = "عدد «سه میلیارد و چهل میلیون و پانصد هزار» چگونه نوشته می‌شود؟",
            options = listOf("3,040,500,000", "3,400,500,000", "3,004,500,000", "3,040,050,000"),
            correctIndex = 0,
            explanationFa = "طبقهٔ میلیارد: ۳، طبقهٔ میلیون: ۰۴۰، طبقهٔ هزار: ۵۰۰، طبقهٔ یکی‌ها: ۰۰۰."
        ),
        QuizQuestion(
            id = "mext_ch1_2",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch1",
            promptFa = "در عدد ۷٬۸۲۵٬۴۱۰٬۰۰۰، ارزش مکانی رقم ۲ کدام است؟",
            options = listOf("۲۰۰ هزار", "۲ میلیون", "۲۰ میلیون", "۲۰۰ میلیون"),
            correctIndex = 2,
            explanationFa = "رقم ۲ در مرتبهٔ دهگان میلیون قرار دارد؛ پس ارزش آن ۲۰٬۰۰۰٬۰۰۰ است."
        ),
        QuizQuestion(
            id = "mext_ch1_3",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch1",
            promptFa = "حاصل تفریق دو زمان زیر کدام است؟",
            mathFormula = "4h 10m − 1h 35m = ?",
            options = listOf("3h 25m", "2h 35m", "2h 45m", "3h 35m"),
            correctIndex = 1,
            explanationFa = "۱ ساعت (۶۰ دقیقه) از ۴ ساعت قرض می‌گیریم: ۳ ساعت و ۷۰ دقیقه منهای ۱ ساعت و ۳۵ دقیقه می‌شود ۲ ساعت و ۳۵ دقیقه."
        ),
        QuizQuestion(
            id = "mext_ch1_4",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch1",
            promptFa = "ششمین عدد در الگوی عددی «۳، ۷، ۱۱، ۱۵، ...» کدام است؟",
            mathFormula = "3, 7, 11, 15, ?, ?",
            options = listOf("19", "21", "23", "25"),
            correctIndex = 2,
            explanationFa = "هر عدد ۴ واحد بیشتر از عدد قبلی است: پنجمین ۱۹ و ششمین ۲۳ می‌شود."
        ),
        QuizQuestion(
            id = "mext_ch1_5",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch1",
            promptFa = "حاصل عبارت ۲ + ۳ × ۵ − ۴ با رعایت اولویت عملیات چند است؟",
            mathFormula = "2 + 3 × 5 − 4 = ?",
            options = listOf("21", "13", "11", "9"),
            correctIndex = 1,
            explanationFa = "ابتدا ضرب (۳ × ۵ = ۱۵)، سپس از چپ به راست: ۲ + ۱۵ − ۴ = ۱۷ − ۴ = ۱۳."
        ),

        // ─── فصل ۲: کسر (+۵ سؤال) ───
        QuizQuestion(
            id = "mext_ch2_1",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "کسر بزرگ‌تر از واحد هفده‌چهارم برابر با کدام عدد مخلوط است؟",
            mathFormula = "[17/4] = ?",
            options = listOf("[3 5/4]", "[4 1/4]", "[4 3/4]", "[5 1/4]"),
            correctIndex = 1,
            explanationFa = "۱۷ تقسیم بر ۴ خارج‌قسمت ۴ و باقی‌مانده ۱ دارد؛ پس می‌شود چهار و یک‌چهارم.",
            explanationFormula = "17 ÷ 4 = 4 (باقی‌مانده 1)  ⇒  [4 1/4]"
        ),
        QuizQuestion(
            id = "mext_ch2_2",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "حاصل جمع یک‌دوم و یک‌چهارم و یک‌هشتم کدام است؟",
            mathFormula = "[1/2] + [1/4] + [1/8] = ?",
            options = listOf("[3/14]", "[7/8]", "[3/8]", "1"),
            correctIndex = 1,
            explanationFa = "مخرج مشترک هر سه کسر ۸ است: ۴/۸ + ۲/۸ + ۱/۸ = ۷/۸.",
            explanationFormula = "[4/8] + [2/8] + [1/8] = [7/8]"
        ),
        QuizQuestion(
            id = "mext_ch2_3",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "سارا دوپنجم یک کتاب ۴۰ صفحه‌ای را خواند. چند صفحه خوانده است؟",
            mathFormula = "[2/5] × 40 = ?",
            options = listOf("8 صفحه", "12 صفحه", "16 صفحه", "20 صفحه"),
            correctIndex = 2,
            explanationFa = "یک‌پنجم ۴۰ برابر ۸ صفحه است؛ پس دوپنجم آن برابر ۲ × ۸ = ۱۶ صفحه می‌شود."
        ),
        QuizQuestion(
            id = "mext_ch2_4",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "حاصل تقسیم دوپنجم بر ۳ کدام است؟",
            mathFormula = "[2/5] ÷ 3 = ?",
            options = listOf("[6/5]", "[2/15]", "[3/10]", "[5/6]"),
            correctIndex = 1,
            explanationFa = "برای تقسیم کسر بر عدد صحیح، مخرج در آن عدد ضرب می‌شود (یا در معکوس ۳ ضرب می‌کنیم).",
            explanationFormula = "[2/5] × [1/3] = [2/15]"
        ),
        QuizQuestion(
            id = "mext_ch2_5",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch2",
            promptFa = "کدام کسر با کسر سه‌چهارم مساوی نیست؟",
            mathFormula = "[3/4] ≠ ?",
            options = listOf("[6/8]", "[9/12]", "[12/16]", "[9/16]"),
            correctIndex = 3,
            explanationFa = "در سه‌چهارم، اگر صورت ۳ برابر شود (۹)، مخرج هم باید ۳ برابر شود (۱۲)، نه ۱۶."
        ),

        // ─── فصل ۳: نسبت، تناسب و درصد (+۵ سؤال) ───
        QuizQuestion(
            id = "mext_ch3_1",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch3",
            promptFa = "در کلاسی ۱۲ دانش‌آموز دختر و ۱۸ پسر هستند. نسبت پسرها به کل دانش‌آموزان کدام است؟",
            mathFormula = "[18/30] = ?",
            options = listOf("[2/3]", "[3/5]", "[2/5]", "[3/2]"),
            correctIndex = 1,
            explanationFa = "کل دانش‌آموزان ۱۲ + ۱۸ = ۳۰ نفر هستند؛ نسبت ۱۸ به ۳۰ با تقسیم بر ۶ ساده می‌شود: سه‌پنجم."
        ),
        QuizQuestion(
            id = "mext_ch3_2",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch3",
            promptFa = "اگر در جدول تناسب، ۳ دفتر ۶۰٬۰۰۰ تومان باشد، ۴ دفتر چند تومان می‌شود؟",
            mathFormula = "[3/60,000] = [4/?]",
            options = listOf("70,000", "75,000", "80,000", "90,000"),
            correctIndex = 2,
            explanationFa = "هر دفتر ۲۰٬۰۰۰ تومان است؛ پس ۴ × ۲۰٬۰۰۰ = ۸۰٬۰۰۰ تومان."
        ),
        QuizQuestion(
            id = "mext_ch3_3",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch3",
            promptFa = "اگر ۴۰ درصد از دانش‌آموزان یک مدرسهٔ ۲۵۰ نفری در تیم ورزش باشند، چند نفر ورزشکارند؟",
            mathFormula = "40% × 250 = ?",
            options = listOf("80 نفر", "90 نفر", "100 نفر", "125 نفر"),
            correctIndex = 2,
            explanationFa = "۱۰٪ از ۲۵۰ برابر ۲۵ نفر است؛ پس ۴۰٪ برابر ۴ × ۲۵ = ۱۰۰ نفر."
        ),
        QuizQuestion(
            id = "mext_ch3_4",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch3",
            promptFa = "کدام درصد معادل عدد اعشاری ۰.۲۵ است؟",
            mathFormula = "0.25 = ? %",
            options = listOf("2.5%", "25%", "50%", "75%"),
            correctIndex = 1,
            explanationFa = "۰.۲۵ یعنی بیست‌وپنج صدم که دقیقاً برابر ۲۵ درصد است."
        ),
        QuizQuestion(
            id = "mext_ch3_5",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch3",
            promptFa = "روی نقشه با مقیاس ۱ به ۱٬۰۰۰٬۰۰۰، هر ۱ سانتی‌متر برابر چند کیلومتر واقعی است؟",
            options = listOf("1 km", "10 km", "100 km", "1,000 km"),
            correctIndex = 1,
            explanationFa = "هر کیلومتر ۱۰۰٬۰۰۰ سانتی‌متر است؛ پس ۱٬۰۰۰٬۰۰۰ ÷ ۱۰۰٬۰۰۰ = ۱۰ کیلومتر."
        ),

        // ─── فصل ۴: تقارن و چندضلعی‌ها (+۵ سؤال) ───
        QuizQuestion(
            id = "mext_ch4_1",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch4",
            promptFa = "یک مربع دقیقاً چند خط تقارن محوری دارد؟",
            options = listOf("2", "3", "4", "8"),
            correctIndex = 2,
            explanationFa = "مربع ۴ خط تقارن دارد: ۲ خط عمود بر وسط اضلاع و ۲ قطر مربع."
        ),
        QuizQuestion(
            id = "mext_ch4_2",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch4",
            promptFa = "مجموع زاویه‌های داخلی یک پنج‌ضلعی چند درجه است؟",
            mathFormula = "(5 − 2) × 180° = ?",
            options = listOf("360°", "450°", "540°", "720°"),
            correctIndex = 2,
            explanationFa = "پنج‌ضلعی از یک رأس به ۳ مثلث تقسیم می‌شود: ۳ × ۱۸۰° = ۵۴۰°."
        ),
        QuizQuestion(
            id = "mext_ch4_3",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch4",
            promptFa = "در یک مثلث متساوی‌الاضلاع، اندازهٔ هر زاویهٔ داخلی چند درجه است؟",
            mathFormula = "180° ÷ 3 = ?",
            options = listOf("45°", "60°", "90°", "120°"),
            correctIndex = 1,
            explanationFa = "هر سه زاویهٔ مثلث متساوی‌الاضلاع مساوی‌اند و مجموعشان ۱۸۰° است؛ پس هر کدام ۶۰°."
        ),
        QuizQuestion(
            id = "mext_ch4_4",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch4",
            promptFa = "زاویه‌ای که اندازهٔ آن کمتر از ۹۰ درجه باشد چه نام دارد؟",
            options = listOf("زاویهٔ راست (قائمه)", "زاویهٔ باز (منفرجه)", "زاویهٔ تند (حاده)", "زاویهٔ نیم‌صفحه"),
            correctIndex = 2,
            explanationFa = "زاویهٔ کوچک‌تر از ۹۰° تند (حاده)، برابر ۹۰° راست، بین ۹۰° و ۱۸۰° باز و برابر ۱۸۰° نیم‌صفحه است."
        ),
        QuizQuestion(
            id = "mext_ch4_5",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch4",
            promptFa = "دایره چند خط تقارن محوری دارد؟",
            options = listOf("0", "2", "4", "بی‌شمار"),
            correctIndex = 3,
            explanationFa = "هر خطی که از مرکز دایره بگذرد خط تقارن دایره است؛ پس دایره بی‌شمار خط تقارن دارد."
        ),

        // ─── فصل ۵: عددهای اعشاری (+۵ سؤال) ───
        QuizQuestion(
            id = "mext_ch5_1",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch5",
            promptFa = "کدام عدد اعشاری برابر با سه‌چهارم است؟",
            mathFormula = "[3/4] = ?",
            options = listOf("0.34", "0.75", "0.25", "1.33"),
            correctIndex = 1,
            explanationFa = "صورت و مخرج را در ۲۵ ضرب می‌کنیم تا مخرج ۱۰۰ شود: ۷۵/۱۰۰ = ۰.۷۵."
        ),
        QuizQuestion(
            id = "mext_ch5_2",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch5",
            promptFa = "حاصل تفریق زیر کدام است؟",
            mathFormula = "10 − 3.45 = ?",
            options = listOf("7.45", "6.55", "6.65", "7.55"),
            correctIndex = 1,
            explanationFa = "۱۰.۰۰ − ۳.۴۵ = ۶.۵۵؛ دقت کنید که ۶.۵۵ + ۳.۴۵ دقیقاً ۱۰.۰۰ می‌شود."
        ),
        QuizQuestion(
            id = "mext_ch5_3",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch5",
            promptFa = "حاصل ضرب زیر برابر با کدام عدد است؟",
            mathFormula = "1.5 × 0.4 = ?",
            options = listOf("0.06", "0.6", "6.0", "1.9"),
            correctIndex = 1,
            explanationFa = "۱۵ × ۴ = ۶۰ و چون مجموع رقم‌های اعشار ۲ رقم است، ۰.۶۰ یعنی ۰.۶ می‌شود."
        ),
        QuizQuestion(
            id = "mext_ch5_4",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch5",
            promptFa = "در عدد اعشاری ۱۲.۳۴۵، رقم ۴ در کدام مرتبه قرار دارد؟",
            options = listOf("دهم", "صدم", "هزارم", "دهگان"),
            correctIndex = 1,
            explanationFa = "بعد از ممیز به ترتیب: ۳ (دهم)، ۴ (صدم) و ۵ (هزارم)."
        ),
        QuizQuestion(
            id = "mext_ch5_5",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch5",
            promptFa = "۲٬۵۰۰ گرم برابر با چند کیلوگرم است؟",
            mathFormula = "2,500 g = ? kg",
            options = listOf("0.25 kg", "2.5 kg", "25 kg", "250 kg"),
            correctIndex = 1,
            explanationFa = "هر کیلوگرم ۱٬۰۰۰ گرم است؛ پس ۲٬۵۰۰ ÷ ۱٬۰۰۰ = ۲.۵ کیلوگرم."
        ),

        // ─── فصل ۶: اندازه‌گیری (+۵ سؤال) ───
        QuizQuestion(
            id = "mext_ch6_1",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch6",
            promptFa = "محیط مستطیلی به طول ۸ و عرض ۵ سانتی‌متر کدام است؟",
            mathFormula = "P = (8 + 5) × 2 = ?",
            options = listOf("13 cm", "26 cm", "40 cm", "21 cm"),
            correctIndex = 1,
            explanationFa = "محیط مستطیل برابر (طول + عرض) × ۲ است: ۱۳ × ۲ = ۲۶ سانتی‌متر."
        ),
        QuizQuestion(
            id = "mext_ch6_2",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch6",
            promptFa = "اگر شعاع یک دایره ۴ سانتی‌متر باشد، محیط تقریبی آن (با π ≈ 3.14) کدام است؟",
            mathFormula = "d = 2 × 4 = 8  ⇒  C = 8 × 3.14 = ?",
            options = listOf("12.56 cm", "25.12 cm", "50.24 cm", "18.84 cm"),
            correctIndex = 1,
            explanationFa = "ابتدا قطر را می‌یابیم (۲ × ۴ = ۸)، سپس ۸ × ۳.۱۴ = ۲۵.۱۲ سانتی‌متر."
        ),
        QuizQuestion(
            id = "mext_ch6_3",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch6",
            promptFa = "مساحت مثلثی با قاعدهٔ ۱۰ و ارتفاع ۷ سانتی‌متر کدام است؟",
            mathFormula = "A = (10 × 7) ÷ 2 = ?",
            options = listOf("17 cm²", "35 cm²", "70 cm²", "30 cm²"),
            correctIndex = 1,
            explanationFa = "۱۰ × ۷ = ۷۰ و ۷۰ ÷ ۲ = ۳۵ سانتی‌متر مربع."
        ),
        QuizQuestion(
            id = "mext_ch6_4",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch6",
            promptFa = "گنجایش یک ظرف ۲٬۵۰۰ سانتی‌متر مکعب است. این ظرف چند لیتر آب جا می‌گیرد؟",
            mathFormula = "2,500 cm³ = ? L",
            options = listOf("0.25 L", "2.5 L", "25 L", "250 L"),
            correctIndex = 1,
            explanationFa = "هر ۱٬۰۰۰ سانتی‌متر مکعب برابر با ۱ لیتر است؛ پس ۲٬۵۰۰ ÷ ۱٬۰۰۰ = ۲.۵ لیتر."
        ),
        QuizQuestion(
            id = "mext_ch6_5",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch6",
            promptFa = "حجم یک مکعب‌مستطیل به ابعاد ۴، ۵ و ۱۰ سانتی‌متر کدام است؟",
            mathFormula = "V = 4 × 5 × 10 = ?",
            options = listOf("19 cm³", "90 cm³", "100 cm³", "200 cm³"),
            correctIndex = 3,
            explanationFa = "۴ × ۵ = ۲۰ و ۲۰ × ۱۰ = ۲۰۰ سانتی‌متر مکعب."
        ),

        // ─── فصل ۷: آمار و احتمال (+۵ سؤال) ───
        QuizQuestion(
            id = "mext_ch7_1",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch7",
            promptFa = "میانگین سه نمرهٔ ۱۶، ۱۸ و ۲۰ چند است؟",
            mathFormula = "(16 + 18 + 20) ÷ 3 = ?",
            options = listOf("17", "18", "19", "20"),
            correctIndex = 1,
            explanationFa = "جمع نمره‌ها ۵۴ است و ۵۴ تقسیم بر ۳ برابر ۱۸ می‌شود."
        ),
        QuizQuestion(
            id = "mext_ch7_2",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch7",
            promptFa = "اگر میانگین ۴ عدد برابر ۱۵ باشد، مجموع آن ۴ عدد چند است؟",
            mathFormula = "4 × 15 = ?",
            options = listOf("45", "50", "60", "75"),
            correctIndex = 2,
            explanationFa = "مجموع داده‌ها همیشه برابر است با: میانگین × تعداد داده‌ها = ۴ × ۱۵ = ۶۰."
        ),
        QuizQuestion(
            id = "mext_ch7_3",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch7",
            promptFa = "در پرتاب یک سکهٔ سالم، احتمال آمدن «رو» یا «پشت» چگونه است؟",
            options = listOf("حتمی", "بیشتر", "برابر (یک‌دوم)", "ناممکن"),
            correctIndex = 2,
            explanationFa = "سکه ۲ روی مساوی دارد؛ پس احتمال رو و پشت با هم برابر و مساوی نصف (۵۰٪) است."
        ),
        QuizQuestion(
            id = "mext_ch7_4",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch7",
            promptFa = "در پرتاب یک تاس سالم، احتمال آمدن عدد زوج (۲، ۴ یا ۶) کدام است؟",
            mathFormula = "[3/6] = ?",
            options = listOf("[1/6]", "[1/3]", "[1/2]", "[2/3]"),
            correctIndex = 2,
            explanationFa = "از ۶ وجه تاس، ۳ وجه زوج و ۳ وجه فرد هستند؛ پس احتمال زوج آمدن ۳ از ۶ یعنی نصف است."
        ),
        QuizQuestion(
            id = "mext_ch7_5",
            subjectId = SubjectId.MATH,
            chapterTag = "math_ch7",
            promptFa = "اگر تمام مهره‌های یک کیسه سبز باشند، احتمال بیرون آمدن مهرهٔ سبز کدام است؟",
            options = listOf("ناممکن", "کمتر", "برابر", "حتمی"),
            correctIndex = 3,
            explanationFa = "وقتی تنها مهره‌های سبز در کیسه هستند، انتخاب مهرهٔ سبز حتماً اتفاق می‌افتد (احتمال حتمی)."
        )
    )
}
