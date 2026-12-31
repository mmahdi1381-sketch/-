package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import com.example.R
import com.example.domain.model.SubjectId
import com.example.ui.theme.AdventureOrange
import com.example.ui.theme.AdventureOrangeSoft
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.GoldenDeep
import com.example.ui.theme.GoldenSoft
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SubjectArtBg
import com.example.ui.theme.SubjectArtColor
import com.example.ui.theme.SubjectHediehaBg
import com.example.ui.theme.SubjectHediehaColor
import com.example.ui.theme.SubjectMathBg
import com.example.ui.theme.SubjectMathColor
import com.example.ui.theme.SubjectPersianBg
import com.example.ui.theme.SubjectPersianColor
import com.example.ui.theme.SubjectScienceBg
import com.example.ui.theme.SubjectScienceColor
import com.example.ui.theme.SubjectSocialBg
import com.example.ui.theme.SubjectSocialColor
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise
import com.example.ui.theme.TurquoiseSoft
import com.example.ui.viewmodel.CelebrationState

fun Int.toPersianDigits(): String = toString().toPersianDigits()

fun String.toPersianDigits(): String {
    val map = charArrayOf('۰', '۱', '۲', '۳', '۴', '۵', '۶', '۷', '۸', '۹')
    return buildString(length) {
        for (ch in this@toPersianDigits) {
            if (ch in '0'..'9') append(map[ch - '0']) else append(ch)
        }
    }
}

data class SubjectStyle(
    val color: Color,
    val bgColor: Color,
    val icon: ImageVector
)

fun subjectStyle(id: SubjectId): SubjectStyle = when (id) {
    SubjectId.MATH -> SubjectStyle(SubjectMathColor, SubjectMathBg, Icons.Rounded.Calculate)
    SubjectId.SCIENCE -> SubjectStyle(SubjectScienceColor, SubjectScienceBg, Icons.Rounded.Science)
    SubjectId.PERSIAN -> SubjectStyle(SubjectPersianColor, SubjectPersianBg, Icons.AutoMirrored.Rounded.MenuBook)
    SubjectId.SOCIAL -> SubjectStyle(SubjectSocialColor, SubjectSocialBg, Icons.Rounded.Explore)
    SubjectId.HEDIEHA -> SubjectStyle(SubjectHediehaColor, SubjectHediehaBg, Icons.Rounded.AutoAwesome)
    SubjectId.ART -> SubjectStyle(SubjectArtColor, SubjectArtBg, Icons.Rounded.Brush)
}

fun avatarBackground(index: Int): Color = when (index % 4) {
    0 -> DeepBlue
    1 -> GoldenYellow
    2 -> Turquoise
    else -> AdventureOrange
}

@Composable
fun AsyncAssetImage(
    @DrawableRes resId: Int,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    val previewPainter = if (LocalInspectionMode.current) painterResource(resId) else null
    AsyncImage(
        model = resId,
        contentDescription = contentDescription,
        placeholder = previewPainter,
        error = previewPainter,
        contentScale = contentScale,
        modifier = modifier
    )
}

@Composable
fun YooziAvatar(
    avatarIndex: Int,
    modifier: Modifier = Modifier,
    sizeDp: Int = 52
) {
    Box(
        modifier = modifier
            .size(sizeDp.dp)
            .clip(CircleShape)
            .background(avatarBackground(avatarIndex))
            .padding(2.dp)
            .clip(CircleShape),
        contentAlignment = Alignment.Center
    ) {
        AsyncAssetImage(
            resId = R.drawable.img_yoozi_icon,
            contentDescription = "تصویر یوزی",
            modifier = Modifier.size((sizeDp - 2).dp),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun StatBadgePill(
    icon: ImageVector,
    label: String,
    tint: Color,
    backgroundColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = backgroundColor,
        border = BorderStroke(1.dp, tint.copy(alpha = 0.25f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = label.toPersianDigits(),
                style = MaterialTheme.typography.labelLarge.copy(
                    fontFeatureSettings = "tnum",
                    fontSize = 12.5.sp
                ),
                color = TextPrimary,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    actionLabel: String? = null,
    onActionClick: (() -> Unit)? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = DeepBlue,
            fontWeight = FontWeight.Bold
        )
        if (actionLabel != null && onActionClick != null) {
            Text(
                text = actionLabel,
                style = MaterialTheme.typography.labelLarge,
                color = Turquoise,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .clickable(onClick = onActionClick)
                    .padding(horizontal = 8.dp, vertical = 8.dp)
            )
        }
    }
}

@Composable
fun PanjomestanTopBar(
    title: String,
    onBackClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    trailing: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBackClick != null) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier.testTag("top_bar_back")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "بازگشت",
                    tint = DeepBlue
                )
            }
        } else {
            Spacer(modifier = Modifier.width(8.dp))
        }
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = DeepBlue,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )
        if (trailing != null) trailing()
    }
}

@Composable
fun OfflineDemoNotice(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = TurquoiseSoft.copy(alpha = 0.7f),
        border = BorderStroke(1.dp, Turquoise.copy(alpha = 0.3f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Info,
                contentDescription = null,
                tint = DeepBlue,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = "نسخه آزمایشی آفلاین: اطلاعات به‌صورت محلی روی دستگاه ذخیره می‌شوند.",
                style = MaterialTheme.typography.bodySmall,
                color = DeepBlue
            )
        }
    }
}

@Composable
fun LevelProgressCard(
    level: Int,
    xpInLevel: Int,
    progress: Float,
    totalStars: Int,
    streakDays: Int,
    dailyXpToday: Int = 0,
    dailyStreakGoalXp: Int = 0,
    dailyStreakAchievedToday: Boolean = false,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        border = BorderStroke(1.dp, BorderSoft),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Brush.linearGradient(listOf(DeepBlue, Turquoise))),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = level.toPersianDigits(),
                            style = MaterialTheme.typography.titleMedium,
                            color = PureWhite,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Column {
                        Text(
                            text = "سطح ${level.toPersianDigits()} — کاشف دانایی",
                            style = MaterialTheme.typography.titleSmall,
                            color = DeepBlue,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${xpInLevel.toPersianDigits()} از ۱۵۰ امتیاز تجربه",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    StatBadgePill(
                        icon = Icons.Rounded.Star,
                        label = totalStars.toPersianDigits(),
                        tint = GoldenDeep,
                        backgroundColor = GoldenSoft
                    )
                    StatBadgePill(
                        icon = Icons.Rounded.LocalFireDepartment,
                        label = "${streakDays.toPersianDigits()} روز",
                        tint = AdventureOrange,
                        backgroundColor = AdventureOrangeSoft
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(50)),
                color = Turquoise,
                trackColor = TurquoiseSoft
            )
            if (dailyStreakGoalXp > 0) {
                val dailyProgress = (dailyXpToday.toFloat() / dailyStreakGoalXp.toFloat()).coerceIn(0f, 1f)
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (dailyStreakAchievedToday) {
                            "شعله امروز روشن شد!"
                        } else {
                            "روزشمار امروز: ${dailyXpToday.toPersianDigits()} از ${dailyStreakGoalXp.toPersianDigits()} امتیاز"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = if (dailyStreakAchievedToday) Turquoise else AdventureOrange,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (dailyStreakAchievedToday) {
                            "ثبت شده"
                        } else {
                            "${(dailyStreakGoalXp - dailyXpToday).coerceAtLeast(0).toPersianDigits()} امتیاز مانده"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                LinearProgressIndicator(
                    progress = { dailyProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(50)),
                    color = if (dailyStreakAchievedToday) Turquoise else AdventureOrange,
                    trackColor = AdventureOrangeSoft
                )
            }
        }
    }
}

@Composable
fun EmptyStateView(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AsyncAssetImage(
            resId = R.drawable.img_yoozi_mascot,
            contentDescription = "یوزی",
            modifier = Modifier
                .size(120.dp)
                .clip(RoundedCornerShape(24.dp)),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = DeepBlue,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun CelebrationDialog(
    state: CelebrationState,
    onDismiss: () -> Unit
) {
    val scale by animateFloatAsState(
        targetValue = 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "celebration_scale"
    )
    val confettiKey = remember(state) { state.hashCode().let { if (it == 0) 1 else kotlin.math.abs(it) } }
    Dialog(onDismissRequest = onDismiss) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .scale(scale),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(116.dp)
                            .clip(CircleShape)
                            .background(GoldenSoft),
                        contentAlignment = Alignment.Center
                    ) {
                        AsyncAssetImage(
                            resId = R.drawable.img_yoozi_mascot,
                            contentDescription = "یوزی در حال تشویق",
                            modifier = Modifier
                                .size(108.dp)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = AdventureOrange)
                        Text(
                            text = state.titleFa,
                            style = MaterialTheme.typography.headlineMedium,
                            color = DeepBlue,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = state.messageFa.toPersianDigits(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary,
                        textAlign = TextAlign.Center
                    )
                    if (state.starsEarned > 0 || state.xpEarned > 0 || state.streakIncreased) {
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            if (state.starsEarned > 0) {
                                StatBadgePill(
                                    icon = Icons.Rounded.Star,
                                    label = "+${state.starsEarned.toPersianDigits()} ستاره",
                                    tint = GoldenDeep,
                                    backgroundColor = GoldenSoft
                                )
                            }
                            if (state.xpEarned > 0) {
                                StatBadgePill(
                                    icon = Icons.Rounded.Bolt,
                                    label = "+${state.xpEarned.toPersianDigits()} تجربه",
                                    tint = Turquoise,
                                    backgroundColor = TurquoiseSoft
                                )
                            }
                        }
                        if (state.streakIncreased) {
                            Spacer(modifier = Modifier.height(10.dp))
                            StatBadgePill(
                                icon = Icons.Rounded.LocalFireDepartment,
                                label = "روزشمار +۱ روز! (${state.newStreakDays.toPersianDigits()} روز متوالی)",
                                tint = AdventureOrange,
                                backgroundColor = AdventureOrangeSoft
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    Button(
                        onClick = onDismiss,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("celebration_continue_button"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = DeepBlue),
                        contentPadding = PaddingValues(horizontal = 20.dp)
                    ) {
                        Text(
                            text = "ادامه ماجراجویی!",
                            style = MaterialTheme.typography.labelLarge,
                            color = PureWhite
                        )
                    }
                }
            }
            ConfettiBurstOverlay(
                triggerKey = confettiKey,
                particleCount = 72,
                durationMillis = 2400,
                modifier = Modifier.matchParentSize()
            )
        }
    }
}
