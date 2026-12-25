package com.example.data.seed

import com.example.R
import com.example.domain.model.ChapterModel
import com.example.domain.model.LessonModel
import com.example.domain.model.SubjectId

/**
 * Official Iranian 5th-grade Math Textbook (کد ۵۰۵، چاپ ۱۴۰۵) — Chapters 1 to 4.
 */
object SeedMathChapters1to4 {

    val chapters: List<ChapterModel> = listOf(
        // ═══════════════════════════════════════════════════════════════
        // فصل ۱: عددنویسی و الگوها (صفحات ۱۲ تا ۳۹)
        // ═══════════════════════════════════════════════════════════════
        ChapterModel(
            id = "math_ch1",
            subjectId = SubjectId.MATH,
            titleFa = "فصل ۱: عددنویسی و الگوها",
            lessons = listOf(
                LessonModel(
                    id = "math_ch1_l1",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۱: عددنویسی و الگوها",
                    titleFa = "یادآوری عددنویسی و محاسبات عددی",
                    summaryFa = "خواندن عددهای بزرگ در جدول ارزش مکانی، ضرب و تقسیم ذهنی و ضرب در ۱۰، ۱۰۰ و ۱۰۰۰.",
                    explanationParagraphs = listOf(
                        "برای خواندن عددهای بزرگ، رقم‌ها را از سمت راست در دسته‌های سه‌رقمی (طبقهٔ یکی‌ها، هزارها و میلیون‌ها) جدا می‌کنیم.",
                        "در ضرب هر عدد طبیعی در ۱۰، ۱۰۰ یا ۱۰۰۰، به ترتیب یک، دو یا سه صفر در سمت راست آن قرار می‌دهیم.",
                        "با شکستن عددها و روش محاسبهٔ ذهنی می‌توانیم ضرب و تقسیم را خیلی سریع‌تر انجام دهیم (مثلاً ۴ × ۲۵ = ۱۰۰)."
                    ),
                    keyPointFa = "در هر طبقه دقیقاً ۳ مرتبه داریم: یکان، دهگان و صدگان.",
                    mathFormula = "4,520,100 = 4,000,000 + 500,000 + 20,000 + 100",
                    mathFormulaCaptionFa = "بسط عددی بر پایهٔ جدول ارزش مکانی",
                    videoTitleFa = "مرور عددنویسی و محاسبهٔ سریع با یوزی",
                    videoDurationFa = "۰۵:۱۰ دقیقه",
                    estimatedMinutes = 8,
                    xpReward = 35,
                    starReward = 12,
                    exercisePromptFa = "حاصل ضرب ذهنی زیر کدام است؟",
                    exerciseFormula = "25 × 16 = ?",
                    exerciseOptions = listOf("300", "350", "400", "450"),
                    correctOptionIndex = 2,
                    exerciseHintFa = "عدد ۱۶ را به شکل ۴ × ۴ بنویس؛ اول ۲۵ × ۴ = ۱۰۰ و سپس ۱۰۰ × ۴."
                ),
                LessonModel(
                    id = "math_ch1_l2",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۱: عددنویسی و الگوها",
                    titleFa = "معرفی میلیارد",
                    summaryFa = "آشنایی با طبقهٔ میلیارد، محور عددهای بزرگ، مقایسه و تقریب زدن.",
                    explanationParagraphs = listOf(
                        "ده‌تا ۱۰۰ میلیون برابر با یک میلیارد (۱٬۰۰۰٬۰۰۰٬۰۰۰) است که یک عدد ۱۰ رقمی با ۹ صفر می‌باشد.",
                        "در طبقهٔ میلیارد هم سه مرتبه وجود دارد: یکان میلیارد، دهگان میلیارد و صدگان میلیارد.",
                        "برای تقریب زدن عدد به میلیارد، به رقم صدگان میلیون نگاه می‌کنیم: اگر ۵ یا بیشتر بود یک واحد به میلیارد اضافه می‌کنیم."
                    ),
                    keyPointFa = "هرگاه در یک مرتبه رقمی نباشد، برای حفظ جایگاه بقیهٔ رقم‌ها صفر (۰) می‌نویسیم.",
                    mathFormula = "10 × 100,000,000 = 1,000,000,000",
                    mathFormulaCaptionFa = "یک میلیارد = ۱ با ۹ صفر",
                    videoTitleFa = "سفر به برج میلیاردها در ریاضی‌کده",
                    videoDurationFa = "۰۵:۲۵ دقیقه",
                    estimatedMinutes = 9,
                    xpReward = 35,
                    starReward = 12,
                    exercisePromptFa = "عدد ۳٬۷۸۰٬۰۰۰٬۰۰۰ با تقریب تا یک میلیارد کدام است؟",
                    exerciseFormula = "3,780,000,000 ≈ ?",
                    exerciseOptions = listOf("3,000,000,000", "3,500,000,000", "4,000,000,000", "3,700,000,000"),
                    correctOptionIndex = 2,
                    exerciseHintFa = "رقم صدگان میلیون ۷ است (بیشتر از ۵)، پس عدد به ۴ میلیارد نزدیک‌تر است."
                ),
                LessonModel(
                    id = "math_ch1_l3",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۱: عددنویسی و الگوها",
                    titleFa = "جمع و تفریق عددهای مرکّب",
                    summaryFa = "جمع و تفریق ساعت، دقیقه و ثانیه (پایه ۶۰)، جرم (کیلوگرم/گرم)، طول و تاریخ.",
                    explanationParagraphs = listOf(
                        "در عددهای مرکّب زمانی، هر ۱ ساعت = ۶۰ دقیقه و هر ۱ دقیقه = ۶۰ ثانیه است.",
                        "هنگام جمع، اگر دقیقه‌ها یا ثانیه‌ها به ۶۰ یا بیشتر رسیدند، ۶۰ تا از آن‌ها را برمی‌داریم و ۱ واحد به مرتبهٔ بالاتر اضافه می‌کنیم.",
                        "در تفریق، اگر دقیقهٔ بالایی کمتر بود، ۱ ساعت از مرتبهٔ ساعت قرض می‌گیریم و ۶۰ دقیقه به دقیقه‌ها اضافه می‌کنیم."
                    ),
                    keyPointFa = "در جرم هر ۱ کیلوگرم = ۱۰۰۰ گرم و در زمان هر ۱ ساعت = ۶۰ دقیقه است.",
                    mathFormula = "2h 45m + 1h 35m = 3h 80m = 4h 20m",
                    mathFormulaCaptionFa = "تبدیل ۶۰ دقیقه به ۱ ساعت هنگام جمع",
                    videoTitleFa = "ساعت جادویی و عددهای مرکّب",
                    videoDurationFa = "۰۵:۴۰ دقیقه",
                    estimatedMinutes = 10,
                    xpReward = 40,
                    starReward = 14,
                    exercisePromptFa = "اگر فیلمی ۱ ساعت و ۴۰ دقیقه طول بکشد و از ۴ ساعت و ۱۵ دقیقه کم کنیم، چقدر باقی می‌ماند؟",
                    exerciseFormula = "4h 15m − 1h 40m = ?",
                    exerciseOptions = listOf("2h 25m", "2h 35m", "3h 25m", "3h 35m"),
                    correctOptionIndex = 1,
                    exerciseHintFa = "۴ ساعت و ۱۵ دقیقه را به ۳ ساعت و ۷۵ دقیقه تبدیل کن، سپس تفریق بزن."
                ),
                LessonModel(
                    id = "math_ch1_l4",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۱: عددنویسی و الگوها",
                    titleFa = "الگوها (عددی، هندسی، مثلثی و مربعی)",
                    summaryFa = "کشف رابطه در الگوهای چوب‌کبریتی، محیطی، عددهای مثلثی و عددهای مربعی.",
                    explanationParagraphs = listOf(
                        "عددهای مثلثی با جمع عددهای طبیعی متوالی ساخته می‌شوند: ۱، ۳، ۶، ۱۰، ۱۵، ...",
                        "عددهای مربعی از ضرب هر عدد در خودش به دست می‌آیند: ۱×۱=۱، ۲×۲=۴، ۳×۳=۹، ۴×۴=۱۶، ...",
                        "برای پیدا کردن شکل‌های بزرگ‌تر در هر الگو، بهتر است جدول شمارهٔ شکل و مقدار آن را بکشیم و قاعده را پیدا کنیم."
                    ),
                    keyPointFa = "جملهٔ nاُم الگوی عددهای مربعی برابر است با n × n.",
                    mathFormula = "1, 4, 9, 16, 25, ... | 1, 3, 6, 10, 15, ...",
                    mathFormulaCaptionFa = "ردیف بالا: عددهای مربعی | ردیف پایین: عددهای مثلثی",
                    videoTitleFa = "راز الگوها و چوب‌کبریت‌ها با یوزی",
                    videoDurationFa = "۰۴:۵۰ دقیقه",
                    estimatedMinutes = 9,
                    xpReward = 40,
                    starReward = 14,
                    exercisePromptFa = "ششمین عدد در الگوی عددهای مربعی (۱، ۴، ۹، ۱۶، ...) کدام است؟",
                    exerciseFormula = "6 × 6 = ?",
                    exerciseOptions = listOf("25", "30", "36", "42"),
                    correctOptionIndex = 2,
                    exerciseHintFa = "عدد ۶ را در خودش ضرب کن."
                )
            )
        ),

        // ═══════════════════════════════════════════════════════════════
        // فصل ۲: کسر (صفحات ۴۰ تا ۷۷) — همراه با تصاویر برش‌خورده از کتاب
        // ═══════════════════════════════════════════════════════════════
        ChapterModel(
            id = "math_ch2",
            subjectId = SubjectId.MATH,
            titleFa = "فصل ۲: کسر",
            lessons = listOf(
                LessonModel(
                    id = "math_ch2_l1",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۲: کسر",
                    titleFa = "کسرهای بزرگ‌تر از واحد",
                    summaryFa = "تبدیل کسر بزرگ‌تر از واحد به عدد مخلوط و برعکس، نمایش روی محور و مقایسه.",
                    explanationParagraphs = listOf(
                        "کسری که صورتش بزرگ‌تر از مخرجش باشد، از واحد (۱) بزرگ‌تر است و می‌توان آن را به صورت عدد مخلوط نوشت.",
                        "برای تبدیل کسر به عدد مخلوط، صورت را بر مخرج تقسیم می‌کنیم: خارج‌قسمت = عدد صحیح، باقی‌مانده = صورت کسر و مخرج ثابت می‌ماند.",
                        "برای تبدیل عدد مخلوط به کسر، عدد صحیح را در مخرج ضرب و با صورت جمع می‌کنیم."
                    ),
                    keyPointFa = "در تبدیل کسر و عدد مخلوط، مخرج کسر هرگز عوض نمی‌شود!",
                    mathFormula = "[5 2/3] = [(5×3+2)/3] = [17/3] | [9/4] = [2 1/4]",
                    mathFormulaCaptionFa = "تبدیل عدد مخلوط به کسر بزرگ‌تر از واحد و برعکس",
                    videoTitleFa = "داستان عددهای مخلوط روی محور اعداد",
                    videoDurationFa = "۰۵:۱۵ دقیقه",
                    estimatedMinutes = 9,
                    xpReward = 40,
                    starReward = 14,
                    exercisePromptFa = "کسر بزرگ‌تر از واحد مقابل برابر با کدام عدد مخلوط است؟",
                    exerciseFormula = "[11/4] = ?",
                    exerciseOptions = listOf("[2 1/4]", "[2 3/4]", "[3 1/4]", "[1 3/4]"),
                    correctOptionIndex = 1,
                    exerciseHintFa = "۱۱ تقسیم بر ۴ برابر است با ۲ و باقی‌ماندهٔ ۳."
                ),
                LessonModel(
                    id = "math_ch2_l2",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۲: کسر",
                    titleFa = "جمع و تفریق عددهای مخلوط (تصاویر کتاب)",
                    summaryFa = "هم‌مخرج کردن با شکل، جمع و تفریق عددهای مخلوط و روش قرض گرفتن همراه با تصاویر برش‌خورده از کتاب درسی.",
                    explanationParagraphs = listOf(
                        "برای جمع یا تفریق کسرهای ناهم‌مخرج، ابتدا با رسم شکل یا ضرب صورت و مخرج، کوچک‌ترین مخرج مشترک را پیدا می‌کنیم.",
                        "در جمع و تفریق عددهای مخلوط دو روش داریم: یا عددهای صحیح و کسرها را جداگانه حساب می‌کنیم، یا هر دو را به کسر بزرگ‌تر از واحد تبدیل می‌کنیم.",
                        "اگر در تفریق، صورت کسر اول از صورت کسر دوم کوچک‌تر باشد، ۱ واحد از عدد صحیح قرض می‌گیریم و به کسر اضافه می‌کنیم (یا هر دو را به کسر تبدیل می‌کنیم)."
                    ),
                    keyPointFa = "در جمع و تفریق کسرها هرگز مخرج‌ها را با هم جمع یا تفریق نکن!",
                    formulaImageRes = R.drawable.img_frac_p46_behnam,
                    formulaImageCaptionFa = "برش از کتاب درسی (صفحه ۴۶): هم‌مخرج کردن کسرها با رسم شکل",
                    extraImages = listOf(
                        R.drawable.img_frac_p46_saeed_eq to "صفحه ۴۶: تبدیل حاصل جمع بزرگ‌تر از واحد به عدد مخلوط",
                        R.drawable.img_frac_p47_razieh to "صفحه ۴۷: روش دوم و سوم جمع دو عدد مخلوط",
                        R.drawable.img_frac_p48_tank to "صفحه ۴۸: تفریق عدد صحیح از عدد مخلوط با شکل",
                        R.drawable.img_frac_p49_ex1 to "صفحه ۴۹: مثال ۱ — جمع عدد مخلوط با عدد صحیح",
                        R.drawable.img_frac_p49_ex2 to "صفحه ۴۹: مثال ۲ — تفریق عدد صحیح از عدد مخلوط",
                        R.drawable.img_frac_p49_ex3 to "صفحه ۴۹: مثال ۳ — تفریق دو عدد مخلوط هم‌مخرج",
                        R.drawable.img_frac_p49_ex4 to "صفحه ۴۹: مثال ۴ — جمع دو عدد مخلوط ناهم‌مخرج",
                        R.drawable.img_frac_p50_borrow to "صفحه ۵۰: تفریق با مشکل کم آوردن کسر (نیاز به قرض گرفتن)",
                        R.drawable.img_frac_p50_majid to "صفحه ۵۰: حل تفریق با تبدیل عددهای مخلوط به کسر",
                        R.drawable.img_frac_p51_kar to "صفحه ۵۱: تمرین کار در کلاس — جمع و تفریق عددهای مخلوط",
                        R.drawable.img_frac_p52_tamrin6 to "صفحه ۵۲ (تمرین ۶): سه روش حل — کدام یک نادرست است؟ (وسطی!)"
                    ),
                    videoTitleFa = "آموزش تصویری جمع و تفریق کسرها با تصاویر کتاب",
                    videoDurationFa = "۰۶:۴۵ دقیقه",
                    estimatedMinutes = 12,
                    xpReward = 50,
                    starReward = 18,
                    exercisePromptFa = "حاصل تفریق نشان‌داده‌شده در تصویر کتاب (صفحه ۵۱) کدام است؟",
                    exerciseImageRes = R.drawable.img_frac_q_5_1_2_minus_1_1_3,
                    exerciseOptions = listOf("[4 1/6]", "[4 1/3]", "[3 5/6]", "[4 5/6]"),
                    correctOptionIndex = 0,
                    exerciseHintFa = "عددهای صحیح: ۵ − ۱ = ۴؛ کسرها با مخرج ۶: [3/6] − [2/6] = [1/6]."
                ),
                LessonModel(
                    id = "math_ch2_l3",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۲: کسر",
                    titleFa = "ضرب کسرها",
                    summaryFa = "ضرب عدد صحیح در کسر، کسر در عدد صحیح، ضرب دو کسر و ویژگی جابه‌جایی.",
                    explanationParagraphs = listOf(
                        "برای ضرب دو کسر، صورت را در صورت و مخرج را در مخرج ضرب می‌کنیم (نیازی به مخرج مشترک نیست).",
                        "در ضرب عدد صحیح در کسر، فقط عدد صحیح را در صورت ضرب می‌کنیم و مخرج را ثابت نگه می‌داریم.",
                        "ضرب کسرها خاصیت جابه‌جایی دارد؛ یعنی جای دو کسر را عوض کنیم پاسخ تغییر نمی‌کند."
                    ),
                    keyPointFa = "قبل از ضرب کردن، اگر صورت و مخرج عامل مشترک دارند آن‌ها را ساده کن.",
                    mathFormula = "[2/3] × [3/5] = [6/15] = [2/5]",
                    mathFormulaCaptionFa = "ضرب صورت در صورت و مخرج در مخرج با ساده‌سازی",
                    videoTitleFa = "باغچهٔ مستطیلی و ضرب کسرها",
                    videoDurationFa = "۰۵:۲۰ دقیقه",
                    estimatedMinutes = 10,
                    xpReward = 45,
                    starReward = 16,
                    exercisePromptFa = "حاصل ضرب زیر در ساده‌ترین شکل کدام است؟",
                    exerciseFormula = "[4/5] × [1/2] = ?",
                    exerciseOptions = listOf("[2/5]", "[4/7]", "[5/10]", "[3/5]"),
                    correctOptionIndex = 0,
                    exerciseHintFa = "صورت ۴ و مخرج ۲ را می‌توانی بر ۲ ساده کنی."
                ),
                LessonModel(
                    id = "math_ch2_l4",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۲: کسر",
                    titleFa = "تقسیم کسرها",
                    summaryFa = "تبدیل تقسیم دو عدد صحیح به کسر، تقسیم کسر بر عدد صحیح و تقسیم عدد بر کسر واحد.",
                    explanationParagraphs = listOf(
                        "حاصل تقسیم دو عدد طبیعی مانند ۳ ÷ ۴ را می‌توانیم به صورت کسر سه‌چهارم بنویسیم.",
                        "برای تقسیم یک کسر بر عدد صحیح، مخرج کسر را در آن عدد صحیح ضرب می‌کنیم (یا کسر را در معکوس آن ضرب می‌کنیم).",
                        "برای تقسیم عدد صحیح بر یک کسر واحد (مثل ۱/۳)، می‌پرسیم چند تا یک‌سوم در آن عدد وجود دارد."
                    ),
                    keyPointFa = "تقسیم کردن بر یک عدد یعنی ضرب کردن در معکوس آن عدد!",
                    mathFormula = "[2/3] ÷ 4 = [2/3] × [1/4] = [2/12] = [1/6] | 3 ÷ [1/2] = 6",
                    mathFormulaCaptionFa = "تقسیم کسر بر عدد صحیح و تقسیم عدد بر کسر واحد",
                    videoTitleFa = "تقسیم کیک و شیرینی به کمک کسرها",
                    videoDurationFa = "۰۵:۳۰ دقیقه",
                    estimatedMinutes = 10,
                    xpReward = 45,
                    starReward = 16,
                    exercisePromptFa = "حاصل تقسیم کسر زیر بر عدد ۳ چیست؟",
                    exerciseFormula = "[3/5] ÷ 3 = ?",
                    exerciseOptions = listOf("[9/5]", "[1/5]", "[3/8]", "[1/15]"),
                    correctOptionIndex = 1,
                    exerciseHintFa = "اگر سه‌پنجم را بین ۳ نفر به‌طور مساوی تقسیم کنیم، به هر نفر چند پنجم می‌رسد؟"
                ),
                LessonModel(
                    id = "math_ch2_l5",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۲: کسر",
                    titleFa = "ضرب عددهای مخلوط",
                    summaryFa = "ضرب به کمک مساحت مستطیل، تبدیل عدد مخلوط به کسر و ساده‌سازی متقاطع.",
                    explanationParagraphs = listOf(
                        "برای ضرب دو عدد مخلوط، ابتدا هر دو را به کسر بزرگ‌تر از واحد تبدیل می‌کنیم.",
                        "پس از تبدیل به کسر، در صورت امکان صورت و مخرج را به‌طور متقاطع ساده می‌کنیم و سپس ضرب را انجام می‌دهیم.",
                        "پاسخ نهایی را در صورت بزرگ‌تر بودن صورت از مخرج، دوباره به عدد مخلوط تبدیل می‌کنیم."
                    ),
                    keyPointFa = "هرگز قسمت صحیح را در صحیح و کسر را در کسر ضرب نکن! اول به کسر تبدیل کن.",
                    mathFormula = "[2 1/2] × [1 1/3] = [5/2] × [4/3] = [20/6] = [3 1/3]",
                    mathFormulaCaptionFa = "روش مطمئن تبدیل عدد مخلوط به کسر و سپس ضرب",
                    extraImages = listOf(
                        R.drawable.img_frac_p74_pair to "صفحه ۷۴ (مرور فصل): زوج جمع و تفریق کسرهای هم‌مرتبط"
                    ),
                    videoTitleFa = "ترفند ساده‌سازی متقاطع در ضرب عددهای مخلوط",
                    videoDurationFa = "۰۵:۱۰ دقیقه",
                    estimatedMinutes = 10,
                    xpReward = 45,
                    starReward = 16,
                    exercisePromptFa = "حاصل ضرب دو عدد مخلوط زیر برابر با چند است؟",
                    exerciseFormula = "[1 1/2] × [2 2/3] = ?",
                    exerciseOptions = listOf("2", "3", "4", "6"),
                    correctOptionIndex = 2,
                    exerciseHintFa = "به کسر تبدیل کن: [3/2] × [8/3]؛ حالا ۳ با ۳ و ۸ با ۲ ساده می‌شوند."
                )
            )
        ),

        // ═══════════════════════════════════════════════════════════════
        // فصل ۳: نسبت، تناسب و درصد (صفحات ۷۸ تا ۱۰۳)
        // ═══════════════════════════════════════════════════════════════
        ChapterModel(
            id = "math_ch3",
            subjectId = SubjectId.MATH,
            titleFa = "فصل ۳: نسبت، تناسب و درصد",
            lessons = listOf(
                LessonModel(
                    id = "math_ch3_l1",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۳: نسبت، تناسب و درصد",
                    titleFa = "نسبت و نرخ واحد",
                    summaryFa = "مقایسهٔ دو مقدار از طریق کسر و آشنایی با سرعت و قیمت هر واحد.",
                    explanationParagraphs = listOf(
                        "نسبت، مقایسهٔ دو عدد یا دو مقدار از طریق تقسیم است و به شکل کسر نوشته می‌شود.",
                        "در نوشتن نسبت ترتیب بسیار مهم است: نسبت «پسران به دختران» با نسبت «دختران به پسران» برعکس یکدیگر است.",
                        "سرعت نیز یک نسبت معروف است: مسافت طی‌شده تقسیم بر زمان حرکت."
                    ),
                    keyPointFa = "در نسبتِ «الف به ب»، الف در صورت و ب در مخرج کسر نوشته می‌شود.",
                    mathFormula = "Speed = 180 km ÷ 3 h = 60 km/h",
                    mathFormulaCaptionFa = "سرعت = مسافت تقسیم بر زمان",
                    videoTitleFa = "مسابقهٔ سرعت در دهکده پنجمستان",
                    videoDurationFa = "۰۴:۵۵ دقیقه",
                    estimatedMinutes = 8,
                    xpReward = 40,
                    starReward = 14,
                    exercisePromptFa = "در کلاسی ۱۲ پسر و ۱۸ دختر هستند. ساده‌ترین شکل نسبت پسران به دختران کدام است؟",
                    exerciseFormula = "[12/18] = ?",
                    exerciseOptions = listOf("[3/2]", "[2/3]", "[1/2]", "[3/4]"),
                    correctOptionIndex = 1,
                    exerciseHintFa = "صورت و مخرج را بر ۶ (بزرگ‌ترین شمارندهٔ مشترک) تقسیم کن."
                ),
                LessonModel(
                    id = "math_ch3_l2",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۳: نسبت، تناسب و درصد",
                    titleFa = "نسبت‌های مساوی",
                    summaryFa = "ساختن نسبت‌های مساوی با ضرب یا تقسیم و ساده‌سازی نسبت‌ها.",
                    explanationParagraphs = listOf(
                        "اگر صورت و مخرج یک نسبت را در یک عدد طبیعی مشترک (مخالف صفر) ضرب یا تقسیم کنیم، نسبت مساوی به دست می‌آید.",
                        "دو نسبت مساوی مقدار یکسانی را نشان می‌دهند؛ مثلاً نسبت ۲ به ۳ با نسبت ۶ به ۹ برابر است.",
                        "با ساده کردن دو نسبت تا کوچک‌ترین شکل، می‌توانیم به‌آسانی مساوی بودن آن‌ها را بررسی کنیم."
                    ),
                    keyPointFa = "در ساختن نسبت مساوی فقط از ضرب و تقسیم استفاده می‌کنیم، نه جمع و تفریق!",
                    mathFormula = "[2/5] = [6/15] | [12/16] = [3/4]",
                    mathFormulaCaptionFa = "ضرب یا تقسیم هم‌زمان صورت و مخرج",
                    videoTitleFa = "دستور پخت کیک با نسبت‌های مساوی",
                    videoDurationFa = "۰۴:۴۵ دقیقه",
                    estimatedMinutes = 8,
                    xpReward = 40,
                    starReward = 14,
                    exercisePromptFa = "عدد مناسب به جای علامت سؤال در نسبت مساوی زیر کدام است؟",
                    exerciseFormula = "[3/4] = [?/20]",
                    exerciseOptions = listOf("12", "15", "16", "18"),
                    correctOptionIndex = 1,
                    exerciseHintFa = "مخرج ۴ در ۵ ضرب شده تا ۲۰ شود؛ پس صورت ۳ را هم در ۵ ضرب کن."
                ),
                LessonModel(
                    id = "math_ch3_l3",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۳: نسبت، تناسب و درصد",
                    titleFa = "تناسب و جدول تناسب",
                    summaryFa = "حل مسائل خرید، نقشه و تقسیم به نسبت مساوی با استفاده از جدول تناسب.",
                    explanationParagraphs = listOf(
                        "وقتی دو نسبت با هم مساوی باشند، یک «تناسب» تشکیل می‌دهند.",
                        "در جدول تناسب، اگر یک مقدار ۲ یا ۳ برابر شود، مقدار متناظر آن نیز دقیقاً ۲ یا ۳ برابر می‌شود.",
                        "توجه کن: محیط مربع با ضلع آن تناسب دارد (×۴)، اما مساحت مربع با ضلع آن تناسب ندارد!"
                    ),
                    keyPointFa = "برای حل سریع تناسب، ابتدا مقدار مربوط به ۱ واحد (یا نسبت ساده) را پیدا کن.",
                    mathFormula = "[3/45,000] = [5/?] → 5 × 15,000 = 75,000",
                    mathFormulaCaptionFa = "پیدا کردن قیمت ۱ دفتر و ضرب در ۵",
                    videoTitleFa = "جدول تناسب در بازارچهٔ پنجمستان",
                    videoDurationFa = "۰۵:۲۰ دقیقه",
                    estimatedMinutes = 9,
                    xpReward = 40,
                    starReward = 15,
                    exercisePromptFa = "اگر قیمت ۴ خودکار ۲۴٬۰۰۰ تومان باشد، قیمت ۷ خودکار چند تومان است؟",
                    exerciseFormula = "[4/24,000] = [7/?]",
                    exerciseOptions = listOf("36,000", "40,000", "42,000", "48,000"),
                    correctOptionIndex = 2,
                    exerciseHintFa = "اول قیمت ۱ خودکار را حساب کن: ۲۴٬۰۰۰ ÷ ۴ = ۶٬۰۰۰ تومان."
                ),
                LessonModel(
                    id = "math_ch3_l4",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۳: نسبت، تناسب و درصد",
                    titleFa = "درصد",
                    summaryFa = "درصد به‌عنوان نسبتی با مخرج ۱۰۰، تخفیف‌ها و نمودار دایره‌ای درصدی.",
                    explanationParagraphs = listOf(
                        "درصد (٪) یعنی نسبت به ۱۰۰؛ بنابراین ۲۵٪ برابر است با کسر بیست‌وپنج‌صدم یا یک‌چهارم.",
                        "برای تبدیل یک کسر ساده به درصد، مخرج آن را با ضرب یا تقسیم به ۱۰۰ می‌رسانیم.",
                        "مجموع درصدهای همهٔ بخش‌های یک کل (مثل نمودار دایره‌ای) همیشه دقیقاً ۱۰۰٪ است."
                    ),
                    keyPointFa = "۵۰٪ = نصف، ۲۵٪ = یک‌چهارم، ۲۰٪ = یک‌پنجم و ۱۰٪ = یک‌دهم.",
                    mathFormula = "[1/4] = [25/100] = 25% | 25% × 80 = 20",
                    mathFormulaCaptionFa = "تبدیل کسر به درصد و محاسبهٔ درصد یک عدد",
                    videoTitleFa = "فروشگاه تخفیف‌دار دهکده پنجمستان",
                    videoDurationFa = "۰۶:۰۵ دقیقه",
                    estimatedMinutes = 10,
                    xpReward = 45,
                    starReward = 16,
                    exercisePromptFa = "۲۰ درصد از عدد ۱۵۰ برابر با چند است؟",
                    exerciseFormula = "20% × 150 = [1/5] × 150 = ?",
                    exerciseOptions = listOf("20", "25", "30", "35"),
                    correctOptionIndex = 2,
                    exerciseHintFa = "۲۰٪ برابر با یک‌پنجم است؛ پس ۱۵۰ را بر ۵ تقسیم کن."
                )
            )
        ),

        // ═══════════════════════════════════════════════════════════════
        // فصل ۴: تقارن و چندضلعی‌ها (صفحات ۱۰۴ تا ۱۲۹)
        // ═══════════════════════════════════════════════════════════════
        ChapterModel(
            id = "math_ch4",
            subjectId = SubjectId.MATH,
            titleFa = "فصل ۴: تقارن و چندضلعی‌ها",
            lessons = listOf(
                LessonModel(
                    id = "math_ch4_l1",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۴: تقارن و چندضلعی‌ها",
                    titleFa = "تقارن محوری",
                    summaryFa = "رسم قرینهٔ شکل نسبت به خط تقارن و شمارش خط‌های تقارن شکل‌های هندسی.",
                    explanationParagraphs = listOf(
                        "خط تقارن خطی است که شکل را به دو نیمهٔ کاملاً مساوی تقسیم می‌کند که با تا کردن روی هم منطبق می‌شوند.",
                        "مربع ۴ خط تقارن، مستطیل و لوزی ۲ خط تقارن و مثلث متساوی‌الاضلاع ۳ خط تقارن دارند.",
                        "متوازی‌الاضلاع هیچ خط تقارن محوری ندارد (اما تقارن مرکزی دارد!)."
                    ),
                    keyPointFa = "فاصلهٔ هر نقطه تا خط تقارن با فاصلهٔ قرینهٔ آن تا خط تقارن برابر است.",
                    mathFormula = "Square: 4 | Rectangle: 2 | Parallelogram: 0",
                    mathFormulaCaptionFa = "تعداد خط‌های تقارن محوری شکل‌های معروف",
                    videoTitleFa = "آینه‌ها و کاشی‌کاری ایرانی در ریاضی‌کده",
                    videoDurationFa = "۰۴:۵۰ دقیقه",
                    estimatedMinutes = 8,
                    xpReward = 35,
                    starReward = 13,
                    exercisePromptFa = "کدام شکل هندسی دقیقاً ۴ خط تقارن محوری دارد؟",
                    exerciseOptions = listOf("مستطیل", "لوزی غیرمربع", "مربع", "متوازی‌الاضلاع"),
                    correctOptionIndex = 2,
                    exerciseHintFa = "۲ خط از وسط ضلع‌های روبه‌رو و ۲ خط روی قطرها."
                ),
                LessonModel(
                    id = "math_ch4_l2",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۴: تقارن و چندضلعی‌ها",
                    titleFa = "تقارن مرکزی",
                    summaryFa = "دوران ۱۸۰ درجه‌ای شکل حول یک نقطه (مرکز تقارن) و تشخیص شکل‌های دارای تقارن مرکزی.",
                    explanationParagraphs = listOf(
                        "اگر شکلی را ۱۸۰ درجه (نیم‌دور) حول یک نقطه بچرخانیم و دقیقاً روی خودش قرار بگیرد، آن نقطه «مرکز تقارن» است.",
                        "مربع، مستطیل، لوزی و متوازی‌الاضلاع همه مرکز تقارن دارند که محل برخورد دو قطر آن‌هاست.",
                        "هر مثلث (حتی متساوی‌الاضلاع) مرکز تقارن ندارد."
                    ),
                    keyPointFa = "قرینهٔ هر نقطه نسبت به مرکز تقارن در همان فاصله و در جهت مخالف آن قرار دارد.",
                    mathFormula = "Rotation = 180°",
                    mathFormulaCaptionFa = "دوران نیم‌دور (۱۸۰ درجه) حول مرکز تقارن",
                    videoTitleFa = "فرفرهٔ چرخان و راز تقارن مرکزی",
                    videoDurationFa = "۰۴:۳۵ دقیقه",
                    estimatedMinutes = 8,
                    xpReward = 35,
                    starReward = 13,
                    exercisePromptFa = "کدام شکل هندسی تقارن محوری ندارد، اما تقارن مرکزی دارد؟",
                    exerciseOptions = listOf("مربع", "متوازی‌الاضلاع", "مثلث متساوی‌الساقین", "ذوزنقه متساوی‌الساقین"),
                    correctOptionIndex = 1,
                    exerciseHintFa = "وقتی آن را نیم‌دور (۱۸۰ درجه) می‌چرخانیم روی خودش می‌افتد، اما با تا کردن منطبق نمی‌شود."
                ),
                LessonModel(
                    id = "math_ch4_l3",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۴: تقارن و چندضلعی‌ها",
                    titleFa = "زاویه و نیمساز",
                    summaryFa = "مجموع زاویه‌های داخلی مثلث (۱۸۰°) و رسم نیمساز یک زاویه.",
                    explanationParagraphs = listOf(
                        "مجموع اندازهٔ سه زاویهٔ داخلی هر مثلث (کوچک یا بزرگ) همیشه دقیقاً ۱۸۰ درجه است.",
                        "نیمساز یک زاویه، نیم‌خطی است که از رأس زاویه می‌گذرد و آن زاویه را به دو زاویهٔ کاملاً مساوی تقسیم می‌کند.",
                        "برای یافتن زاویهٔ مجهول مثلث، مجموع دو زاویهٔ معلوم را از ۱۸۰ درجه کم می‌کنیم."
                    ),
                    keyPointFa = "نیمساز زاویهٔ راست (۹۰°)، دو زاویهٔ ۴۵° می‌سازد.",
                    mathFormula = "∠A + ∠B + ∠C = 180°",
                    mathFormulaCaptionFa = "قانون طلایی مجموع زاویه‌های هر مثلث",
                    videoTitleFa = "زاویه‌ها و قیچی جادویی نیمساز",
                    videoDurationFa = "۰۵:۰۰ دقیقه",
                    estimatedMinutes = 9,
                    xpReward = 40,
                    starReward = 14,
                    exercisePromptFa = "اگر دو زاویهٔ یک مثلث ۵۵° و ۷۵° باشند، زاویهٔ سوم چند درجه است؟",
                    exerciseFormula = "180° − (55° + 75°) = ?",
                    exerciseOptions = listOf("40°", "50°", "60°", "70°"),
                    correctOptionIndex = 1,
                    exerciseHintFa = "اول جمع دو زاویه: ۵۵ + ۷۵ = ۱۳۰؛ حالا ۱۸۰ − ۱۳۰."
                ),
                LessonModel(
                    id = "math_ch4_l4",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۴: تقارن و چندضلعی‌ها",
                    titleFa = "چندضلعی‌ها و مجموع زاویه‌های آن‌ها",
                    summaryFa = "مجموع زاویه‌های داخلی چهارضلعی (۳۶۰°) و ویژگی‌های ضلع‌ها، قطرها و زاویه‌ها.",
                    explanationParagraphs = listOf(
                        "هر چهارضلعی را می‌توان با یک قطر به دو مثلث تقسیم کرد؛ بنابراین مجموع زاویه‌های داخلی هر چهارضلعی ۲ × ۱۸۰° = ۳۶۰° است.",
                        "در متوازی‌الاضلاع، مستطیل، مربع و لوزی، ضلع‌های روبه‌رو موازی و مساوی‌اند و قطرها یکدیگر را نصف می‌کنند.",
                        "در مربع و لوزی، قطرها بر هم عمود و نیمساز زاویه‌ها هستند."
                    ),
                    keyPointFa = "چهارضلعی‌هایی که دو ضلع موازی و دو ضلع غیرموازی دارند، ذوزنقه نامیده می‌شوند.",
                    mathFormula = "2 × 180° = 360°",
                    mathFormulaCaptionFa = "مجموع زاویه‌های داخلی هر چهارضلعی",
                    videoTitleFa = "باشگاه چهارضلعی‌ها در دهکده پنجمستان",
                    videoDurationFa = "۰۵:۳۰ دقیقه",
                    estimatedMinutes = 9,
                    xpReward = 40,
                    starReward = 14,
                    exercisePromptFa = "سه زاویهٔ یک چهارضلعی ۹۰°، ۱۱۰° و ۷۰° هستند. زاویهٔ چهارم چند درجه است؟",
                    exerciseFormula = "360° − (90° + 110° + 70°) = ?",
                    exerciseOptions = listOf("80°", "90°", "100°", "110°"),
                    correctOptionIndex = 1,
                    exerciseHintFa = "مجموع سه زاویه ۲۷۰ درجه است؛ حالا ۳۶۰ − ۲۷۰."
                )
            )
        )
    )
}
