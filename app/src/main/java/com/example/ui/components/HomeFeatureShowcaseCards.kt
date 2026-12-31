package com.example.ui.components

import androidx.annotation.DrawableRes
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
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.DeepBlueDark
import com.example.ui.theme.DeepBlueLight
import com.example.ui.theme.GoldenDeep
import com.example.ui.theme.GoldenSoft
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.LalezarFontFamily
import com.example.ui.theme.PureWhite
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise
import com.example.ui.theme.TurquoiseLight
import com.example.ui.theme.TurquoiseSoft
import com.example.ui.theme.VazirmatnFontFamily
import com.example.ui.theme.WarmCream
import com.example.ui.theme.WarmCreamDark
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private const val TWO_PI_F = (2.0 * PI).toFloat()

private enum class FeatureCardMotion {
    CINEMA,
    WORKSHEETS,
    GAMES
}

/**
 * Three signature animated illustrated cards featuring Yoozi for the Panjomestan Home screen:
 * 1) سینمای آموزشی (Educational Cinema)
 * 2) کاربرگ‌های آموزشی (Educational Worksheets)
 * 3) بازی‌های آموزشی (Educational Games)
 */
@Composable
fun HomeFeatureShowcaseSection(
    onOpenCinema: () -> Unit,
    onOpenWorksheets: () -> Unit,
    onOpenGames: () -> Unit,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "home_feature_cards_motion")
    val phase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "home_feature_cards_phase"
    )
    val shimmer by infinite.animateFloat(
        initialValue = -0.35f,
        targetValue = 1.35f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "home_feature_cards_shimmer"
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SectionHeader(title = "ماجراجویی‌های یوزی")

        // 1. Educational Cinema Card (Navy + Golden Projector Beam + Turquoise accents)
        AnimatedYooziFeatureCard(
            title = "سینمای آموزشی",
            subtitle = "یادگیری با تماشای ماجراها",
            ctaLabel = "تماشای ماجرا",
            icon = Icons.Rounded.PlayCircle,
            illustrationRes = R.drawable.img_home_card_cinema_v2_1798711503728,
            illustrationDesc = "یوزی با پاپ‌کورن کنار پرده سینمای آموزشی با سیاره، کتاب، پروژکتور و چراغ‌های طلایی",
            cardBrush = Brush.horizontalGradient(
                colors = listOf(DeepBlueDark, DeepBlue, DeepBlueLight)
            ),
            borderColor = TurquoiseLight.copy(alpha = 0.42f),
            titleColor = PureWhite,
            subtitleColor = WarmCream.copy(alpha = 0.88f),
            badgeBg = GoldenYellow.copy(alpha = 0.2f),
            badgeTint = GoldenYellow,
            ctaBg = GoldenYellow,
            ctaContentColor = DeepBlueDark,
            artFrameBg = DeepBlueDark,
            artFrameBorder = GoldenYellow.copy(alpha = 0.52f),
            motion = FeatureCardMotion.CINEMA,
            phase = phase,
            shimmer = shimmer,
            testTag = "home_feature_card_cinema",
            onClick = onOpenCinema
        )

        // 2. Educational Worksheets Card (Warm Cream + Turquoise + Golden Pencil glow)
        AnimatedYooziFeatureCard(
            title = "کاربرگ‌های آموزشی",
            subtitle = "تمرین کن و بدرخش",
            ctaLabel = "شروع تمرین",
            icon = Icons.Rounded.Description,
            illustrationRes = R.drawable.img_home_card_worksheets_1798711248013,
            illustrationDesc = "یوزی در حال نوشتن و حل تمرین با دفتر و مداد",
            cardBrush = Brush.horizontalGradient(
                colors = listOf(PureWhite, WarmCream, WarmCreamDark.copy(alpha = 0.72f))
            ),
            borderColor = BorderSoft,
            titleColor = DeepBlue,
            subtitleColor = TextSecondary,
            badgeBg = TurquoiseSoft,
            badgeTint = Turquoise,
            ctaBg = Turquoise,
            ctaContentColor = PureWhite,
            artFrameBg = PureWhite,
            artFrameBorder = Turquoise.copy(alpha = 0.42f),
            motion = FeatureCardMotion.WORKSHEETS,
            phase = phase,
            shimmer = shimmer,
            testTag = "home_feature_card_worksheets",
            onClick = onOpenWorksheets
        )

        // 3. Educational Games Card (Turquoise + DeepBlue + Glowing Golden Stars)
        AnimatedYooziFeatureCard(
            title = "بازی‌های آموزشی",
            subtitle = "یاد بگیر و بازی کن",
            ctaLabel = "شروع بازی",
            icon = Icons.Rounded.SportsEsports,
            illustrationRes = R.drawable.img_home_card_games_1798711248114,
            illustrationDesc = "یوزی در حال بازی با ستاره‌ها و پازل‌های سرگرم‌کننده",
            cardBrush = Brush.horizontalGradient(
                colors = listOf(Color(0xFF129A94), Turquoise, DeepBlueLight)
            ),
            borderColor = GoldenYellow.copy(alpha = 0.42f),
            titleColor = PureWhite,
            subtitleColor = PureWhite.copy(alpha = 0.9f),
            badgeBg = PureWhite.copy(alpha = 0.2f),
            badgeTint = GoldenYellow,
            ctaBg = GoldenSoft,
            ctaContentColor = DeepBlueDark,
            artFrameBg = WarmCream,
            artFrameBorder = GoldenYellow.copy(alpha = 0.65f),
            motion = FeatureCardMotion.GAMES,
            phase = phase,
            shimmer = shimmer,
            testTag = "home_feature_card_games",
            onClick = onOpenGames
        )
    }
}

@Composable
private fun AnimatedYooziFeatureCard(
    title: String,
    subtitle: String,
    ctaLabel: String,
    icon: ImageVector,
    @DrawableRes illustrationRes: Int,
    illustrationDesc: String,
    cardBrush: Brush,
    borderColor: Color,
    titleColor: Color,
    subtitleColor: Color,
    badgeBg: Color,
    badgeTint: Color,
    ctaBg: Color,
    ctaContentColor: Color,
    artFrameBg: Color,
    artFrameBorder: Color,
    motion: FeatureCardMotion,
    phase: Float,
    shimmer: Float,
    testTag: String,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val pressScale by animateFloatAsState(
        targetValue = if (isPressed) 0.972f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "card_press_scale_$testTag"
    )

    val phaseOffset = when (motion) {
        FeatureCardMotion.CINEMA -> 0f
        FeatureCardMotion.WORKSHEETS -> 0.34f
        FeatureCardMotion.GAMES -> 0.67f
    }
    val localAngle = (phase + phaseOffset) * TWO_PI_F
    val wave = sin(localAngle)
    val cosWave = cos(localAngle)

    val yooziTranslateY = when (motion) {
        FeatureCardMotion.CINEMA -> wave * 3.0f
        FeatureCardMotion.WORKSHEETS -> wave * 2.2f
        FeatureCardMotion.GAMES -> wave * 4.2f - 1.0f
    }
    val yooziScale = when (motion) {
        FeatureCardMotion.CINEMA -> 1.02f + cosWave * 0.025f
        FeatureCardMotion.WORKSHEETS -> 1.01f + wave * 0.018f
        FeatureCardMotion.GAMES -> 1.03f + cosWave * 0.032f
    }
    val yooziRotation = when (motion) {
        FeatureCardMotion.CINEMA -> cosWave * 1.1f
        FeatureCardMotion.WORKSHEETS -> wave * 1.6f
        FeatureCardMotion.GAMES -> cosWave * 2.0f
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = pressScale
                scaleY = pressScale
            }
            .clip(RoundedCornerShape(26.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(color = GoldenYellow.copy(alpha = 0.32f)),
                onClick = onClick
            )
            .testTag(testTag),
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        border = BorderStroke(1.2.dp, borderColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(cardBrush)
        ) {
            // Subtle live atmospheric graphic overlay (light rays, floating stars, glows)
            Canvas(modifier = Modifier.matchParentSize()) {
                when (motion) {
                    FeatureCardMotion.CINEMA -> drawCinemaDecor(phase, shimmer)
                    FeatureCardMotion.WORKSHEETS -> drawWorksheetsDecor(phase, shimmer)
                    FeatureCardMotion.GAMES -> drawGamesDecor(phase)
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 13.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Text & CTA side (appears on the RIGHT in RTL Persian layout)
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .background(badgeBg),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = null,
                                tint = badgeTint,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = LalezarFontFamily,
                                fontSize = 20.sp,
                                lineHeight = 27.sp
                            ),
                            color = titleColor,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontFamily = VazirmatnFontFamily,
                            fontSize = 13.sp,
                            lineHeight = 20.sp,
                            fontWeight = FontWeight.Medium
                        ),
                        color = subtitleColor,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    Surface(
                        shape = RoundedCornerShape(50),
                        color = ctaBg,
                        shadowElevation = 1.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Text(
                                text = ctaLabel,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontFamily = VazirmatnFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                ),
                                color = ctaContentColor
                            )
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = ctaContentColor,
                                modifier = Modifier
                                    .size(14.dp)
                                    .graphicsLayer {
                                        translationX = wave * -2.2f
                                    }
                            )
                        }
                    }
                }

                // Animated Yoozi custom illustration showcase frame (LEFT side in RTL)
                Surface(
                    modifier = Modifier
                        .width(134.dp)
                        .aspectRatio(4f / 3f)
                        .graphicsLayer {
                            translationY = yooziTranslateY
                            rotationZ = yooziRotation
                        },
                    shape = RoundedCornerShape(20.dp),
                    color = artFrameBg,
                    border = BorderStroke(1.8.dp, artFrameBorder),
                    shadowElevation = 3.dp
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        AsyncAssetImage(
                            resId = illustrationRes,
                            contentDescription = illustrationDesc,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer {
                                    scaleX = yooziScale
                                    scaleY = yooziScale
                                }
                        )

                        // Soft animated glint & thematic corner sparkle on top of artwork
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val glintAlpha = 0.28f + 0.52f * ((sin(localAngle * 2f) + 1f) * 0.5f)
                            when (motion) {
                                FeatureCardMotion.CINEMA -> {
                                    // Gentle golden marquee sparkle & warm glowing book-beam halo
                                    drawFourPointStar(
                                        center = Offset(size.width * 0.44f, size.height * 0.24f),
                                        outerRadius = 5.5.dp.toPx() * (0.85f + 0.25f * glintAlpha),
                                        color = GoldenYellow.copy(alpha = glintAlpha)
                                    )
                                    drawCircle(
                                        brush = Brush.radialGradient(
                                            colors = listOf(
                                                GoldenYellow.copy(alpha = 0.26f * glintAlpha),
                                                Color.Transparent
                                            ),
                                            center = Offset(size.width * 0.43f, size.height * 0.56f),
                                            radius = 22.dp.toPx()
                                        ),
                                        radius = 22.dp.toPx(),
                                        center = Offset(size.width * 0.43f, size.height * 0.56f)
                                    )
                                }

                                FeatureCardMotion.WORKSHEETS -> {
                                    // Warm golden lightbulb halo pulse
                                    drawCircle(
                                        brush = Brush.radialGradient(
                                            colors = listOf(
                                                GoldenYellow.copy(alpha = 0.34f * glintAlpha),
                                                Color.Transparent
                                            ),
                                            center = Offset(size.width * 0.78f, size.height * 0.22f),
                                            radius = 22.dp.toPx()
                                        ),
                                        radius = 22.dp.toPx(),
                                        center = Offset(size.width * 0.78f, size.height * 0.22f)
                                    )
                                    drawFourPointStar(
                                        center = Offset(size.width * 0.17f, size.height * 0.24f),
                                        outerRadius = 5.5.dp.toPx() * (0.8f + 0.3f * glintAlpha),
                                        color = Turquoise.copy(alpha = 0.75f * glintAlpha)
                                    )
                                }

                                FeatureCardMotion.GAMES -> {
                                    // Bouncing golden sparkle stars around Yoozi
                                    drawFourPointStar(
                                        center = Offset(size.width * 0.16f, size.height * 0.22f + wave * 4f),
                                        outerRadius = 6.dp.toPx(),
                                        color = GoldenYellow.copy(alpha = glintAlpha)
                                    )
                                    drawFourPointStar(
                                        center = Offset(size.width * 0.87f, size.height * 0.28f - wave * 4f),
                                        outerRadius = 5.dp.toPx(),
                                        color = PureWhite.copy(alpha = 0.85f * glintAlpha)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun DrawScope.drawCinemaDecor(phase: Float, shimmer: Float) {
    // Sweeping soft golden light beam behind text
    val beamX = size.width * shimmer
    drawRect(
        brush = Brush.linearGradient(
            colors = listOf(
                Color.Transparent,
                GoldenYellow.copy(alpha = 0.11f),
                Color.Transparent
            ),
            start = Offset(beamX - 110f, 0f),
            end = Offset(beamX + 110f, size.height)
        )
    )
    // Soft ambient turquoise glow orb
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(TurquoiseLight.copy(alpha = 0.22f), Color.Transparent),
            center = Offset(size.width * 0.14f, size.height * 0.15f),
            radius = size.height * 0.9f
        ),
        radius = size.height * 0.9f,
        center = Offset(size.width * 0.14f, size.height * 0.15f)
    )
    // Subtle twinkling cinema stars
    val a1 = 0.25f + 0.5f * ((sin(phase * TWO_PI_F * 2f) + 1f) * 0.5f)
    val a2 = 0.22f + 0.5f * ((sin(phase * TWO_PI_F * 2f + 2.2f) + 1f) * 0.5f)
    drawFourPointStar(Offset(size.width * 0.72f, size.height * 0.18f), 5.dp.toPx(), GoldenYellow.copy(alpha = a1))
    drawFourPointStar(Offset(size.width * 0.45f, size.height * 0.82f), 4.dp.toPx(), TurquoiseLight.copy(alpha = a2))
}

private fun DrawScope.drawWorksheetsDecor(phase: Float, shimmer: Float) {
    // Gentle warm light sheen
    val sweepX = size.width * shimmer
    drawRect(
        brush = Brush.linearGradient(
            colors = listOf(
                Color.Transparent,
                GoldenYellow.copy(alpha = 0.10f),
                Color.Transparent
            ),
            start = Offset(sweepX - 95f, 0f),
            end = Offset(sweepX + 95f, size.height)
        )
    )
    // Minimal decorative circles in brand palette
    drawCircle(
        color = TurquoiseSoft.copy(alpha = 0.65f),
        radius = size.height * 0.46f,
        center = Offset(size.width * 0.96f, size.height * 0.1f)
    )
    drawCircle(
        color = GoldenSoft.copy(alpha = 0.72f),
        radius = size.height * 0.28f,
        center = Offset(size.width * 0.48f, size.height * 0.94f)
    )
    val drift = sin(phase * TWO_PI_F) * 4.dp.toPx()
    drawFourPointStar(
        center = Offset(size.width * 0.52f, size.height * 0.20f + drift),
        outerRadius = 4.5.dp.toPx(),
        color = GoldenDeep.copy(alpha = 0.45f)
    )
    drawCircle(
        color = Turquoise.copy(alpha = 0.3f),
        radius = 3.dp.toPx(),
        center = Offset(size.width * 0.86f, size.height * 0.82f - drift * 0.7f)
    )
}

private fun DrawScope.drawGamesDecor(phase: Float) {
    // Cheerful radial golden highlight
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(GoldenYellow.copy(alpha = 0.24f), Color.Transparent),
            center = Offset(size.width * 0.85f, size.height * 0.12f),
            radius = size.height * 0.95f
        ),
        radius = size.height * 0.95f,
        center = Offset(size.width * 0.85f, size.height * 0.12f)
    )
    // Floating playful stars & subtle confetti circles
    val bounce1 = sin(phase * TWO_PI_F) * 4.5.dp.toPx()
    val bounce2 = cos(phase * TWO_PI_F * 2f) * 3.dp.toPx()
    drawFourPointStar(
        center = Offset(size.width * 0.46f, size.height * 0.22f + bounce1),
        outerRadius = 5.5.dp.toPx(),
        color = GoldenYellow.copy(alpha = 0.85f)
    )
    drawFourPointStar(
        center = Offset(size.width * 0.76f, size.height * 0.82f - bounce2),
        outerRadius = 4.dp.toPx(),
        color = PureWhite.copy(alpha = 0.72f)
    )
    drawCircle(
        color = GoldenYellow.copy(alpha = 0.55f),
        radius = 3.2.dp.toPx(),
        center = Offset(size.width * 0.55f, size.height * 0.76f + bounce2)
    )
    drawCircle(
        color = PureWhite.copy(alpha = 0.45f),
        radius = 2.6.dp.toPx(),
        center = Offset(size.width * 0.91f, size.height * 0.28f + bounce1 * 0.6f)
    )
    // Subtle decorative curved arc
    drawArc(
        color = PureWhite.copy(alpha = 0.14f),
        startAngle = 20f,
        sweepAngle = 110f,
        useCenter = false,
        topLeft = Offset(size.width * 0.56f, -size.height * 0.35f),
        size = androidx.compose.ui.geometry.Size(size.width * 0.55f, size.height * 1.2f),
        style = Stroke(width = 2.2.dp.toPx(), cap = StrokeCap.Round)
    )
}

private fun DrawScope.drawFourPointStar(
    center: Offset,
    outerRadius: Float,
    color: Color
) {
    val innerRadius = outerRadius * 0.36f
    val path = Path()
    for (i in 0 until 8) {
        val r = if (i % 2 == 0) outerRadius else innerRadius
        val angle = (i * PI / 4.0).toFloat()
        val x = center.x + cos(angle) * r
        val y = center.y + sin(angle) * r
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    drawPath(path = path, color = color)
}
