package com.example.data.seed

import com.example.domain.model.QuizQuestion
import com.example.domain.model.SubjectId
import com.example.domain.model.WordPuzzleModel

object SeedQuizBank {

    val mathExpressionQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "me1",
            subjectId = SubjectId.MATH,
            promptFa = "حاصل جمع دو کسر مقابل در ساده‌ترین شکل کدام است؟",
            mathFormula = "[5/6] − [1/3] = ?",
            options = listOf("[4/3]", "[1/2]", "[4/6]", "[2/3]"),
            correctIndex = 1,
            explanationFa = "ابتدا مخرج مشترک ۶ می‌گیریم و در پایان کسر را ساده می‌کنیم:",
            explanationFormula = "[5/6] − [2/6] = [3/6] = [1/2]"
        ),
        QuizQuestion(
            id = "me2",
            subjectId = SubjectId.MATH,
            promptFa = "حاصل ضرب کسرهای زیر پس از ساده‌سازی برابر با چیست؟",
            mathFormula = "[3/4] × [2/3] = ?",
            options = listOf("[5/7]", "[1/2]", "[5/12]", "[2/4]"),
            correctIndex = 1,
            explanationFa = "صورت در صورت و مخرج در مخرج ضرب می‌شود و سپس بر ۶ ساده می‌گردد:",
            explanationFormula = "[3/4] × [2/3] = [6/12] = [1/2]"
        ),
        QuizQuestion(
            id = "me3",
            subjectId = SubjectId.MATH,
            promptFa = "حاصل تقسیم کسر زیر بر عدد ۲ کدام است؟",
            mathFormula = "[2/3] ÷ 2 = ?",
            options = listOf("[1/3]", "[4/3]", "[2/6]", "[1/6]"),
            correctIndex = 0,
            explanationFa = "تقسیم بر ۲ برابر با ضرب در معکوس ۲ (یعنی یک‌دوم) است:",
            explanationFormula = "[2/3] × [1/2] = [2/6] = [1/3]"
        ),
        QuizQuestion(
            id = "me4",
            subjectId = SubjectId.MATH,
            promptFa = "با رعایت اولویت انجام عملیات ریاضی، پاسخ درست کدام است؟",
            mathFormula = "18 − 2 × (3 + 4) = ?",
            options = listOf("112", "4", "14", "16"),
            correctIndex = 1,
            explanationFa = "ابتدا پرانتز، سپس ضرب و در پایان تفریق انجام می‌شود:",
            explanationFormula = "18 − 2 × 7 = 18 − 14 = 4"
        ),
        QuizQuestion(
            id = "me5",
            subjectId = SubjectId.MATH,
            promptFa = "حاصل جمع دو عدد اعشاری مقابل کدام است؟",
            mathFormula = "1.4 + 2.65 = ?",
            options = listOf("3.69", "4.05", "3.95", "4.15"),
            correctIndex = 1,
            explanationFa = "با هم‌تراز کردن ممیزها (۱.۴۰ + ۲.۶۵) جمع را به‌سادگی انجام می‌دهیم:",
            explanationFormula = "1.40 + 2.65 = 4.05"
        ),
        QuizQuestion(
            id = "me6",
            subjectId = SubjectId.MATH,
            promptFa = "حاصل تفریق اعشاری زیر برابر با چند است؟",
            mathFormula = "5 − 2.35 = ?",
            options = listOf("3.35", "2.65", "2.75", "3.65"),
            correctIndex = 1,
            explanationFa = "عدد ۵ را به‌صورت ۵.۰۰ می‌نویسیم و سپس تفریق ستونی می‌زنیم:",
            explanationFormula = "5.00 − 2.35 = 2.65"
        ),
        QuizQuestion(
            id = "me7",
            subjectId = SubjectId.MATH,
            promptFa = "کسر سه‌چهارم معادل کدام درصد است؟",
            mathFormula = "[3/4] = [?/100] = ?%",
            options = listOf("25%", "50%", "75%", "80%"),
            correctIndex = 2,
            explanationFa = "صورت و مخرج را در ۲۵ ضرب می‌کنیم تا مخرج ۱۰۰ شود:",
            explanationFormula = "[3/4] = [75/100] = 75%"
        ),
        QuizQuestion(
            id = "me8",
            subjectId = SubjectId.MATH,
            promptFa = "۲۰ درصد از عدد ۱۵۰ برابر با چند است؟",
            mathFormula = "20% × 150 = ?",
            options = listOf("20", "25", "30", "45"),
            correctIndex = 2,
            explanationFa = "۲۰ درصد برابر با یک‌پنجم است؛ پس ۱۵۰ را بر ۵ تقسیم می‌کنیم:",
            explanationFormula = "[1/5] × 150 = 30"
        ),
        QuizQuestion(
            id = "me9",
            subjectId = SubjectId.MATH,
            promptFa = "مساحت مثلثی با قاعده ۱۲ و ارتفاع ۵ سانتی‌متر کدام است؟",
            mathFormula = "A = (12 × 5) ÷ 2 = ?",
            options = listOf("60 cm²", "30 cm²", "17 cm²", "34 cm²"),
            correctIndex = 1,
            explanationFa = "مساحت مثلث برابر نصف حاصل‌ضرب قاعده در ارتفاع برحسب سانتی‌متر مربع است:",
            explanationFormula = "A = 60 ÷ 2 = 30 cm²"
        ),
        QuizQuestion(
            id = "me10",
            subjectId = SubjectId.MATH,
            promptFa = "حجم مکعب مستطیل با ابعاد ۶، ۳ و ۲ سانتی‌متر چقدر است؟",
            mathFormula = "V = 6 × 3 × 2 = ?",
            options = listOf("11 cm³", "18 cm³", "36 cm³", "24 cm³"),
            correctIndex = 2,
            explanationFa = "حجم مکعب مستطیل = طول × عرض × ارتفاع (برحسب سانتی‌متر مکعب):",
            explanationFormula = "V = 18 × 2 = 36 cm³"
        ),
        QuizQuestion(
            id = "me11",
            subjectId = SubjectId.MATH,
            promptFa = "میانگین سه عدد زیر برابر با چند است؟",
            mathFormula = "(10 + 14 + 18) ÷ 3 = ?",
            options = listOf("12", "14", "15", "16"),
            correctIndex = 1,
            explanationFa = "ابتدا سه عدد را جمع می‌زنیم (۴۲) و بر تعدادشان (۳) تقسیم می‌کنیم:",
            explanationFormula = "42 ÷ 3 = 14"
        ),
        QuizQuestion(
            id = "me12",
            subjectId = SubjectId.MATH,
            promptFa = "در یک مثلث، دو زاویه ۶۰° و ۷۰° هستند. اندازهٔ زاویهٔ سوم چند درجه است؟",
            mathFormula = "180° − (60° + 70°) = ?",
            options = listOf("40°", "50°", "60°", "130°"),
            correctIndex = 1,
            explanationFa = "مجموع زاویه‌های داخلی هر مثلث همیشه ۱۸۰ درجه است:",
            explanationFormula = "180° − 130° = 50°"
        )
    )

    val quizQuestions: List<QuizQuestion> = listOf(
        // Math
        QuizQuestion(
            id = "q1",
            subjectId = SubjectId.MATH,
            promptFa = "کسر مقابل با کدام گزینه برابر (مساوی) است؟",
            mathFormula = "[1/2] = ?",
            options = listOf("[2/6]", "[3/6]", "[1/3]", "[4/6]"),
            correctIndex = 1,
            explanationFa = "با ضرب صورت و مخرج در ۳ کسر مساوی ساخته می‌شود:",
            explanationFormula = "[1/2] = [3/6]"
        ),
        QuizQuestion(
            id = "q6",
            subjectId = SubjectId.MATH,
            promptFa = "محیط مربعی با ضلع ۷ سانتی‌متر کدام است؟",
            mathFormula = "P = 4 × 7 cm = ?",
            options = listOf("14 cm", "21 cm", "28 cm", "49 cm"),
            correctIndex = 2,
            explanationFa = "محیط مربع برابر است با چهار برابر اندازهٔ یک ضلع:",
            explanationFormula = "P = 4 × 7 = 28 cm"
        ),
        QuizQuestion(
            id = "q7",
            subjectId = SubjectId.MATH,
            promptFa = "حاصل جمع کسرهای هم‌مخرج زیر چیست؟",
            mathFormula = "[2/5] + [1/5] = ?",
            options = listOf("[3/10]", "[3/5]", "[2/25]", "[1/5]"),
            correctIndex = 1,
            explanationFa = "در کسرهای هم‌مخرج تنها صورت‌ها جمع می‌شوند و مخرج ثابت می‌ماند:",
            explanationFormula = "[2/5] + [1/5] = [3/5]"
        ),
        QuizQuestion(
            id = "q8",
            subjectId = SubjectId.MATH,
            promptFa = "کدام کسر از عدد ۱ بزرگ‌تر است؟",
            options = listOf("[3/4]", "[5/5]", "[7/6]", "[2/3]"),
            correctIndex = 2,
            explanationFa = "کسری که صورتش بزرگ‌تر از مخرجش باشد، از واحد (۱) بزرگ‌تر است:",
            explanationFormula = "[7/6] > 1"
        ),
        QuizQuestion(
            id = "q9",
            subjectId = SubjectId.MATH,
            promptFa = "ارزش مکانی رقم ۳ در عدد ۱۲٬۳۴۰٬۰۰۰ چیست؟",
            mathFormula = "12,340,000",
            options = listOf("3,000", "30,000", "300,000", "3,000,000"),
            correctIndex = 2,
            explanationFa = "رقم ۳ در صدگان طبقهٔ هزار قرار دارد؛ پس ارزشش ۳۰۰ هزار است."
        ),
        // Science
        QuizQuestion(
            id = "q2",
            subjectId = SubjectId.SCIENCE,
            promptFa = "کدام بخش گیاه آب و املاح معدنی را از خاک جذب می‌کند؟",
            options = listOf("ساقه", "برگ", "ریشه", "گل"),
            correctIndex = 2,
            explanationFa = "ریشه‌ها علاوه بر نگه داشتن گیاه در خاک، آب و مواد معدنی را جذب می‌کنند."
        ),
        QuizQuestion(
            id = "q10",
            subjectId = SubjectId.SCIENCE,
            promptFa = "کدام تغییر از نوع «تغییر شیمیایی» است؟",
            options = listOf("تبخیر آب دریا", "خرد کردن شیشه", "پختن نان در تنور", "حل کردن نمک در آب"),
            correctIndex = 2,
            explanationFa = "در پختن نان مادهٔ جدیدی ساخته می‌شود و تغییر برگشت‌ناپذیر است."
        ),
        QuizQuestion(
            id = "q11",
            subjectId = SubjectId.SCIENCE,
            promptFa = "بیشتر فسیل‌ها در کدام نوع سنگ یافت می‌شوند؟",
            options = listOf("سنگ‌های رسوبی", "سنگ‌های آتشفشانی داغ", "الماس", "آهن خالص"),
            correctIndex = 0,
            explanationFa = "لایه‌های رسوبی به‌تدریج روی بقایای جانداران می‌نشینند و فسیل می‌سازند."
        ),
        QuizQuestion(
            id = "q12",
            subjectId = SubjectId.SCIENCE,
            promptFa = "در کدام وسیله تکیه‌گاه بین محل اثر نیرو و محل بار (جسم) قرار دارد؟",
            options = listOf("قیچی و الاکلنگ", "فندق‌شکن", "فرغون", "سطح شیب‌دار"),
            correctIndex = 0,
            explanationFa = "در قیچی و الاکلنگ تکیه‌گاه درست در وسط قرار می‌گیرد."
        ),
        QuizQuestion(
            id = "q13",
            subjectId = SubjectId.SCIENCE,
            promptFa = "کدام رگ‌ها خون را از قلب به سراسر بدن می‌برند؟",
            options = listOf("سیاهرگ‌ها", "سرخرگ‌ها", "لولهٔ تنفسی", "مفصل‌ها"),
            correctIndex = 1,
            explanationFa = "سرخرگ‌ها خون خارج‌شده از قلب را به اندام‌ها می‌رسانند."
        ),
        // Persian
        QuizQuestion(
            id = "q3",
            subjectId = SubjectId.PERSIAN,
            promptFa = "متضاد واژهٔ «آغاز» کدام گزینه است؟",
            options = listOf("شروع", "پایان", "نزدیک", "روشنایی"),
            correctIndex = 1,
            explanationFa = "آغاز یعنی شروع و متضاد آن پایان است."
        ),
        QuizQuestion(
            id = "q14",
            subjectId = SubjectId.PERSIAN,
            promptFa = "کدام واژه با کلمهٔ «صبر» هم‌خانواده است؟",
            options = listOf("شکیبا", "صبور", "آرامش", "گذشت"),
            correctIndex = 1,
            explanationFa = "سه حرف اصلی «ص، ب، ر» به همان ترتیب در «صبور» وجود دارد."
        ),
        QuizQuestion(
            id = "q15",
            subjectId = SubjectId.PERSIAN,
            promptFa = "در جملهٔ «دانش‌آموزان کوشا کتاب را خواندند»، نهاد کدام است؟",
            options = listOf("خواندند", "کتاب را", "دانش‌آموزان کوشا", "کوشا کتاب"),
            correctIndex = 2,
            explanationFa = "نهاد بخشی از جمله است که دربارهٔ آن خبر می‌دهیم."
        ),
        QuizQuestion(
            id = "q16",
            subjectId = SubjectId.PERSIAN,
            promptFa = "کدام نشانه در پایان جملهٔ پرسشی قرار می‌گیرد؟",
            options = listOf("نقطه (.)", "ویرگول (،)", "علامت سؤال (؟)", "علامت تعجب (!)"),
            correctIndex = 2,
            explanationFa = "در پایان جمله‌هایی که سؤال می‌پرسند از «؟» استفاده می‌کنیم."
        ),
        QuizQuestion(
            id = "q17",
            subjectId = SubjectId.PERSIAN,
            promptFa = "در عبارت «سخن شیرین مانند عسل است» چه آرایه‌ای به کار رفته است؟",
            options = listOf("تشبیه", "ضرب‌المثل", "تکرار", "املا"),
            correctIndex = 0,
            explanationFa = "به کمک واژهٔ «مانند»، سخن شیرین به عسل تشبیه شده است."
        ),
        // Social Studies
        QuizQuestion(
            id = "q4",
            subjectId = SubjectId.SOCIAL,
            promptFa = "دریای خزر در کدام جهت کشور ایران قرار دارد؟",
            options = listOf("جنوب", "شمال", "غرب", "شرق"),
            correctIndex = 1,
            explanationFa = "دریای خزر در شمال ایران قرار گرفته است."
        ),
        QuizQuestion(
            id = "q18",
            subjectId = SubjectId.SOCIAL,
            promptFa = "بلندترین قلهٔ ایران در کدام رشته‌کوه قرار دارد؟",
            options = listOf("زاگرس", "البرز", "تفتان", "کوه خواجه"),
            correctIndex = 1,
            explanationFa = "قلهٔ دماوند در رشته‌کوه البرز در شمال کشور واقع شده است."
        ),
        QuizQuestion(
            id = "q19",
            subjectId = SubjectId.SOCIAL,
            promptFa = "کدام مورد جزء منابع طبیعی «تجدیدپذیر» است؟",
            options = listOf("نفت خام", "گاز طبیعی", "زغال‌سنگ", "انرژی خورشید"),
            correctIndex = 3,
            explanationFa = "نور خورشید و باد منابع تمام‌نشدنی و تجدیدپذیر هستند."
        ),
        QuizQuestion(
            id = "q20",
            subjectId = SubjectId.SOCIAL,
            promptFa = "میدان تاریخی «نقش جهان» در کدام شهر ایران قرار دارد؟",
            options = listOf("شیراز", "اصفهان", "تبریز", "یزد"),
            correctIndex = 1,
            explanationFa = "میدان نقش جهان یکی از زیباترین میراث‌های تاریخی اصفهان است."
        ),
        // Art
        QuizQuestion(
            id = "q5",
            subjectId = SubjectId.ART,
            promptFa = "کدام گزینه جزء رنگ‌های اصلی به شمار می‌رود؟",
            options = listOf("سبز", "نارنجی", "زرد", "بنفش"),
            correctIndex = 2,
            explanationFa = "سه رنگ اصلی عبارت‌اند از: قرمز، آبی و زرد."
        ),
        QuizQuestion(
            id = "q21",
            subjectId = SubjectId.ART,
            promptFa = "کدام دسته شامل «رنگ‌های گرم» است؟",
            options = listOf("آبی، سبز، بنفش", "قرمز، نارنجی، زرد", "خاکستری، آبی، سبز", "سرمه‌ای، فیروزه‌ای، سفید"),
            correctIndex = 1,
            explanationFa = "رنگ‌های گرم یادآور خورشید و آتش هستند و انرژی می‌بخشند."
        ),
        QuizQuestion(
            id = "q22",
            subjectId = SubjectId.ART,
            promptFa = "شهر لالجین در استان همدان به کدام هنر دستی شهرت دارد؟",
            options = listOf("سفالگری", "قالی‌بافی", "خاتم‌کاری", "میناکاری"),
            correctIndex = 0,
            explanationFa = "لالجین پایتخت سفال و سرامیک ایران شناخته می‌شود."
        )
    )

    val trueFalseQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "tf1",
            subjectId = SubjectId.SCIENCE,
            promptFa = "ذوب شدن بستنی یک تغییر فیزیکی است.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "آفرین! در ذوب شدن فقط حالت ماده عوض می‌شود و مادهٔ جدیدی ساخته نمی‌شود.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf2",
            subjectId = SubjectId.MATH,
            promptFa = "مساحت مثلث از فرمول روبه‌رو به دست می‌آید:",
            mathFormula = "A = b × h",
            options = listOf("درست", "نادرست"),
            correctIndex = 1,
            explanationFa = "این فرمول مساحت متوازی‌الاضلاع است! برای مثلث باید بر ۲ تقسیم کنیم:",
            explanationFormula = "A = (b × h) ÷ 2",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf3",
            subjectId = SubjectId.SOCIAL,
            promptFa = "خورشید هر روز از جهت شرق طلوع می‌کند.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "درست است! شرق جهت طلوع و غرب جهت غروب خورشید است.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf4",
            subjectId = SubjectId.PERSIAN,
            promptFa = "دو واژهٔ «شجاع» و «ترسو» هم‌معنی هستند.",
            options = listOf("درست", "نادرست"),
            correctIndex = 1,
            explanationFa = "این دو واژه متضاد یکدیگرند نه هم‌معنی.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf5",
            subjectId = SubjectId.ART,
            promptFa = "ترکیب رنگ زرد و آبی رنگ سبز می‌سازد.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "بله! سبز یکی از رنگ‌های فرعی است.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf6",
            subjectId = SubjectId.MATH,
            promptFa = "آیا تساوی کسری زیر صحیح است؟",
            mathFormula = "[1/2] + [1/3] = [2/5]",
            options = listOf("درست", "نادرست"),
            correctIndex = 1,
            explanationFa = "هرگز مخرج‌ها را جمع نمی‌زنیم! با مخرج مشترک ۶ پاسخ درست می‌شود:",
            explanationFormula = "[3/6] + [2/6] = [5/6]",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf7",
            subjectId = SubjectId.MATH,
            promptFa = "آیا عدد اعشاری ۴.۵ با ۴.۵۰ برابر است؟",
            mathFormula = "4.5 = 4.50",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "بله! افزودن صفر در انتهای بخش اعشاری مقدار عدد را تغییر نمی‌دهد.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf8",
            subjectId = SubjectId.MATH,
            promptFa = "مجموع زاویه‌های داخلی یک چهارضلعی برابر با ۱۸۰ درجه است.",
            options = listOf("درست", "نادرست"),
            correctIndex = 1,
            explanationFa = "مجموع زاویه‌های مثلث ۱۸۰° است، ولی چهارضلعی ۳۶۰° است!",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf9",
            subjectId = SubjectId.SCIENCE,
            promptFa = "اجسام کدر اجازه می‌دهند نور به‌طور کامل از آن‌ها عبور کند.",
            options = listOf("درست", "نادرست"),
            correctIndex = 1,
            explanationFa = "اجسام کدر جلوی نور را می‌گیرند و سایه می‌سازند؛ اجسام شفاف نور را عبور می‌دهند.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf10",
            subjectId = SubjectId.SCIENCE,
            promptFa = "نفوذ آب در خاک ماسه‌ای سریع‌تر از خاک رسی انجام می‌شود.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "درست است! ذرات خاک ماسه‌ای درشت‌ترند و فاصلهٔ بیشتری بین آن‌ها است.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf11",
            subjectId = SubjectId.PERSIAN,
            promptFa = "در جملهٔ «باران خواهد بارید» زمان فعل آینده است.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "بله! وجود «خواهد» نشانهٔ فعل آینده است.",
            isTrueFalse = true
        ),
        QuizQuestion(
            id = "tf12",
            subjectId = SubjectId.ART,
            promptFa = "یک شکل مربع دقیقاً ۴ خط تقارن دارد.",
            options = listOf("درست", "نادرست"),
            correctIndex = 0,
            explanationFa = "درست است: ۲ خط تقارن از وسط اضلاع و ۲ خط تقارن روی قطرها.",
            isTrueFalse = true
        )
    )

    val memoryDecks: Map<String, List<Pair<String, String>>> = mapOf(
        "ریاضی و کسرها" to listOf(
            "۲۵٪" to "یک‌چهارم",
            "۵۰٪" to "نصف",
            "۶ × ۴" to "۲۴",
            "مربع" to "۴ خط تقارن"
        ),
        "علوم و طبیعت" to listOf(
            "ریشه" to "جذب آب",
            "منشور" to "تجزیه نور",
            "فسیل" to "سنگ رسوبی",
            "قیچی" to "اهرم"
        ),
        "فارسی و هنر" to listOf(
            "آبی + زرد" to "سبز",
            "قرمز + زرد" to "نارنجی",
            "آغاز" to "شروع",
            "لالجین" to "سفالگری"
        )
    )

    val memoryPairs: List<Pair<String, String>> = memoryDecks.values.first()

    val wordPuzzles: List<WordPuzzleModel> = listOf(
        WordPuzzleModel(
            id = "wp1",
            subjectId = SubjectId.SCIENCE,
            clueFa = "آثار و بقایای جانداران گذشته در سنگ‌های رسوبی",
            answerFa = "فسیل",
            letters = listOf("ف", "س", "ی", "ل", "م", "ر"),
            explanationFa = "فسیل‌ها مانند برگ‌هایی از کتاب تاریخ زمین هستند!"
        ),
        WordPuzzleModel(
            id = "wp2",
            subjectId = SubjectId.MATH,
            clueFa = "شکل هندسی که ۴ ضلع مساوی و ۴ زاویهٔ راست دارد",
            answerFa = "مربع",
            letters = listOf("م", "ر", "ب", "ع", "س", "د"),
            explanationFa = "مربع ۴ خط تقارن دارد و محیط آن ۴ برابر یک ضلع است."
        ),
        WordPuzzleModel(
            id = "wp3",
            subjectId = SubjectId.SCIENCE,
            clueFa = "وسیلهٔ شیشه‌ای مثلثی که نور سفید را تجزیه می‌کند",
            answerFa = "منشور",
            letters = listOf("م", "ن", "ش", "و", "ر", "ل"),
            explanationFa = "منشور نور سفید را به هفت رنگ رنگین‌کمان تجزیه می‌کند."
        ),
        WordPuzzleModel(
            id = "wp4",
            subjectId = SubjectId.SOCIAL,
            clueFa = "رشته‌کوه بلند شمال ایران که قلهٔ دماوند در آن است",
            answerFa = "البرز",
            letters = listOf("ا", "ل", "ب", "ر", "ز", "ک"),
            explanationFa = "البرز در جنوب دریای خزر قرار دارد."
        ),
        WordPuzzleModel(
            id = "wp5",
            subjectId = SubjectId.PERSIAN,
            clueFa = "بخشی از جمله که دربارهٔ آن خبر می‌دهیم",
            answerFa = "نهاد",
            letters = listOf("ن", "ه", "ا", "د", "ب", "ت"),
            explanationFa = "هر جملهٔ ساده از دو بخش نهاد و گزاره تشکیل می‌شود."
        ),
        WordPuzzleModel(
            id = "wp6",
            subjectId = SubjectId.ART,
            clueFa = "رنگی که از ترکیب آبی و زرد ساخته می‌شود",
            answerFa = "سبز",
            letters = listOf("س", "ب", "ز", "ق", "م", "ر"),
            explanationFa = "سبز یک رنگ فرعی و سرد است."
        )
    )
}
