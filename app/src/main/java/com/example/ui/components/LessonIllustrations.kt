package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ZoomIn
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.domain.model.LessonModel
import com.example.domain.model.SubjectId
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.PureWhite
import kotlin.math.PI
import kotlin.math.sin

@DrawableRes
fun subjectIllustrationRes(subjectId: SubjectId): Int = when (subjectId) {
    SubjectId.MATH -> R.drawable.img_yoozi_lesson_math_1798282394956
    SubjectId.SCIENCE -> R.drawable.img_yoozi_lesson_science_1798282396021
    SubjectId.PERSIAN -> R.drawable.img_yoozi_lesson_persian_1798282397253
    SubjectId.SOCIAL -> R.drawable.img_yoozi_lesson_social_1798282461955
    SubjectId.HEDIEHA -> R.drawable.img_yoozi_lesson_hedieha_1798282460780
    SubjectId.ART -> R.drawable.img_yoozi_lesson_art_1798282460915
}

@DrawableRes
fun lessonIllustrationRes(lesson: LessonModel): Int = LessonCoverRegistry.specFor(lesson).imageRes

@Composable
fun YooziLessonBanner(
    @DrawableRes resId: Int,
    contentDescription: String,
    badgeText: String = "تصویر انیمیشنی با یوزی",
    accentColor: Color = DeepBlue,
    coverSpec: LessonCoverSpec? = null,
    testTag: String = "yoozi_lesson_banner",
    modifier: Modifier = Modifier
) {
    var zoomed by remember { mutableStateOf(false) }

    val effectiveResId = coverSpec?.imageRes ?: resId
    val effectiveAccent = coverSpec?.accentColor ?: accentColor
    val effectiveSecondary = coverSpec?.secondaryColor ?: GoldenYellow
    val effectiveBadge = coverSpec?.badgeFa ?: badgeText
    val effectiveIcon = coverSpec?.icon ?: Icons.Rounded.AutoAwesome
    val phase = coverSpec?.seedPhase ?: 0f

    val infinite = rememberInfiniteTransition(label = "yoozi_cover_anim")
    val animT by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 11000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "cover_cycle"
    )

    val angle = (animT + phase) * (2.0 * PI).toFloat()
    val kenBurnsScale = 1.035f + 0.035f * sin(angle)
    val kenBurnsShiftX = 10f * sin(angle + 0.7f)
    val badgeBobY = -2.5f * sin(angle * 2f)

    val borderBrush = Brush.linearGradient(
        colors = listOf(
            effectiveAccent.copy(alpha = 0.85f),
            effectiveSecondary.copy(alpha = 0.85f),
            effectiveAccent.copy(alpha = 0.65f)
        )
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(16f / 9f)
            .clip(RoundedCornerShape(20.dp))
            .border(width = 2.dp, brush = borderBrush, shape = RoundedCornerShape(20.dp))
            .clickable { zoomed = true }
            .testTag(testTag)
    ) {
        AsyncAssetImage(
            resId = effectiveResId,
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = kenBurnsScale
                    scaleY = kenBurnsScale
                    translationX = kenBurnsShiftX
                }
        )

        if (coverSpec != null) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawLessonMotifOverlay(
                    motif = coverSpec.motif,
                    t = animT,
                    accent = effectiveAccent,
                    secondary = effectiveSecondary,
                    phase = phase
                )
            }
        }

        // Subtle top-corner color wash so each lesson feels distinctly themed
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            effectiveAccent.copy(alpha = 0.14f),
                            Color.Transparent,
                            DeepBlue.copy(alpha = 0.62f)
                        )
                    )
                )
        )

        // Floating topic icon pill in top-start
        if (coverSpec != null) {
            Surface(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(10.dp)
                    .graphicsLayer { translationY = badgeBobY },
                shape = CircleShape,
                color = effectiveAccent.copy(alpha = 0.9f),
                border = BorderStroke(1.5.dp, PureWhite.copy(alpha = 0.75f)),
                shadowElevation = 4.dp
            ) {
                Icon(
                    imageVector = effectiveIcon,
                    contentDescription = effectiveBadge,
                    tint = PureWhite,
                    modifier = Modifier
                        .padding(7.dp)
                        .size(18.dp)
                )
            }
        }

        // Bottom badge & zoom trigger
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(50),
                color = effectiveAccent.copy(alpha = 0.92f),
                border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.6f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = effectiveSecondary,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = effectiveBadge,
                        style = MaterialTheme.typography.labelSmall,
                        color = PureWhite,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Surface(
                shape = CircleShape,
                color = DeepBlue.copy(alpha = 0.68f),
                border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.4f))
            ) {
                Icon(
                    imageVector = Icons.Rounded.ZoomIn,
                    contentDescription = "بزرگ‌نمایی تصویر",
                    tint = PureWhite,
                    modifier = Modifier
                        .padding(6.dp)
                        .size(18.dp)
                )
            }
        }
    }

    if (zoomed) {
        Dialog(
            onDismissRequest = { zoomed = false },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                shape = RoundedCornerShape(22.dp),
                color = PureWhite,
                shadowElevation = 8.dp
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = contentDescription,
                            style = MaterialTheme.typography.titleSmall,
                            color = DeepBlue,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = { zoomed = false },
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(BorderSoft.copy(alpha = 0.5f))
                                .testTag("yoozi_banner_zoom_close")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "بستن بزرگ‌نمایی",
                                tint = DeepBlue
                            )
                        }
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f)
                            .clip(RoundedCornerShape(16.dp))
                    ) {
                        AsyncAssetImage(
                            resId = effectiveResId,
                            contentDescription = contentDescription,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer {
                                    scaleX = kenBurnsScale
                                    scaleY = kenBurnsScale
                                    translationX = kenBurnsShiftX
                                }
                        )
                        if (coverSpec != null) {
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                drawLessonMotifOverlay(
                                    motif = coverSpec.motif,
                                    t = animT,
                                    accent = effectiveAccent,
                                    secondary = effectiveSecondary,
                                    phase = phase
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
