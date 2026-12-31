package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.SubjectId
import com.example.ui.theme.AdventureOrange
import com.example.ui.theme.AdventureOrangeSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.GoldenDeep
import com.example.ui.theme.GoldenSoft
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SubjectArtColor
import com.example.ui.theme.SubjectMathColor
import com.example.ui.theme.SubjectPersianColor
import com.example.ui.theme.SubjectScienceColor
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenSoft
import com.example.ui.theme.Turquoise
import com.example.ui.theme.TurquoiseSoft
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.random.Random

@Immutable
data class YooziFeedbackContent(
    val headlineFa: String,
    val subtitleFa: String,
    val bonusXp: Int = 0,
    val bonusStars: Int = 0,
    val streakBadgeFa: String? = null
)

object YooziFeedbackBank {

    private val generalPraiseHeadlines = listOf(
        "هورا! دقیقاً درست زدی!",
        "ایول نابغه‌ی پنجمی!",
        "آفرین! یوزی برات دست و هورا زد!",
        "فوق‌العاده بود! می‌درخشی!",
        "بی‌نظیر! همین‌جوری ادامه بده!",
        "هزار آفرین! هوش و دقتت عالیه!",
        "درستِ درست! یه ستاره به افتخارت!",
        "چه پاسخ قشنگی! یوزی کلی ذوق کرد!"
    )

    private val subjectPraiseTag = mapOf(
        SubjectId.MATH to listOf(
            "محاسبه‌گرِ تیزبین!",
            "ذهن ریاضی‌ات فوق‌العاده کار می‌کنه!",
            "کسر و عددها رو قشنگ بلدی!"
        ),
        SubjectId.SCIENCE to listOf(
            "دانشمندِ کنجکاو و کاوشگر!",
            "عین یه پژوهشگر درست فکر کردی!",
            "راز طبیعت و آزمایش رو خوب شناختی!"
        ),
        SubjectId.PERSIAN to listOf(
            "ادیبِ خوش‌سخن و دقیق!",
            "واژه‌ها و مفهوم متن رو عالی فهمیدی!",
            "قلم و فهم ادبی‌ات بی‌نظیره!"
        ),
        SubjectId.SOCIAL to listOf(
            "جهانگرد و تاریخ‌دانِ باهوش!",
            "ایران و جهان رو خوب می‌شناسی!",
            "دقتت در مسائل اجتماعی عالیه!"
        ),
        SubjectId.HEDIEHA to listOf(
            "دل‌پاک، دانا و خوش‌فکر!",
            "پیام زیبای درس رو خیلی خوب گرفتی!",
            "آفرین به این دقت و ادب!"
        ),
        SubjectId.ART to listOf(
            "هنرمندِ خلاق و خوش‌سلیقه!",
            "چشم هنرمندانه‌ات دقیق کار کرد!",
            "رنگ و نقش رو فوق‌العاده تشخیص دادی!"
        )
    )

    private val correctiveHeadlines = listOf(
        "اشکالی نداره قهرمان، الان یادش می‌گیریم!",
        "نزدیک بود! بیا این نکته رو باهم مرور کنیم",
        "هر اشتباه، یه پله برای یادگیری بهتره!",
        "آفرین که تلاش کردی! حالا درستش رو ببین",
        "یوزی کنارتِ تا این سؤال رو کامل یاد بگیری!"
    )

    private val subjectCorrectiveTips = mapOf(
        SubjectId.MATH to listOf(
            "راهنمایی اصلاحی: اول صورت و مخرج کسر یا جای ممیز اعشار رو دوباره با دقت بررسی کن و محاسبه رو مرحله‌به‌مرحله انجام بده.",
            "راهنمایی اصلاحی: اگه عددها بزرگ بود، سؤال رو به بخش‌های کوچیک‌تر بشکن و آخرش پاسخت رو با منطق مسئله چک کن."
        ),
        SubjectId.SCIENCE to listOf(
            "راهنمایی اصلاحی: به آزمایش کتاب و اتفاق‌های واقعی اطراف خودت فکر کن؛ علت و نتیجه همیشه با هم رابطه‌ی مستقیم دارن.",
            "راهنمایی اصلاحی: یک بار دیگه مقایسه کن چه چیزی تغییر کرد و چه چیزهایی ثابت موندن."
        ),
        SubjectId.PERSIAN to listOf(
            "راهنمایی اصلاحی: جمله‌ی اصلی درس یا بیت شعر رو آرام در ذهنت بخون و به معنی کلمه‌های کلیدی دقت کن.",
            "راهنمایی اصلاحی: پیام اصلی داستان و نقش کلمه‌ها در جمله همیشه سرنخِ پاسخ درست هستند."
        ),
        SubjectId.SOCIAL to listOf(
            "راهنمایی اصلاحی: نقشه ایران، موقعیت جغرافیایی یا ترتیب تاریخی رویداد رو در ذهنت مرور کن.",
            "راهنمایی اصلاحی: به کلیدواژه‌ی سؤال (مکان، شغل، راه یا دوره‌ی تاریخی) بیشتر دقت کن."
        ),
        SubjectId.HEDIEHA to listOf(
            "راهنمایی اصلاحی: به رفتار نیک و پیام اصلی داستان درس فکر کن؛ هدیه‌های آسمان همیشه راه مهربانی و درستی رو نشون می‌ده.",
            "راهنمایی اصلاحی: اسم شخصیت‌های داستان و آموزه‌ی اصلی اون رو یک‌بار دیگه در ذهنت زنده کن."
        ),
        SubjectId.ART to listOf(
            "راهنمایی اصلاحی: ترکیب رنگ‌های اصلی و فرعی یا محور تقارن طرح رو دوباره در ذهنت تصور کن.",
            "راهنمایی اصلاحی: به شکل، رنگ و جنس اثر هنری بیشتر توجه کن تا راحت‌تر تشخیصش بدی."
        )
    )

    /** Bonus XP per right answer scaled by active streak. */
    fun streakBonusXp(streak: Int): Int = when {
        streak >= 5 -> 15
        streak >= 3 -> 10
        streak >= 2 -> 5
        else -> 0
    }

    /** Bonus star awarded on streaks of 3, 5, 7, ... */
    fun streakBonusStars(streak: Int): Int = when {
        streak >= 5 && streak % 2 == 1 -> 2
        streak >= 2 && streak % 2 == 0 -> 1
        else -> 0
    }

    fun positiveFeedback(
        subjectId: SubjectId,
        streak: Int,
        seed: Int
    ): YooziFeedbackContent {
        val headline = when {
            streak >= 5 -> "کمبو ${streak.toPersianDigits()} تایی! افسانه‌ای شدی!"
            streak == 4 -> "۴ پاسخ درست پشت سر هم! طوفان هوش!"
            streak == 3 -> "هت‌تریک! ۳ پاسخ درست پیاپی!"
            streak == 2 -> "دوبل درخشان! ادامه بده قهرمان!"
            else -> generalPraiseHeadlines[Math.floorMod(seed, generalPraiseHeadlines.size)]
        }
        val tags = subjectPraiseTag[subjectId] ?: listOf("خیلی خوب یاد گرفتی!")
        val subtitle = tags[Math.floorMod(seed * 3 + streak, tags.size)]
        val bonusXp = streakBonusXp(streak)
        val bonusStars = streakBonusStars(streak)
        val badge = when {
            streak >= 2 -> "کمبو ×${streak.toPersianDigits()}"
            else -> null
        }
        return YooziFeedbackContent(
            headlineFa = headline,
            subtitleFa = subtitle,
            bonusXp = bonusXp,
            bonusStars = bonusStars,
            streakBadgeFa = badge
        )
    }

    fun correctiveFeedback(
        subjectId: SubjectId,
        seed: Int
    ): YooziFeedbackContent {
        val headline = correctiveHeadlines[Math.floorMod(seed, correctiveHeadlines.size)]
        val tips = subjectCorrectiveTips[subjectId] ?: listOf("راهنمایی اصلاحی: پاسخ درست و توضیح زیر رو با دقت بخون تا دفعه بعد راحت جواب بدی!")
        val tip = tips[Math.floorMod(seed * 5 + 1, tips.size)]
        return YooziFeedbackContent(
            headlineFa = headline,
            subtitleFa = tip
        )
    }

    fun quizSummaryTitle(score: Int, total: Int, bestStreak: Int): String {
        val ratio = if (total > 0) score.toFloat() / total else 0f
        return when {
            ratio >= 1f -> "نمره‌ی کامل! تو بی‌رقیبی!"
            ratio >= 0.8f -> "درخشش عالی! قهرمان آزمون!"
            bestStreak >= 3 -> "آفرین به این کمبو ${bestStreak.toPersianDigits()} تایی!"
            ratio >= 0.5f -> "خوب پیش رفتی! یوزی بهت افتخار می‌کنه"
            else -> "تلاش ارزشمندی بود! دوباره امتحان کن"
        }
    }

    fun quizSummaryMessage(score: Int, total: Int, bestStreak: Int, bonusXp: Int): String {
        val base = "امتیاز تو: ${score.toPersianDigits()} از ${total.toPersianDigits()} پاسخ درست"
        return when {
            bestStreak >= 2 && bonusXp > 0 ->
                "$base • بهترین زنجیره: ${bestStreak.toPersianDigits()} پیاپی (+${bonusXp.toPersianDigits()} XP جایزه‌ی کمبو!)"
            bestStreak >= 2 ->
                "$base • بهترین زنجیره: ${bestStreak.toPersianDigits()} پاسخ درست پیاپی!"
            else -> "$base • یوزی برات دست می‌زنه!"
        }
    }
}

private enum class ConfettiShape { RECT, CIRCLE, RIBBON, STAR }

private data class ConfettiParticle(
    val startXFraction: Float,
    val startYFraction: Float,
    val vx: Float,
    val vy: Float,
    val size: Float,
    val color: Color,
    val rotationSpeed: Float,
    val initialRotation: Float,
    val swayAmp: Float,
    val swayFreq: Float,
    val shape: ConfettiShape,
    val delay: Float
)

/**
 * Full-overlay non-blocking colorful confetti cannon burst triggered whenever [triggerKey] increments (> 0).
 */
@Composable
fun ConfettiBurstOverlay(
    triggerKey: Int,
    modifier: Modifier = Modifier,
    particleCount: Int = 68,
    durationMillis: Int = 2200
) {
    val progress = remember { Animatable(1f) }
    val particles = remember(triggerKey, particleCount) {
        if (triggerKey <= 0) {
            emptyList()
        } else {
            val palette = listOf(
                GoldenYellow,
                AdventureOrange,
                Turquoise,
                SuccessGreen,
                ErrorCoral,
                SubjectArtColor,
                SubjectMathColor,
                SubjectPersianColor,
                SubjectScienceColor,
                Color(0xFFFF4081),
                Color(0xFF7C4DFF)
            )
            val rnd = Random(triggerKey * 997 + 31)
            List(particleCount) { idx ->
                val originMode = idx % 3
                val startX = when (originMode) {
                    0 -> 0.14f + rnd.nextFloat() * 0.14f
                    1 -> 0.72f + rnd.nextFloat() * 0.14f
                    else -> 0.36f + rnd.nextFloat() * 0.28f
                }
                val startY = when (originMode) {
                    2 -> 0.18f + rnd.nextFloat() * 0.12f
                    else -> 0.26f + rnd.nextFloat() * 0.12f
                }
                val vx = when (originMode) {
                    0 -> 0.10f + rnd.nextFloat() * 0.50f
                    1 -> -(0.10f + rnd.nextFloat() * 0.50f)
                    else -> (rnd.nextFloat() - 0.5f) * 0.65f
                }
                val vy = -(0.42f + rnd.nextFloat() * 0.52f)
                ConfettiParticle(
                    startXFraction = startX,
                    startYFraction = startY,
                    vx = vx,
                    vy = vy,
                    size = 9f + rnd.nextFloat() * 11f,
                    color = palette[rnd.nextInt(palette.size)],
                    rotationSpeed = (rnd.nextFloat() - 0.5f) * 900f,
                    initialRotation = rnd.nextFloat() * 360f,
                    swayAmp = 14f + rnd.nextFloat() * 24f,
                    swayFreq = 2f + rnd.nextFloat() * 4f,
                    shape = ConfettiShape.entries[rnd.nextInt(ConfettiShape.entries.size)],
                    delay = rnd.nextFloat() * 0.14f
                )
            }
        }
    }

    LaunchedEffect(triggerKey) {
        if (triggerKey > 0) {
            progress.snapTo(0f)
            progress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = durationMillis, easing = LinearEasing)
            )
        }
    }

    if (triggerKey > 0 && progress.value < 1f && particles.isNotEmpty()) {
        val rawT = progress.value
        Canvas(modifier = modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val gravity = 1.65f

            particles.forEach { p ->
                val localT = ((rawT - p.delay) / (1f - p.delay)).coerceIn(0f, 1f)
                if (localT <= 0f || localT >= 1f) return@forEach

                val fade = when {
                    localT < 0.72f -> 1f
                    else -> 1f - ((localT - 0.72f) / 0.28f)
                }
                val drag = 1f - 0.35f * localT
                val px = w * (p.startXFraction + p.vx * localT * drag) +
                    sin(localT * p.swayFreq * PI.toFloat() * 2f) * p.swayAmp
                val py = h * (p.startYFraction + p.vy * localT + 0.5f * gravity * localT * localT)

                if (py > h + 40f || px < -40f || px > w + 40f) return@forEach

                val rot = p.initialRotation + p.rotationSpeed * localT
                val color = p.color.copy(alpha = fade.coerceIn(0f, 1f))
                val s = p.size

                rotate(degrees = rot, pivot = Offset(px, py)) {
                    when (p.shape) {
                        ConfettiShape.RECT -> drawRoundRect(
                            color = color,
                            topLeft = Offset(px - s * 0.6f, py - s * 0.38f),
                            size = Size(s * 1.2f, s * 0.76f),
                            cornerRadius = CornerRadius(3f, 3f)
                        )
                        ConfettiShape.RIBBON -> drawRoundRect(
                            color = color,
                            topLeft = Offset(px - s * 0.9f, py - s * 0.2f),
                            size = Size(s * 1.8f, s * 0.4f),
                            cornerRadius = CornerRadius(2f, 2f)
                        )
                        ConfettiShape.CIRCLE -> drawCircle(
                            color = color,
                            radius = s * 0.42f,
                            center = Offset(px, py)
                        )
                        ConfettiShape.STAR -> {
                            val r = s * 0.58f
                            val star = Path().apply {
                                moveTo(px, py - r)
                                quadraticTo(px, py, px + r, py)
                                quadraticTo(px, py, px, py + r)
                                quadraticTo(px, py, px - r, py)
                                quadraticTo(px, py, px, py - r)
                                close()
                            }
                            drawPath(star, color = color)
                        }
                    }
                }
            }
        }
    }
}

/**
 * Brief floating score popup (+XP / streak combo) displayed right above the screen on a right answer.
 */
@Composable
fun FloatingScoreBurst(
    triggerKey: Int,
    labelFa: String,
    isCombo: Boolean,
    modifier: Modifier = Modifier
) {
    val anim = remember { Animatable(1f) }
    LaunchedEffect(triggerKey) {
        if (triggerKey > 0) {
            anim.snapTo(0f)
            anim.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 1500, easing = FastOutSlowInEasing)
            )
        }
    }
    if (triggerKey > 0 && anim.value < 1f) {
        val t = anim.value
        val yOffset = (-12f - t * 62f).roundToInt()
        val alpha = when {
            t < 0.2f -> t / 0.2f
            t > 0.65f -> (1f - t) / 0.35f
            else -> 1f
        }.coerceIn(0f, 1f)
        val scale = if (t < 0.25f) 0.7f + (t / 0.25f) * 0.42f else 1.04f

        Surface(
            modifier = modifier
                .offset { IntOffset(0, yOffset) }
                .scale(scale)
                .alpha(alpha),
            shape = RoundedCornerShape(50),
            color = if (isCombo) AdventureOrange else SuccessGreen,
            border = BorderStroke(2.dp, PureWhite),
            shadowElevation = 6.dp
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Icon(
                    imageVector = if (isCombo) Icons.Rounded.LocalFireDepartment else Icons.Rounded.Star,
                    contentDescription = null,
                    tint = GoldenYellow,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = labelFa,
                    style = MaterialTheme.typography.labelLarge,
                    color = PureWhite,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

/**
 * Rich, expressive feedback card rendered across ALL lessons, quizzes, exams, and word games.
 * Shows varied Yoozi praise + combo bonuses on correct answers, and warm constructive correction
 * (correct answer + explanation + subject study tip) on incorrect answers.
 */
@Composable
fun YooziFeedbackCard(
    visible: Boolean,
    isCorrect: Boolean,
    feedback: YooziFeedbackContent,
    correctAnswerLabel: String? = null,
    explanationFa: String? = null,
    explanationFormula: String? = null,
    retryHintFa: String? = null,
    onReplayVoice: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val avatarScale by animateFloatAsState(
        targetValue = if (visible && isCorrect) 1.08f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "yoozi_fb_scale"
    )

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(220)) +
            scaleIn(
                initialScale = 0.90f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMediumLow
                )
            ) +
            expandVertically(tween(240)),
        exit = fadeOut(tween(150)),
        modifier = modifier
    ) {
        val bgBrush = if (isCorrect) {
            Brush.linearGradient(
                listOf(SuccessGreenSoft, Color(0xFFE8FFF2))
            )
        } else {
            Brush.linearGradient(
                listOf(GoldenSoft, AdventureOrangeSoft.copy(alpha = 0.85f))
            )
        }
        val borderColor = if (isCorrect) SuccessGreen else AdventureOrange
        val titleColor = if (isCorrect) Color(0xFF1B5E20) else Color(0xFF9A3412)

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = Color.Transparent,
            border = BorderStroke(1.8.dp, borderColor.copy(alpha = 0.78f)),
            shadowElevation = if (isCorrect) 4.dp else 2.dp
        ) {
            Column(
                modifier = Modifier
                    .background(bgBrush)
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .scale(avatarScale)
                            .clip(CircleShape)
                            .background(if (isCorrect) GoldenYellow.copy(alpha = 0.45f) else PureWhite),
                        contentAlignment = Alignment.Center
                    ) {
                        AsyncAssetImage(
                            resId = R.drawable.img_yoozi_icon,
                            contentDescription = if (isCorrect) "یوزی خوشحال" else "یوزی در حال راهنمایی",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(46.dp)
                                .clip(CircleShape)
                        )
                    }
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = if (isCorrect) Icons.Rounded.AutoAwesome else Icons.Rounded.School,
                                contentDescription = null,
                                tint = borderColor,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = feedback.headlineFa.toPersianDigits(),
                                style = MaterialTheme.typography.titleSmall,
                                color = titleColor,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        if (isCorrect) {
                            Text(
                                text = feedback.subtitleFa.toPersianDigits(),
                                style = MaterialTheme.typography.bodySmall,
                                color = DeepBlue.copy(alpha = 0.85f),
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                    if (onReplayVoice != null) {
                        IconButton(
                            onClick = onReplayVoice,
                            modifier = Modifier.testTag("yoozi_feedback_replay_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.VolumeUp,
                                contentDescription = "پخش دوباره صدای یوزی",
                                tint = borderColor,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                }

                // Reward / combo pills for right answers
                if (isCorrect && (feedback.streakBadgeFa != null || feedback.bonusXp > 0 || feedback.bonusStars > 0)) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        feedback.streakBadgeFa?.let { badge ->
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = AdventureOrange
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.LocalFireDepartment,
                                        contentDescription = null,
                                        tint = GoldenYellow,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = badge.toPersianDigits(),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = PureWhite,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                        if (feedback.bonusXp > 0) {
                            StatBadgePill(
                                icon = Icons.Rounded.Bolt,
                                label = "+${feedback.bonusXp.toPersianDigits()} XP جایزه",
                                tint = Turquoise,
                                backgroundColor = TurquoiseSoft
                            )
                        }
                        if (feedback.bonusStars > 0) {
                            StatBadgePill(
                                icon = Icons.Rounded.Star,
                                label = "+${feedback.bonusStars.toPersianDigits()} ستاره",
                                tint = GoldenDeep,
                                backgroundColor = GoldenSoft
                            )
                        }
                    }
                }

                // Highlight the right answer on wrong attempts
                if (!isCorrect && !correctAnswerLabel.isNullOrBlank()) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        color = PureWhite,
                        border = BorderStroke(1.2.dp, SuccessGreen.copy(alpha = 0.65f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "پاسخ صحیح",
                                tint = SuccessGreen,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = "پاسخ درست:",
                                style = MaterialTheme.typography.labelLarge,
                                color = SuccessGreen,
                                fontWeight = FontWeight.Bold
                            )
                            Box(modifier = Modifier.weight(1f)) {
                                SmartOptionLabel(
                                    text = correctAnswerLabel,
                                    color = DeepBlue,
                                    isBold = true
                                )
                            }
                        }
                    }
                }

                // Explanation text
                if (!explanationFa.isNullOrBlank()) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = PureWhite.copy(alpha = 0.88f)
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = explanationFa.toPersianDigits(),
                                style = MaterialTheme.typography.bodyMedium,
                                color = DeepBlue
                            )
                            if (!explanationFormula.isNullOrBlank()) {
                                MathExpressionCard(
                                    expression = explanationFormula,
                                    backgroundColor = PureWhite,
                                    borderColor = borderColor.copy(alpha = 0.35f)
                                )
                            }
                        }
                    }
                }

                // Constructive corrective tip on wrong answers
                if (!isCorrect) {
                    Row(
                        modifier = Modifier.padding(horizontal = 2.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lightbulb,
                            contentDescription = null,
                            tint = GoldenDeep,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = feedback.subtitleFa.toPersianDigits(),
                            style = MaterialTheme.typography.bodySmall,
                            color = DeepBlue.copy(alpha = 0.9f)
                        )
                    }
                }

                // Optional retry encouragement for in-lesson practice
                if (!retryHintFa.isNullOrBlank()) {
                    Text(
                        text = retryHintFa.toPersianDigits(),
                        style = MaterialTheme.typography.labelMedium,
                        color = titleColor,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Start
                    )
                }
                Spacer(modifier = Modifier.height(0.dp))
            }
        }
    }
}
