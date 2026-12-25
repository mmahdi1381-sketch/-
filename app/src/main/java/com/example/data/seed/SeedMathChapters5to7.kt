package com.example.data.seed

import com.example.domain.model.ChapterModel
import com.example.domain.model.LessonModel
import com.example.domain.model.SubjectId

/**
 * Official Iranian 5th-grade Math Textbook (کد ۵۰۵، چاپ ۱۴۰۵) — Chapters 5 to 7.
 */
object SeedMathChapters5to7 {

    val chapters: List<ChapterModel> = listOf(
        // ═══════════════════════════════════════════════════════════════
        // فصل ۵: عددهای اعشاری (صفحات ۱۳۰ تا ۱۵۷)
        // ═══════════════════════════════════════════════════════════════
        ChapterModel(
            id = "math_ch5",
            subjectId = SubjectId.MATH,
            titleFa = "فصل ۵: عددهای اعشاری",
            lessons = listOf(
                LessonModel(
                    id = "math_ch5_l1",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۵: عددهای اعشاری",
                    titleFa = "عددهای اعشاری (دهم، صدم، هزارم)",
                    summaryFa = "خواندن و نوشتن در جدول ارزش مکانی اعشاری، مقایسه و تبدیل واحدها.",
                    explanationParagraphs = listOf(
                        "سمت راست ممیز (.) مرتبه‌های اعشاری را نشان می‌دهد: اولین رقم «دهم»، دومین رقم «صدم» و سومین رقم «هزارم» است.",
                        "گذاشتن صفر در انتهای سمت راست بخش اعشاری مقدار عدد را تغییر نمی‌دهد (مثلاً ۰.۵ = ۰.۵۰ = ۰.۵۰۰).",
                        "در تبدیل واحدها: ۱ سانتی‌متر = ۰.۰۱ متر، ۱ میلی‌متر = ۰.۰۰۱ متر و ۱ گرم = ۰.۰۰۱ کیلوگرم."
                    ),
                    keyPointFa = "برای مقایسهٔ دو عدد اعشاری، ابتدا قسمت صحیح و سپس دهم، صدم و هزارم را از چپ مقایسه کن.",
                    mathFormula = "2.35 = 2 + 0.3 + 0.05 | 35 cm = 0.35 m",
                    mathFormulaCaptionFa = "بسط اعشاری و تبدیل سانتی‌متر به متر",
                    videoTitleFa = "خط‌کش جادویی و جهان عددهای اعشاری",
                    videoDurationFa = "۰۵:۲۰ دقیقه",
                    estimatedMinutes = 9,
                    xpReward = 40,
                    starReward = 14,
                    exercisePromptFa = "۲۵۰ گرم برابر با چند کیلوگرم است؟",
                    exerciseFormula = "250 g = ? kg",
                    exerciseOptions = listOf("2.5 kg", "0.25 kg", "0.025 kg", "25 kg"),
                    correctOptionIndex = 1,
                    exerciseHintFa = "هر کیلوگرم ۱۰۰۰ گرم است؛ پس ۲۵۰ را بر ۱۰۰۰ تقسیم کن."
                ),
                LessonModel(
                    id = "math_ch5_l2",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۵: عددهای اعشاری",
                    titleFa = "جمع عددهای اعشاری",
                    summaryFa = "جمع روی محور و به صورت ستونی با هم‌تراز کردن ممیزها و برآورد پاسخ.",
                    explanationParagraphs = listOf(
                        "در جمع ستونی، ممیزها باید دقیقاً زیر یکدیگر قرار گیرند تا دهم زیر دهم و صدم زیر صدم باشد.",
                        "اگر تعداد رقم‌های اعشار دو عدد برابر نبود، به انتهای عدد کوتاه‌تر صفر اضافه می‌کنیم.",
                        "پیش از محاسبه می‌توانیم عددها را تقریب بزنیم تا از درستی نتیجه مطمئن شویم."
                    ),
                    keyPointFa = "همیشه قبل از جمع زدن، ممیزها را هم‌ستون کن!",
                    mathFormula = "1.40 + 2.65 = 4.05",
                    mathFormulaCaptionFa = "هم‌ترازی ممیزها با افزودن صفر به انتهای ۱.۴",
                    videoTitleFa = "فروشگاه میوه و جمع عددهای اعشاری",
                    videoDurationFa = "۰۴:۴۵ دقیقه",
                    estimatedMinutes = 8,
                    xpReward = 40,
                    starReward = 14,
                    exercisePromptFa = "حاصل جمع دو عدد اعشاری زیر کدام است؟",
                    exerciseFormula = "1.25 + 0.75 = ?",
                    exerciseOptions = listOf("1.90", "2.00", "2.10", "1.95"),
                    correctOptionIndex = 1,
                    exerciseHintFa = "۲۵ صدم به اضافهٔ ۷۵ صدم برابر ۱۰۰ صدم یا همان ۱ واحد کامل است."
                ),
                LessonModel(
                    id = "math_ch5_l3",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۵: عددهای اعشاری",
                    titleFa = "تفریق عددهای اعشاری",
                    summaryFa = "قرض گرفتن از روی ممیز، افزودن صفر به انتهای عدد صحیح و حل مسائل.",
                    explanationParagraphs = listOf(
                        "در تفریق عدد اعشاری از یک عدد صحیح، ابتدا بعد از عدد صحیح ممیز و به تعداد نیاز صفر قرار می‌دهیم (مثلاً ۵ = ۵.۰۰).",
                        "اگر رقم بالایی از رقم پایینی کوچک‌تر بود، مانند تفریق معمولی از مرتبهٔ سمت چپ قرض می‌گیریم.",
                        "در پایان، ممیز پاسخ را دقیقاً در همان ستون ممیزها پایین می‌آوریم."
                    ),
                    keyPointFa = "عدد ۵ همان ۵.۰۰ است — فراموش نکن برای تفریق دقیق صفرها را بنویسی!",
                    mathFormula = "5.00 − 2.35 = 2.65",
                    mathFormulaCaptionFa = "تفریق عدد اعشاری از عدد صحیح",
                    videoTitleFa = "بازگشت پول در نانوایی دهکده پنجمستان",
                    videoDurationFa = "۰۴:۵۵ دقیقه",
                    estimatedMinutes = 8,
                    xpReward = 40,
                    starReward = 14,
                    exercisePromptFa = "حاصل تفریق اعشاری زیر چیست؟",
                    exerciseFormula = "4.6 − 1.85 = ?",
                    exerciseOptions = listOf("2.75", "2.85", "3.25", "2.65"),
                    correctOptionIndex = 0,
                    exerciseHintFa = "۴.۶ را به شکل ۴.۶۰ بنویس و سپس تفریق ستونی بزن."
                ),
                LessonModel(
                    id = "math_ch5_l4",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۵: عددهای اعشاری",
                    titleFa = "ضرب عددهای اعشاری",
                    summaryFa = "قانون شمارش رقم‌های اعشار، ضرب در ۱۰/۱۰۰/۱۰۰۰ و مقایسهٔ حاصل‌ضرب با عامل‌ها.",
                    explanationParagraphs = listOf(
                        "برای ضرب دو عدد اعشاری، ابتدا بدون در نظر گرفتن ممیز مانند عددهای طبیعی ضرب را انجام می‌دهیم.",
                        "سپس تعداد رقم‌های سمت راست ممیز هر دو عدد را می‌شماریم و از راست در حاصل‌ضرب ممیز می‌گذاریم.",
                        "در ضرب در ۱۰، ۱۰۰ و ۱۰۰۰ ممیز به ترتیب ۱، ۲ و ۳ مرتبه به سمت راست حرکت می‌کند."
                    ),
                    keyPointFa = "اگر عددی را در عددی کوچک‌تر از ۱ ضرب کنیم، پاسخ از خودش کوچک‌تر می‌شود!",
                    mathFormula = "0.4 × 0.3 = 0.12 | 3.45 × 10 = 34.5",
                    mathFormulaCaptionFa = "مجموع رقم‌های اعشار = ۱ + ۱ = ۲ رقم در حاصل‌ضرب",
                    videoTitleFa = "شعبده‌بازی جابه‌جایی ممیز در ضرب",
                    videoDurationFa = "۰۵:۱۰ دقیقه",
                    estimatedMinutes = 9,
                    xpReward = 45,
                    starReward = 16,
                    exercisePromptFa = "حاصل ضرب زیر کدام است؟",
                    exerciseFormula = "0.6 × 0.5 = ?",
                    exerciseOptions = listOf("3.0", "0.3", "0.03", "30"),
                    correctOptionIndex = 1,
                    exerciseHintFa = "۶ × ۵ = ۳۰ و مجموع رقم‌های اعشار ۲ رقم است: ۰.۳۰ = ۰.۳."
                )
            )
        ),

        // ═══════════════════════════════════════════════════════════════
        // فصل ۶: اندازه‌گیری (صفحات ۱۵۸ تا ۱۸۵)
        // ═══════════════════════════════════════════════════════════════
        ChapterModel(
            id = "math_ch6",
            subjectId = SubjectId.MATH,
            titleFa = "فصل ۶: اندازه‌گیری",
            lessons = listOf(
                LessonModel(
                    id = "math_ch6_l1",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۶: اندازه‌گیری",
                    titleFa = "مساحت لوزی و ذوزنقه",
                    summaryFa = "فرمول مساحت لوزی با دو قطر و مساحت ذوزنقه با دو قاعده و ارتفاع.",
                    explanationParagraphs = listOf(
                        "مساحت لوزی برابر است با نصف حاصل‌ضرب دو قطر آن: قطر بزرگ × قطر کوچک تقسیم بر ۲.",
                        "مساحت ذوزنقه برابر است با مجموع دو قاعدهٔ موازی، ضرب در ارتفاع، تقسیم بر ۲.",
                        "واحد مساحت همیشه مربع (مثل سانتی‌متر مربع cm²) است."
                    ),
                    keyPointFa = "در مساحت ذوزنقه ابتدا دو قاعده را داخل پرانتز جمع کن، سپس در ارتفاع ضرب و بر ۲ تقسیم کن.",
                    mathFormula = "Rhombus: (d₁ × d₂) ÷ 2 | Trapezoid: ((b₁ + b₂) × h) ÷ 2",
                    mathFormulaCaptionFa = "فرمول استاندارد مساحت لوزی و ذوزنقه",
                    videoTitleFa = "بادبادک لوزی و پل ذوزنقه‌ای در ریاضی‌کده",
                    videoDurationFa = "۰۵:۴۰ دقیقه",
                    estimatedMinutes = 10,
                    xpReward = 45,
                    starReward = 15,
                    exercisePromptFa = "مساحت ذوزنقه‌ای با قاعده‌های ۶ و ۱۰ سانتی‌متر و ارتفاع ۴ سانتی‌متر چند است؟",
                    exerciseFormula = "A = ((6 + 10) × 4) ÷ 2 = ?",
                    exerciseOptions = listOf("24 cm²", "32 cm²", "48 cm²", "64 cm²"),
                    correctOptionIndex = 1,
                    exerciseHintFa = "۶ + ۱۰ = ۱۶؛ ۱۶ × ۴ = ۶۴؛ ۶۴ ÷ ۲ = ۳۲."
                ),
                LessonModel(
                    id = "math_ch6_l2",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۶: اندازه‌گیری",
                    titleFa = "محیط دایره",
                    summaryFa = "شعاع، قطر، عدد پی (π ≈ ۳.۱۴) و محاسبهٔ محیط دایره، نیم‌دایره و ربع‌دایره.",
                    explanationParagraphs = listOf(
                        "قطر دایره همیشه دقیقاً دو برابر شعاع آن است (d = 2 × r).",
                        "محیط هر دایره تقریباً ۳.۱۴ برابر قطر آن است که این نسبت ثابت را عدد پی (π) می‌نامیم.",
                        "در برخی تمرین‌های سریع از تقریب عدد ۳ به جای ۳.۱۴ استفاده می‌کنیم."
                    ),
                    keyPointFa = "برای محاسبهٔ محیط نیم‌دایره، علاوه بر نصف محیط، اندازهٔ قطر را هم اضافه کن!",
                    mathFormula = "C = d × π ≈ d × 3.14",
                    mathFormulaCaptionFa = "محیط دایره = قطر × عدد پی (۳.۱۴)",
                    videoTitleFa = "راز چرخ‌وفلک و عدد جادویی پی",
                    videoDurationFa = "۰۵:۱۵ دقیقه",
                    estimatedMinutes = 9,
                    xpReward = 45,
                    starReward = 15,
                    exercisePromptFa = "محیط دایره‌ای به شعاع ۵ سانتی‌متر چقدر است؟ (π ≈ 3.14)",
                    exerciseFormula = "d = 2 × 5 = 10 cm → C = 10 × 3.14 = ?",
                    exerciseOptions = listOf("15.7 cm", "31.4 cm", "30.14 cm", "62.8 cm"),
                    correctOptionIndex = 1,
                    exerciseHintFa = "اول قطر را پیدا کن: ۲ × ۵ = ۱۰؛ سپس ۱۰ × ۳.۱۴."
                ),
                LessonModel(
                    id = "math_ch6_l3",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۶: اندازه‌گیری",
                    titleFa = "حجم",
                    summaryFa = "سانتی‌متر مکعب (cm³)، حجم مکعب و مکعب مستطیل و شکل‌های ترکیبی.",
                    explanationParagraphs = listOf(
                        "مقدار فضایی که یک جسم سه‌بعدی اشغال می‌کند، «حجم» نام دارد.",
                        "حجم مکعب مستطیل از ضرب طول، عرض و ارتفاع در یکدیگر به دست می‌آید.",
                        "برای حجم شکل‌های ترکیبی، آن‌ها را به دو یا چند مکعب مستطیل ساده تقسیم کرده و حجم‌ها را جمع می‌کنیم."
                    ),
                    keyPointFa = "واحد حجم همیشه مکعب (مثل cm³) نوشته می‌شود.",
                    mathFormula = "V = l × w × h = 6 × 3 × 2 = 36 cm³",
                    mathFormulaCaptionFa = "حجم مکعب مستطیل = طول × عرض × ارتفاع",
                    videoTitleFa = "ساختن برج با مکعب‌های یک‌سانتی‌متری",
                    videoDurationFa = "۰۵:۳۰ دقیقه",
                    estimatedMinutes = 9,
                    xpReward = 45,
                    starReward = 15,
                    exercisePromptFa = "حجم یک مکعب به ضلع ۴ سانتی‌متر برابر با چند سانتی‌متر مکعب است؟",
                    exerciseFormula = "V = 4 × 4 × 4 = ?",
                    exerciseOptions = listOf("12 cm³", "16 cm³", "48 cm³", "64 cm³"),
                    correctOptionIndex = 3,
                    exerciseHintFa = "۴ × ۴ = ۱۶ و حالا ۱۶ × ۴."
                ),
                LessonModel(
                    id = "math_ch6_l4",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۶: اندازه‌گیری",
                    titleFa = "گنجایش",
                    summaryFa = "رابطهٔ لیتر، سانتی‌متر مکعب، سی‌سی و میلی‌لیتر در ظرف‌های روزمره.",
                    explanationParagraphs = listOf(
                        "مقدار مایعی که یک ظرف می‌تواند در خود جای دهد، «گنجایش» آن ظرف است.",
                        "یک مکعب توخالی به ضلع ۱۰ سانتی‌متر حجمی برابر ۱۰۰۰ سانتی‌متر مکعب دارد و دقیقاً ۱ لیتر آب می‌گیرد.",
                        "واحدهای هم‌ارز: ۱ لیتر = ۱۰۰۰ سانتی‌متر مکعب = ۱۰۰۰ سی‌سی = ۱۰۰۰ میلی‌لیتر."
                    ),
                    keyPointFa = "۱ لیتر دقیقاً برابر با ۱۰۰۰ میلی‌لیتر یا ۱۰۰۰ سانتی‌متر مکعب است.",
                    mathFormula = "1 L = 1,000 cm³ = 1,000 cc = 1,000 mL",
                    mathFormulaCaptionFa = "رابطهٔ اصلی واحدهای گنجایش و حجم",
                    videoTitleFa = "آکواریوم یوزی و اندازه‌گیری لیتر",
                    videoDurationFa = "۰۴:۴۵ دقیقه",
                    estimatedMinutes = 8,
                    xpReward = 40,
                    starReward = 14,
                    exercisePromptFa = "گنجایش یک بطری آب‌معدنی کوچک برابر ۵۰۰ میلی‌لیتر است. این مقدار چند لیتر است؟",
                    exerciseFormula = "500 mL = ? L",
                    exerciseOptions = listOf("0.05 L", "0.5 L", "5 L", "0.25 L"),
                    correctOptionIndex = 1,
                    exerciseHintFa = "۵۰۰ دقیقاً نصف ۱۰۰۰ است، یعنی نیم لیتر (۰.۵ لیتر)."
                )
            )
        ),

        // ═══════════════════════════════════════════════════════════════
        // فصل ۷: آمار و احتمال (صفحات ۱۸۶ تا ۲۰۷)
        // ═══════════════════════════════════════════════════════════════
        ChapterModel(
            id = "math_ch7",
            subjectId = SubjectId.MATH,
            titleFa = "فصل ۷: آمار و احتمال",
            lessons = listOf(
                LessonModel(
                    id = "math_ch7_l1",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۷: آمار و احتمال",
                    titleFa = "جمع‌آوری و نمایش داده‌ها",
                    summaryFa = "خواندن و مقایسهٔ نمودار ستونی، دایره‌ای و نمودار خط شکسته.",
                    explanationParagraphs = listOf(
                        "برای مقایسهٔ تعداد موضوع‌های مختلف از «نمودار ستونی» استفاده می‌کنیم.",
                        "برای نشان دادن سهم هر بخش از کل (مخصوصاً با درصد) «نمودار دایره‌ای» بهترین انتخاب است.",
                        "برای نمایش تغییرات یک کمیت در طول زمان (مثل تغییر دما در طول روز) از «نمودار خط شکسته» بهره می‌بریم."
                    ),
                    keyPointFa = "نمودار خط شکسته بهترین نمودار برای نشان دادن روند تغییرها در طول زمان است!",
                    mathFormula = "Bar: compare | Pie: % of whole | Line: change over time",
                    mathFormulaCaptionFa = "کاربرد هر نوع نمودار در آمار پنجم",
                    videoTitleFa = "خبرنگار کوچک و نمودارهای جادویی",
                    videoDurationFa = "۰۵:۰۵ دقیقه",
                    estimatedMinutes = 8,
                    xpReward = 40,
                    starReward = 14,
                    exercisePromptFa = "برای نشان دادن تغییر دمای هوا در یک هفته کدام نمودار مناسب‌تر است؟",
                    exerciseOptions = listOf("نمودار دایره‌ای", "نمودار خط شکسته", "جدول ضرب", "دایرهٔ کسری"),
                    correctOptionIndex = 1,
                    exerciseHintFa = "کدام نمودار تغییر یک مقدار در طول زمان را بهتر نمایش می‌دهد؟"
                ),
                LessonModel(
                    id = "math_ch7_l2",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۷: آمار و احتمال",
                    titleFa = "میانگین",
                    summaryFa = "محاسبهٔ معدل و میانگین داده‌ها به کمک هم‌سطح کردن و تقسیم مجموع بر تعداد.",
                    explanationParagraphs = listOf(
                        "برای یافتن میانگین چند عدد، ابتدا همهٔ آن‌ها را جمع می‌کنیم و سپس بر تعدادشان تقسیم می‌کنیم.",
                        "میانگین به معنی تقسیم مساوی یا هم‌تراز کردن همهٔ داده‌ها است.",
                        "میانگین همیشه عددی بین کوچک‌ترین و بزرگ‌ترین داده قرار می‌گیرد."
                    ),
                    keyPointFa = "اگر مجموع ۳ عدد برابر ۵۴ باشد، میانگین آن‌ها ۵۴ ÷ ۳ = ۱۸ است.",
                    mathFormula = "Average = (Sum of values) ÷ Count",
                    mathFormulaCaptionFa = "فرمول اصلی محاسبهٔ میانگین",
                    videoTitleFa = "عدل و انصاف با فرمول میانگین",
                    videoDurationFa = "۰۴:۵۰ دقیقه",
                    estimatedMinutes = 8,
                    xpReward = 40,
                    starReward = 14,
                    exercisePromptFa = "میانگین چهار نمرهٔ ۱۶، ۱۸، ۲۰ و ۱۴ برابر با چند است؟",
                    exerciseFormula = "(16 + 18 + 20 + 14) ÷ 4 = ?",
                    exerciseOptions = listOf("16", "17", "18", "19"),
                    correctOptionIndex = 1,
                    exerciseHintFa = "مجموع چهار نمره ۶۸ است؛ حالا ۶۸ را بر ۴ تقسیم کن."
                ),
                LessonModel(
                    id = "math_ch7_l3",
                    subjectId = SubjectId.MATH,
                    chapterTitleFa = "فصل ۷: آمار و احتمال",
                    titleFa = "احتمال و بازی عادلانه",
                    summaryFa = "واژه‌های احتمال (حتمی، بیشتر، برابر، کمتر، ناممکن)، تاس، سکه و چرخنده.",
                    explanationParagraphs = listOf(
                        "برای توصیف شانس رخ دادن یک اتفاق از واژه‌های: حتمی، احتمال بیشتر، شانس برابر، احتمال کمتر و ناممکن استفاده می‌کنیم.",
                        "در یک تاس سالم و استاندارد، شانس آمدن هر عدد از ۱ تا ۶ کاملاً برابر است.",
                        "یک بازی زمانی «عادلانه» است که شانس برنده شدن همهٔ بازیکنان با هم برابر باشد."
                    ),
                    keyPointFa = "در یک سکهٔ سالم، شانس آمدن «رو» و «پشت» دقیقاً برابر (۵۰٪) است.",
                    mathFormula = "P(even on die) = [3/6] = [1/2] = 50%",
                    mathFormulaCaptionFa = "احتمال آمدن عدد زوج (۲، ۴، ۶) در یک پرتاب تاس",
                    videoTitleFa = "چرخندهٔ شانس و مسابقهٔ عادلانه با یوزی",
                    videoDurationFa = "۰۵:۱۵ دقیقه",
                    estimatedMinutes = 9,
                    xpReward = 45,
                    starReward = 15,
                    exercisePromptFa = "در کیسه‌ای ۵ مهرهٔ قرمز، ۱ مهرهٔ آبی و ۰ مهرهٔ زرد هست. احتمال خارج کردن مهرهٔ زرد چیست؟",
                    exerciseOptions = listOf("حتمی", "بیشتر", "کمتر", "ناممکن"),
                    correctOptionIndex = 3,
                    exerciseHintFa = "وقتی هیچ مهرهٔ زردی در کیسه نیست، اتفاق افتادن آن چه حالتی دارد؟"
                )
            )
        )
    )
}
