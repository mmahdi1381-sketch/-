package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.AdventureOrange
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.Turquoise
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

private data class ButterflySpec(
    val baseX: Float,
    val baseY: Float,
    val ampX: Float,
    val ampY: Float,
    val freqX: Int,
    val freqY: Int,
    val phaseOffset: Float,
    val flapFreq: Int,
    val sizeDp: Float,
    val primaryColor: Color,
    val accentColor: Color,
    val dotColor: Color
)

private data class PetalSpec(
    val startX: Float,
    val startY: Float,
    val speedCycles: Int,
    val swayAmp: Float,
    val swayFreq: Int,
    val phaseOffset: Float,
    val sizeDp: Float,
    val color: Color
)

private data class SparkleSpec(
    val xFrac: Float,
    val yFrac: Float,
    val radiusDp: Float,
    val pulseFreq: Int,
    val phaseOffset: Float,
    val color: Color
)

private val TwoPi = (2.0 * PI).toFloat()

private val YooziCheers = listOf(
    "سلام قهرمان! آماده‌ای؟ ✨",
    "آفرین به پشتکار تو! 🌟",
    "با هم درس‌ها رو کشف کنیم! 🦋",
    "تو فوق‌العاده‌ای! ادامه بده! 💛",
    "یه سفر جذاب تو دهکده! 🚀"
)

/**
 * Decorative full-screen flying butterflies overlay with smooth flapping wings,
 * curved antennae, polka dots, and velocity-aligned flight paths.
 * Uses integer harmonic frequencies so every cycle loops seamlessly forever.
 */
@Composable
fun FlyingButterfliesOverlay(
    modifier: Modifier = Modifier,
    butterflyCount: Int = 6
) {
    val specs = remember(butterflyCount) {
        val all = listOf(
            ButterflySpec(0.18f, 0.14f, 0.14f, 0.06f, 1, 2, 0.0f, 36, 17f, Color(0xFFFFCA28), Color(0xFFFF8F00), PureWhite),
            ButterflySpec(0.78f, 0.22f, 0.16f, 0.07f, 1, 3, 1.3f, 40, 15f, Color(0xFF26C6DA), Color(0xFF00838F), GoldenYellow),
            ButterflySpec(0.32f, 0.42f, 0.22f, 0.09f, 2, 1, 2.7f, 34, 14f, Color(0xFFFF7043), Color(0xFFD84315), Color(0xFFFFF8E1)),
            ButterflySpec(0.72f, 0.56f, 0.18f, 0.08f, 1, 2, 4.1f, 38, 16f, Color(0xFFEC407A), Color(0xFFAD1457), PureWhite),
            ButterflySpec(0.20f, 0.72f, 0.15f, 0.07f, 2, 3, 5.2f, 42, 13f, Color(0xFFAB47BC), Color(0xFF6A1B9A), Color(0xFFFFE082)),
            ButterflySpec(0.82f, 0.80f, 0.12f, 0.05f, 1, 2, 0.9f, 32, 14f, Color(0xFF42A5F5), Color(0xFF1565C0), PureWhite)
        )
        all.take(butterflyCount.coerceIn(1, all.size))
    }

    val infinite = rememberInfiniteTransition(label = "home_butterflies_clock")
    val angle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = TwoPi,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 28000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "butterfly_angle"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        specs.forEach { spec ->
            val t = angle + spec.phaseOffset
            val cx = (spec.baseX + spec.ampX * sin(t * spec.freqX)) * w
            val cy = (spec.baseY + spec.ampY * sin(t * spec.freqY)) * h

            // Derivative to align butterfly heading naturally with flight direction
            val dx = spec.ampX * spec.freqX * cos(t * spec.freqX) * w
            val dy = spec.ampY * spec.freqY * cos(t * spec.freqY) * h
            val headingDeg = (atan2(dy, dx) * 180.0 / PI).toFloat() + 90f

            val flap = 0.24f + 0.76f * abs(cos(angle * spec.flapFreq + spec.phaseOffset))
            val trailT = t - 0.08f
            val tx = (spec.baseX + spec.ampX * sin(trailT * spec.freqX)) * w
            val ty = (spec.baseY + spec.ampY * sin(trailT * spec.freqY)) * h

            // Soft magic dust trail behind butterfly
            drawCircle(
                color = spec.primaryColor.copy(alpha = 0.30f),
                radius = 2.6.dp.toPx(),
                center = Offset(tx, ty)
            )
            drawCircle(
                color = GoldenYellow.copy(alpha = 0.45f),
                radius = 1.6.dp.toPx(),
                center = Offset((cx + tx) / 2f, (cy + ty) / 2f)
            )

            drawAnimatedButterfly(
                center = Offset(cx, cy),
                sizePx = spec.sizeDp.dp.toPx(),
                headingDeg = headingDeg,
                flapScaleX = flap,
                primaryColor = spec.primaryColor,
                accentColor = spec.accentColor,
                dotColor = spec.dotColor
            )
        }
    }
}

private fun DrawScope.drawAnimatedButterfly(
    center: Offset,
    sizePx: Float,
    headingDeg: Float,
    flapScaleX: Float,
    primaryColor: Color,
    accentColor: Color,
    dotColor: Color
) {
    val bodyStroke = Color(0xFF4E342E)
    rotate(degrees = headingDeg, pivot = center) {
        // Upper wings (left & right)
        val upperW = sizePx * 0.78f * flapScaleX
        val upperH = sizePx * 0.62f
        val lowerW = sizePx * 0.54f * flapScaleX
        val lowerH = sizePx * 0.46f

        for (dir in listOf(-1f, 1f)) {
            val upperWing = Path().apply {
                moveTo(center.x, center.y - sizePx * 0.08f)
                cubicTo(
                    center.x + dir * upperW * 0.45f, center.y - upperH * 1.15f,
                    center.x + dir * upperW * 1.32f, center.y - upperH * 0.72f,
                    center.x + dir * upperW * 1.05f, center.y - sizePx * 0.02f
                )
                cubicTo(
                    center.x + dir * upperW * 0.70f, center.y + sizePx * 0.16f,
                    center.x + dir * upperW * 0.25f, center.y + sizePx * 0.12f,
                    center.x, center.y + sizePx * 0.06f
                )
                close()
            }
            drawPath(upperWing, color = primaryColor)
            drawPath(upperWing, color = accentColor.copy(alpha = 0.75f), style = Stroke(width = 1.2.dp.toPx()))

            val lowerWing = Path().apply {
                moveTo(center.x, center.y + sizePx * 0.06f)
                cubicTo(
                    center.x + dir * lowerW * 0.95f, center.y + sizePx * 0.05f,
                    center.x + dir * lowerW * 1.18f, center.y + lowerH * 0.92f,
                    center.x + dir * lowerW * 0.48f, center.y + lowerH * 1.12f
                )
                cubicTo(
                    center.x + dir * lowerW * 0.16f, center.y + lowerH * 0.98f,
                    center.x + dir * lowerW * 0.08f, center.y + sizePx * 0.42f,
                    center.x, center.y + sizePx * 0.20f
                )
                close()
            }
            drawPath(lowerWing, color = accentColor.copy(alpha = 0.90f))
            drawPath(lowerWing, color = bodyStroke.copy(alpha = 0.45f), style = Stroke(width = 1.dp.toPx()))

            // Charming polka dot on upper wing
            if (flapScaleX > 0.35f) {
                drawCircle(
                    color = dotColor.copy(alpha = 0.85f),
                    radius = sizePx * 0.12f * flapScaleX.coerceAtMost(0.95f),
                    center = Offset(center.x + dir * upperW * 0.62f, center.y - upperH * 0.34f)
                )
            }

            // Antenna
            drawLine(
                color = bodyStroke,
                start = Offset(center.x, center.y - sizePx * 0.22f),
                end = Offset(center.x + dir * sizePx * 0.24f, center.y - sizePx * 0.56f),
                strokeWidth = 1.1.dp.toPx(),
                cap = StrokeCap.Round
            )
            drawCircle(
                color = bodyStroke,
                radius = 1.3.dp.toPx(),
                center = Offset(center.x + dir * sizePx * 0.24f, center.y - sizePx * 0.56f)
            )
        }

        // Body
        drawLine(
            color = bodyStroke,
            start = Offset(center.x, center.y - sizePx * 0.24f),
            end = Offset(center.x, center.y + sizePx * 0.42f),
            strokeWidth = 2.6.dp.toPx(),
            cap = StrokeCap.Round
        )
    }
}

private fun DrawScope.drawFourPointStar(
    center: Offset,
    radius: Float,
    color: Color
) {
    val inner = radius * 0.32f
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        quadraticTo(center.x + inner * 0.45f, center.y - inner * 0.45f, center.x + radius, center.y)
        quadraticTo(center.x + inner * 0.45f, center.y + inner * 0.45f, center.x, center.y + radius)
        quadraticTo(center.x - inner * 0.45f, center.y + inner * 0.45f, center.x - radius, center.y)
        quadraticTo(center.x - inner * 0.45f, center.y - inner * 0.45f, center.x, center.y - radius)
        close()
    }
    drawPath(path, color = color)
}

/**
 * Interactive living storybook hero card on the Home screen featuring Yoozi waving in
 * the sunny Panjomestan meadow, slow animated camera drift, falling pink cherry blossoms,
 * twinkling golden stars, flying miniature butterflies, and tap-to-cheer speech bubbles!
 */
@Composable
fun AnimatedYooziHeroCard(
    onOpenMap: () -> Unit,
    modifier: Modifier = Modifier
) {
    var cheerIndex by remember { mutableIntStateOf(0) }
    var tapCount by remember { mutableIntStateOf(0) }

    val bounceScale by animateFloatAsState(
        targetValue = if (tapCount % 2 == 1) 1.035f else 1.0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "hero_bounce"
    )

    val petals = remember {
        listOf(
            PetalSpec(0.10f, 0.05f, 2, 0.04f, 3, 0.1f, 5.5f, Color(0xFFFFB6C1)),
            PetalSpec(0.24f, 0.18f, 3, 0.03f, 2, 1.4f, 4.8f, Color(0xFFFFD1DC)),
            PetalSpec(0.42f, 0.08f, 2, 0.05f, 4, 2.8f, 5.0f, Color(0xFFFFA6C1)),
            PetalSpec(0.62f, 0.25f, 3, 0.04f, 3, 4.0f, 4.5f, Color(0xFFFFD6E0)),
            PetalSpec(0.84f, 0.12f, 2, 0.03f, 2, 5.1f, 5.2f, Color(0xFFFFC1D3)),
            PetalSpec(0.92f, 0.35f, 3, 0.04f, 3, 0.7f, 4.6f, Color(0xFFFFB6C1))
        )
    }

    val sparkles = remember {
        listOf(
            SparkleSpec(0.14f, 0.26f, 6.5f, 5, 0.0f, GoldenYellow),
            SparkleSpec(0.37f, 0.20f, 5.5f, 4, 1.2f, PureWhite),
            SparkleSpec(0.46f, 0.42f, 6.0f, 6, 2.3f, GoldenYellow),
            SparkleSpec(0.68f, 0.24f, 5.0f, 5, 3.5f, PureWhite),
            SparkleSpec(0.80f, 0.62f, 4.5f, 4, 4.8f, Color(0xFFE0F7FA)),
            SparkleSpec(0.60f, 0.78f, 5.0f, 5, 0.6f, PureWhite)
        )
    }

    val heroButterflies = remember {
        listOf(
            ButterflySpec(0.54f, 0.30f, 0.16f, 0.11f, 2, 3, 0.4f, 24, 13f, Color(0xFFFFCA28), Color(0xFFFF8F00), PureWhite),
            ButterflySpec(0.80f, 0.44f, 0.12f, 0.09f, 3, 2, 2.2f, 26, 11.5f, Color(0xFF26C6DA), Color(0xFF00838F), GoldenYellow),
            ButterflySpec(0.36f, 0.62f, 0.14f, 0.08f, 2, 4, 4.1f, 28, 10.5f, Color(0xFFFF7043), Color(0xFFD84315), PureWhite)
        )
    }

    val infinite = rememberInfiniteTransition(label = "hero_scene_clock")
    val phase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = TwoPi,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 18000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "hero_phase"
    )
    val kenBurnsScale by infinite.animateFloat(
        initialValue = 1.0f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 9000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "ken_burns_scale"
    )
    val kenBurnsDriftX by infinite.animateFloat(
        initialValue = -6f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 11000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "ken_burns_drift"
    )
    val bubbleFloatY by infinite.animateFloat(
        initialValue = -2.5f,
        targetValue = 2.5f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bubble_float"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = bounceScale
                scaleY = bounceScale
            },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = DeepBlue),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.6f))
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Animated living storybook illustration area
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9.2f)
                    .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        tapCount++
                        cheerIndex = (cheerIndex + 1) % YooziCheers.size
                    }
                    .testTag("home_animated_yoozi_scene")
            ) {
                // Slow animated Ken Burns background featuring Yoozi in Panjomestan meadow
                AsyncAssetImage(
                    resId = R.drawable.img_yoozi_home_hero_1798282906220,
                    contentDescription = "یوزی متحرک در دهکده سرسبز پنجمستان",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            scaleX = kenBurnsScale
                            scaleY = kenBurnsScale
                            translationX = kenBurnsDriftX
                        }
                )

                // Soft glowing sunbeam aura & falling petals & twinkling stars & flying butterflies
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height

                    // Gentle twinkling stars
                    sparkles.forEach { sp ->
                        val pulse = 0.35f + 0.65f * (0.5f + 0.5f * sin(phase * sp.pulseFreq + sp.phaseOffset))
                        drawFourPointStar(
                            center = Offset(sp.xFrac * w, sp.yFrac * h),
                            radius = sp.radiusDp.dp.toPx() * (0.7f + 0.45f * pulse),
                            color = sp.color.copy(alpha = 0.55f + 0.45f * pulse)
                        )
                    }

                    // Tumbling pink cherry blossom petals
                    petals.forEach { p ->
                        val progress = ((phase / TwoPi) * p.speedCycles + p.startY) % 1f
                        val px = (p.startX + p.swayAmp * sin(phase * p.swayFreq + p.phaseOffset)) * w
                        val py = progress * (h + 24f) - 12f
                        val rot = (phase * 4f + p.phaseOffset) * 57.3f
                        rotate(degrees = rot, pivot = Offset(px, py)) {
                            drawOval(
                                color = p.color.copy(alpha = 0.85f),
                                topLeft = Offset(px - p.sizeDp.dp.toPx(), py - p.sizeDp.dp.toPx() * 0.55f),
                                size = androidx.compose.ui.geometry.Size(
                                    p.sizeDp.dp.toPx() * 2f,
                                    p.sizeDp.dp.toPx() * 1.1f
                                )
                            )
                        }
                    }

                    // Flying animated butterflies across the meadow
                    heroButterflies.forEach { bf ->
                        val t = phase + bf.phaseOffset
                        val bx = (bf.baseX + bf.ampX * sin(t * bf.freqX)) * w
                        val by = (bf.baseY + bf.ampY * sin(t * bf.freqY)) * h
                        val dx = bf.ampX * bf.freqX * cos(t * bf.freqX) * w
                        val dy = bf.ampY * bf.freqY * cos(t * bf.freqY) * h
                        val heading = (atan2(dy, dx) * 180.0 / PI).toFloat() + 90f
                        val flap = 0.22f + 0.78f * abs(cos(phase * bf.flapFreq + bf.phaseOffset))
                        drawAnimatedButterfly(
                            center = Offset(bx, by),
                            sizePx = bf.sizeDp.dp.toPx(),
                            headingDeg = heading,
                            flapScaleX = flap,
                            primaryColor = bf.primaryColor,
                            accentColor = bf.accentColor,
                            dotColor = bf.dotColor
                        )
                    }
                }

                // Bottom soft scrim blending naturally into the greeting dock
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .align(Alignment.BottomCenter)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, DeepBlue.copy(alpha = 0.72f))
                            )
                        )
                )

                // Floating playful speech bubble from Yoozi (tappable to change message!)
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(start = 12.dp, top = 12.dp)
                        .graphicsLayer { translationY = bubbleFloatY },
                    shape = RoundedCornerShape(14.dp),
                    color = PureWhite.copy(alpha = 0.96f),
                    border = BorderStroke(1.dp, PureWhite),
                    shadowElevation = 2.dp
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = AdventureOrange,
                            modifier = Modifier.size(14.dp)
                        )
                        AnimatedContent(
                            targetState = YooziCheers[cheerIndex],
                            transitionSpec = {
                                fadeIn(tween(220)) togetherWith fadeOut(tween(180))
                            },
                            label = "yoozi_cheer_text"
                        ) { cheer ->
                            Text(
                                text = cheer,
                                style = MaterialTheme.typography.labelMedium,
                                color = DeepBlue,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }

                // Subtle village label pill in bottom-start corner
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(start = 12.dp, bottom = 10.dp),
                    shape = RoundedCornerShape(50),
                    color = DeepBlue.copy(alpha = 0.62f),
                    border = BorderStroke(0.8.dp, PureWhite.copy(alpha = 0.35f))
                ) {
                    Text(
                        text = "دهکده آموزشی پنجمستان",
                        style = MaterialTheme.typography.labelSmall,
                        color = GoldenYellow,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            // Crisp greeting & main call-to-action dock below the animated scene
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            listOf(DeepBlue, DeepBlue.copy(alpha = 0.92f), Turquoise.copy(alpha = 0.88f))
                        )
                    )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .align(Alignment.TopCenter)
                        .background(PureWhite.copy(alpha = 0.16f))
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "آماده‌ای امروز چیزهای جدیدی کشف کنی؟",
                            style = MaterialTheme.typography.titleSmall,
                            color = PureWhite,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "روی یوزی بزن تا بهت انرژی بده!",
                            style = MaterialTheme.typography.bodySmall,
                            color = PureWhite.copy(alpha = 0.82f)
                        )
                    }
                    Button(
                        onClick = onOpenMap,
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("home_explore_map_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = GoldenYellow),
                        contentPadding = PaddingValues(horizontal = 14.dp)
                    ) {
                        Text(
                            text = "نقشه دهکده",
                            color = DeepBlue,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = DeepBlue,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

/**
 * Animated circular Yoozi avatar wrapper with gentle breathing tilt and pulsing golden aura ring.
 */
@Composable
fun AnimatedYooziAvatar(
    avatarIndex: Int,
    modifier: Modifier = Modifier,
    sizeDp: Int = 52
) {
    val infinite = rememberInfiniteTransition(label = "yoozi_avatar_anim")
    val sway by infinite.animateFloat(
        initialValue = -4.5f,
        targetValue = 4.5f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "avatar_sway"
    )
    val haloScale by infinite.animateFloat(
        initialValue = 1.0f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "avatar_halo"
    )

    Box(
        modifier = modifier.size((sizeDp + 10).dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size((sizeDp + 4).dp)
                .graphicsLayer {
                    scaleX = haloScale
                    scaleY = haloScale
                }
                .clip(CircleShape)
                .background(GoldenYellow.copy(alpha = 0.28f))
        )
        YooziAvatar(
            avatarIndex = avatarIndex,
            sizeDp = sizeDp,
            modifier = Modifier.graphicsLayer { rotationZ = sway }
        )
    }
}

/**
 * Play button badge with a gentle breathing ripple ring to draw young learners' eyes
 * toward their next recommended lesson.
 */
@Composable
fun PulsingPlayBadge(
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "pulse_play")
    val pulseScale by infinite.animateFloat(
        initialValue = 1.0f,
        targetValue = 1.18f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1300, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "play_ring_scale"
    )
    val pulseAlpha by infinite.animateFloat(
        initialValue = 0.45f,
        targetValue = 0.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1300, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "play_ring_alpha"
    )

    Box(
        modifier = modifier.size(54.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .graphicsLayer {
                    scaleX = pulseScale
                    scaleY = pulseScale
                    alpha = pulseAlpha
                }
                .clip(CircleShape)
                .background(Turquoise)
        )
        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(CircleShape)
                .background(DeepBlue),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.PlayArrow,
                contentDescription = "شروع درس",
                tint = PureWhite
            )
        }
    }
}
