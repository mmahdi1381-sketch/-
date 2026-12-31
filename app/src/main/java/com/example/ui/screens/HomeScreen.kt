package com.example.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.LocalLibrary
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.TaskAlt
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.audio.LocalYooziVoice
import com.example.data.seed.SeedContent
import com.example.domain.model.LessonModel
import com.example.domain.model.SubjectId
import com.example.ui.components.AnimatedYooziAvatar
import com.example.ui.components.AnimatedYooziHeroCard
import com.example.ui.components.AsyncAssetImage
import com.example.ui.components.FlyingButterfliesOverlay
import com.example.ui.components.HomeFeatureShowcaseSection
import com.example.ui.components.PulsingPlayBadge
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatBadgePill
import com.example.ui.components.YooziSpeakPill
import com.example.ui.components.lessonIllustrationRes
import com.example.ui.components.subjectIllustrationRes
import com.example.ui.components.subjectStyle
import com.example.ui.components.toPersianDigits
import com.example.ui.theme.AdventureOrange
import com.example.ui.theme.AdventureOrangeSoft
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.DeepBlueDark
import com.example.ui.theme.DeepBlueLight
import com.example.ui.theme.GoldenDeep
import com.example.ui.theme.GoldenSoft
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenSoft
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise
import com.example.ui.theme.TurquoiseLight
import com.example.ui.theme.TurquoiseSoft
import com.example.ui.theme.WarmCream
import com.example.ui.theme.WarmCreamDark
import com.example.ui.viewmodel.PanjomestanUiState
import kotlin.math.roundToInt

private const val XP_PER_LEVEL = 150

@Composable
fun HomeScreen(
    uiState: PanjomestanUiState,
    onOpenSubject: (SubjectId) -> Unit,
    onOpenLesson: (LessonModel) -> Unit,
    onOpenGames: () -> Unit,
    onOpenCinema: () -> Unit = {},
    onOpenWorksheets: () -> Unit = {},
    onOpenLibrary: () -> Unit,
    onOpenNotifications: () -> Unit,
    onOpenMap: () -> Unit,
    modifier: Modifier = Modifier
) {
    val profile = uiState.profile
    val voice = LocalYooziVoice.current
    LaunchedEffect(Unit) {
        voice?.speakWelcomeOnce(profile.displayName)
    }
    val nextLesson = SeedContent.allLessons.firstOrNull { !uiState.completedLessonIds.contains(it.id) }
        ?: SeedContent.allLessons.first()
    val recommendedLessons = SeedContent.allLessons.filter { it.id != nextLesson.id }.take(4)

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(WarmCream, PureWhite.copy(alpha = 0.92f), WarmCream)
                )
            )
    ) {
        // Subtle ambient decorative color glows (pure non-interactive background depth)
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(TurquoiseSoft.copy(alpha = 0.55f), Color.Transparent),
                    center = Offset(size.width * 0.1f, size.height * 0.08f),
                    radius = size.width * 0.58f
                ),
                center = Offset(size.width * 0.1f, size.height * 0.08f),
                radius = size.width * 0.58f
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(GoldenSoft.copy(alpha = 0.5f), Color.Transparent),
                    center = Offset(size.width * 0.92f, size.height * 0.36f),
                    radius = size.width * 0.52f
                ),
                center = Offset(size.width * 0.92f, size.height * 0.36f),
                radius = size.width * 0.52f
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp)
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // 1. Sleek Top Header Bar
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = PureWhite.copy(alpha = 0.92f),
                    border = BorderStroke(1.dp, BorderSoft.copy(alpha = 0.85f)),
                    shadowElevation = 2.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 10.dp, end = 8.dp, top = 8.dp, bottom = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            AnimatedYooziAvatar(avatarIndex = profile.avatarIndex, sizeDp = 42)
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Text(
                                    text = "سلام ${profile.displayName}!",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = DeepBlue,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${profile.role.titleFa} • ${profile.grade}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            YooziSpeakPill(
                                label = "معرفی دهکده",
                                onClick = { voice?.speakWelcome(profile.displayName) },
                                isAccent = true,
                                compact = true,
                                testTag = "home_yoozi_voice_button"
                            )
                            Box(contentAlignment = Alignment.Center) {
                                Surface(
                                    shape = CircleShape,
                                    color = WarmCream,
                                    border = BorderStroke(1.dp, BorderSoft)
                                ) {
                                    IconButton(
                                        onClick = onOpenNotifications,
                                        modifier = Modifier.testTag("home_notifications_button")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Notifications,
                                            contentDescription = "اعلان‌ها",
                                            tint = DeepBlue,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                }
                                if (uiState.unreadNotificationsCount > 0) {
                                    Surface(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .offset(x = (-1).dp, y = 1.dp)
                                            .size(19.dp),
                                        shape = CircleShape,
                                        color = AdventureOrange,
                                        border = BorderStroke(1.5.dp, PureWhite)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = uiState.unreadNotificationsCount.toPersianDigits(),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = PureWhite,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 2. Living Animated Storybook Hero with Yoozi, Petals, Sparkles & Butterflies
            item {
                AnimatedYooziHeroCard(onOpenMap = onOpenMap)
            }

            // 3. Signature Level, XP Ring, Stars & Streak Dashboard Card
            item {
                HomeStatsOverviewCard(
                    level = profile.level,
                    xpInLevel = profile.xpInCurrentLevel,
                    progress = profile.levelProgress,
                    totalStars = profile.totalStars,
                    streakDays = profile.streakDays,
                    dailyXpToday = profile.dailyXpToday,
                    dailyStreakGoalXp = profile.dailyStreakGoalXp,
                    dailyStreakAchievedToday = profile.dailyStreakAchievedToday
                )
            }

            // 3.5. Signature Animated Yoozi Feature Cards (Cinema, Worksheets, Games)
            item {
                HomeFeatureShowcaseSection(
                    onOpenCinema = onOpenCinema,
                    onOpenWorksheets = onOpenWorksheets,
                    onOpenGames = onOpenGames
                )
            }

            // 4. Daily Mission Spotlight Card
            item {
                val mission = uiState.dailyMission
                val rawProgress = (mission.currentCount.toFloat() / mission.targetCount.toFloat()).coerceIn(0f, 1f)
                val animatedProgress by animateFloatAsState(
                    targetValue = rawProgress,
                    animationSpec = tween(durationMillis = 550, easing = FastOutSlowInEasing),
                    label = "daily_mission_progress"
                )
                val isMissionDone = mission.currentCount >= mission.targetCount
                val percentText = "${(rawProgress * 100f).roundToInt().toPersianDigits()}٪"

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, if (isMissionDone) SuccessGreen.copy(alpha = 0.45f) else BorderSoft),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(IntrinsicSize.Min)
                    ) {
                        // Subtle colored side indicator bar
                        Box(
                            modifier = Modifier
                                .width(5.dp)
                                .fillMaxHeight()
                                .background(
                                    Brush.verticalGradient(
                                        if (isMissionDone) listOf(SuccessGreen, Turquoise)
                                        else listOf(GoldenYellow, AdventureOrange)
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(if (isMissionDone) SuccessGreenSoft else GoldenSoft),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = if (isMissionDone) Icons.Rounded.CheckCircle else Icons.Rounded.TaskAlt,
                                        contentDescription = null,
                                        tint = if (isMissionDone) SuccessGreen else GoldenDeep,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (isMissionDone) "مأموریت امروز تکمیل شد!" else "مأموریت روزانه",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (isMissionDone) SuccessGreen else GoldenDeep,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = mission.titleFa,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = DeepBlue,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                StatBadgePill(
                                    icon = Icons.Rounded.Star,
                                    label = "+${mission.starReward}",
                                    tint = GoldenDeep,
                                    backgroundColor = GoldenSoft
                                )
                            }
                            Text(
                                text = mission.descriptionFa,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                LinearProgressIndicator(
                                    progress = { animatedProgress },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(9.dp)
                                        .clip(RoundedCornerShape(50)),
                                    color = if (isMissionDone) SuccessGreen else Turquoise,
                                    trackColor = if (isMissionDone) SuccessGreenSoft else TurquoiseSoft
                                )
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = if (isMissionDone) SuccessGreenSoft else TurquoiseSoft
                                ) {
                                    Text(
                                        text = "${mission.currentCount.toPersianDigits()}/${mission.targetCount.toPersianDigits()} ($percentText)",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (isMissionDone) SuccessGreen else DeepBlue,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 5. Continue Learning Spotlight Card
            item {
                val style = subjectStyle(nextLesson.subjectId)
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(title = "ادامه یادگیری")
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenLesson(nextLesson) }
                            .testTag("home_continue_lesson_card"),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        border = BorderStroke(1.dp, style.color.copy(alpha = 0.22f)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(PureWhite, PureWhite, style.bgColor.copy(alpha = 0.52f))
                                    )
                                )
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(78.dp)
                                        .clip(RoundedCornerShape(18.dp))
                                        .background(style.bgColor),
                                    contentAlignment = Alignment.Center
                                ) {
                                    AsyncAssetImage(
                                        resId = lessonIllustrationRes(nextLesson),
                                        contentDescription = "تصویر انیمیشنی ${nextLesson.titleFa}",
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = style.bgColor,
                                        border = BorderStroke(0.8.dp, style.color.copy(alpha = 0.25f))
                                    ) {
                                        Text(
                                            text = SeedContent.subjectById(nextLesson.subjectId).titleFa,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = style.color,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                                        )
                                    }
                                    Text(
                                        text = nextLesson.titleFa,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = DeepBlue,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.Schedule,
                                                contentDescription = null,
                                                tint = TextSecondary,
                                                modifier = Modifier.size(14.dp)
                                            )
                                            Text(
                                                text = "${nextLesson.estimatedMinutes.toPersianDigits()} دقیقه",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = TextSecondary
                                            )
                                        }
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.Star,
                                                contentDescription = null,
                                                tint = GoldenDeep,
                                                modifier = Modifier.size(14.dp)
                                            )
                                            Text(
                                                text = "+${nextLesson.starReward.toPersianDigits()} ستاره",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = GoldenDeep,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    PulsingPlayBadge()
                                    Text(
                                        text = "شروع",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = DeepBlue,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 6. Educational Subjects Carousel
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(
                        title = "درس‌های پنجمستان",
                        actionLabel = "همه",
                        onActionClick = { onOpenSubject(SubjectId.MATH) }
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(SeedContent.subjects) { subject ->
                            val style = subjectStyle(subject.id)
                            val doneCount = subject.chapters.flatMap { it.lessons }
                                .count { uiState.completedLessonIds.contains(it.id) }
                            val subjectProgress = if (subject.totalLessons > 0) {
                                (doneCount.toFloat() / subject.totalLessons.toFloat()).coerceIn(0f, 1f)
                            } else 0f
                            val pct = (subjectProgress * 100f).roundToInt()

                            Card(
                                modifier = Modifier
                                    .width(164.dp)
                                    .clickable { onOpenSubject(subject.id) }
                                    .testTag("home_subject_${subject.id.key}"),
                                shape = RoundedCornerShape(22.dp),
                                colors = CardDefaults.cardColors(containerColor = PureWhite),
                                border = BorderStroke(1.dp, BorderSoft),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .aspectRatio(16f / 10f)
                                            .clip(RoundedCornerShape(15.dp))
                                            .background(style.bgColor)
                                    ) {
                                        AsyncAssetImage(
                                            resId = subjectIllustrationRes(subject.id),
                                            contentDescription = "تصویر انیمیشنی ${subject.titleFa} با یوزی",
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier.fillMaxSize()
                                        )
                                        Surface(
                                            modifier = Modifier
                                                .align(Alignment.TopEnd)
                                                .padding(6.dp),
                                            shape = CircleShape,
                                            color = PureWhite.copy(alpha = 0.95f),
                                            shadowElevation = 2.dp
                                        ) {
                                            Icon(
                                                imageVector = style.icon,
                                                contentDescription = null,
                                                tint = style.color,
                                                modifier = Modifier
                                                    .padding(5.dp)
                                                    .size(15.dp)
                                            )
                                        }
                                        if (pct > 0) {
                                            Surface(
                                                modifier = Modifier
                                                    .align(Alignment.BottomStart)
                                                    .padding(6.dp),
                                                shape = RoundedCornerShape(50),
                                                color = if (pct >= 100) SuccessGreen else DeepBlue.copy(alpha = 0.85f)
                                            ) {
                                                Text(
                                                    text = "${pct.toPersianDigits()}٪",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = PureWhite,
                                                    fontWeight = FontWeight.Bold,
                                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                                )
                                            }
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = subject.titleFa,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = DeepBlue,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    LinearProgressIndicator(
                                        progress = { subjectProgress },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(5.dp)
                                            .clip(RoundedCornerShape(50)),
                                        color = if (pct >= 100) SuccessGreen else style.color,
                                        trackColor = style.bgColor
                                    )
                                    Spacer(modifier = Modifier.height(5.dp))
                                    Text(
                                        text = "${doneCount.toPersianDigits()} از ${subject.totalLessons.toPersianDigits()} درس",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TextSecondary
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 7. Quick Access: Games & Library
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(title = "دسترسی سریع")
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        QuickActionTile(
                            title = "بازی‌ها و چالش",
                            subtitle = "آزمون، درست/نادرست و حافظه",
                            icon = Icons.Rounded.SportsEsports,
                            bgColor = AdventureOrangeSoft,
                            accent = AdventureOrange,
                            testTag = "home_quick_games",
                            onClick = onOpenGames,
                            modifier = Modifier.weight(1f)
                        )
                        QuickActionTile(
                            title = "کتابخانه آموزشی",
                            subtitle = "درسنامه، کاربرگ و نمونه سؤال",
                            icon = Icons.Rounded.LocalLibrary,
                            bgColor = TurquoiseSoft,
                            accent = Turquoise,
                            testTag = "home_quick_library",
                            onClick = onOpenLibrary,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // 8. Recommended Lessons (Clean Grouped Card)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(title = "درس‌های پیشنهادی یوزی")
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        border = BorderStroke(1.dp, BorderSoft),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
                    ) {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            recommendedLessons.forEachIndexed { index, lesson ->
                                val style = subjectStyle(lesson.subjectId)
                                val done = uiState.completedLessonIds.contains(lesson.id)
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onOpenLesson(lesson) }
                                        .padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(54.dp)
                                            .clip(RoundedCornerShape(15.dp))
                                            .background(style.bgColor),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        AsyncAssetImage(
                                            resId = lessonIllustrationRes(lesson),
                                            contentDescription = "تصویر انیمیشنی ${lesson.titleFa}",
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier.fillMaxSize()
                                        )
                                        if (done) {
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxSize()
                                                    .background(SuccessGreen.copy(alpha = 0.5f)),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Rounded.CheckCircle,
                                                    contentDescription = "تکمیل شده",
                                                    tint = PureWhite,
                                                    modifier = Modifier.size(24.dp)
                                                )
                                            }
                                        }
                                    }
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.spacedBy(2.dp)
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(7.dp)
                                                    .clip(CircleShape)
                                                    .background(style.color)
                                            )
                                            Text(
                                                text = lesson.titleFa,
                                                style = MaterialTheme.typography.titleSmall,
                                                color = DeepBlue,
                                                fontWeight = FontWeight.Bold,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                        Text(
                                            text = lesson.chapterTitleFa,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = TextSecondary,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                    StatBadgePill(
                                        icon = Icons.Rounded.Star,
                                        label = "+${lesson.starReward}",
                                        tint = GoldenDeep,
                                        backgroundColor = GoldenSoft
                                    )
                                }
                                if (index < recommendedLessons.lastIndex) {
                                    HorizontalDivider(
                                        modifier = Modifier.padding(horizontal = 14.dp),
                                        color = BorderSoft.copy(alpha = 0.65f)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 9. Recent Achievements
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(title = "دستاوردهای اخیر")
                    val badges = if (uiState.earnedBadges.isNotEmpty()) uiState.earnedBadges else SeedContent.achievements.take(2)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(badges) { badge ->
                            val earned = uiState.earnedBadges.any { it.id == badge.id }
                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = PureWhite,
                                border = BorderStroke(
                                    1.dp,
                                    if (earned) GoldenYellow.copy(alpha = 0.9f) else BorderSoft
                                ),
                                shadowElevation = 1.5.dp
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(CircleShape)
                                            .background(
                                                if (earned) {
                                                    Brush.linearGradient(listOf(GoldenSoft, GoldenYellow.copy(alpha = 0.55f)))
                                                } else {
                                                    Brush.linearGradient(listOf(WarmCream, WarmCreamDark))
                                                }
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = if (earned) Icons.Rounded.EmojiEvents else Icons.Rounded.AutoAwesome,
                                            contentDescription = null,
                                            tint = if (earned) GoldenDeep else TextSecondary,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Text(
                                            text = badge.titleFa,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = DeepBlue,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Surface(
                                            shape = RoundedCornerShape(50),
                                            color = if (earned) SuccessGreenSoft else WarmCream
                                        ) {
                                            Text(
                                                text = if (earned) "کسب شده" else "در مسیر فتح",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = if (earned) SuccessGreen else TextSecondary,
                                                fontWeight = FontWeight.SemiBold,
                                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 1.dp)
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

        // Live animated butterflies flying gracefully across the entire Home screen
        // Pure Canvas decoration with no click handler so all touches pass straight through.
        FlyingButterfliesOverlay(
            butterflyCount = 5,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
private fun HomeStatsOverviewCard(
    level: Int,
    xpInLevel: Int,
    progress: Float,
    totalStars: Int,
    streakDays: Int,
    dailyXpToday: Int,
    dailyStreakGoalXp: Int,
    dailyStreakAchievedToday: Boolean,
    modifier: Modifier = Modifier
) {
    val clampedProgress = progress.coerceIn(0f, 1f)
    val animatedProgress by animateFloatAsState(
        targetValue = clampedProgress,
        animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing),
        label = "home_level_ring"
    )
    val remainingXp = (XP_PER_LEVEL - xpInLevel).coerceAtLeast(0)
    val rawDailyProgress = if (dailyStreakGoalXp <= 0) 1f else (dailyXpToday.toFloat() / dailyStreakGoalXp.toFloat()).coerceIn(0f, 1f)
    val animatedDailyProgress by animateFloatAsState(
        targetValue = rawDailyProgress,
        animationSpec = tween(durationMillis = 550, easing = FastOutSlowInEasing),
        label = "home_daily_streak_bar"
    )
    val remainingForStreak = (dailyStreakGoalXp - dailyXpToday).coerceAtLeast(0)

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        border = BorderStroke(1.dp, BorderSoft),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.5.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Deep Navy to Turquoise signature progress header with circular XP ring
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(DeepBlueDark, DeepBlue, DeepBlueLight)
                        )
                    )
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier.size(56.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val strokeWidth = 5.dp.toPx()
                            val inset = strokeWidth / 2f
                            drawArc(
                                color = PureWhite.copy(alpha = 0.2f),
                                startAngle = 0f,
                                sweepAngle = 360f,
                                useCenter = false,
                                topLeft = Offset(inset, inset),
                                size = Size(size.width - strokeWidth, size.height - strokeWidth),
                                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                            )
                            drawArc(
                                brush = Brush.sweepGradient(
                                    colors = listOf(GoldenYellow, TurquoiseLight, GoldenYellow)
                                ),
                                startAngle = -90f,
                                sweepAngle = 360f * animatedProgress,
                                useCenter = false,
                                topLeft = Offset(inset, inset),
                                size = Size(size.width - strokeWidth, size.height - strokeWidth),
                                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                            )
                        }
                        Text(
                            text = level.toPersianDigits(),
                            style = MaterialTheme.typography.titleLarge,
                            color = PureWhite,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Text(
                            text = "سطح ${level.toPersianDigits()} — کاشف دانایی",
                            style = MaterialTheme.typography.titleMedium,
                            color = PureWhite,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${remainingXp.toPersianDigits()} امتیاز تا سطح بعدی باقی مانده",
                            style = MaterialTheme.typography.bodySmall,
                            color = PureWhite.copy(alpha = 0.8f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(50),
                        color = GoldenYellow.copy(alpha = 0.18f),
                        border = BorderStroke(1.dp, GoldenYellow.copy(alpha = 0.5f))
                    ) {
                        Text(
                            text = "${(clampedProgress * 100f).roundToInt().toPersianDigits()}٪",
                            style = MaterialTheme.typography.labelMedium,
                            color = GoldenYellow,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            // Crisp white 3-column metrics strip
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HomeMiniMetric(
                    icon = Icons.Rounded.AutoAwesome,
                    value = "${xpInLevel.toPersianDigits()} XP",
                    label = "امتیاز تجربه",
                    tint = Turquoise,
                    badgeBg = TurquoiseSoft,
                    modifier = Modifier.weight(1f)
                )
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(38.dp)
                        .background(BorderSoft.copy(alpha = 0.75f))
                )
                HomeMiniMetric(
                    icon = Icons.Rounded.Star,
                    value = totalStars.toPersianDigits(),
                    label = "ستاره‌ها",
                    tint = GoldenDeep,
                    badgeBg = GoldenSoft,
                    modifier = Modifier.weight(1f)
                )
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(38.dp)
                        .background(BorderSoft.copy(alpha = 0.75f))
                )
                HomeMiniMetric(
                    icon = Icons.Rounded.LocalFireDepartment,
                    value = "${streakDays.toPersianDigits()} روز",
                    label = "روز متوالی",
                    tint = AdventureOrange,
                    badgeBg = AdventureOrangeSoft,
                    modifier = Modifier.weight(1f)
                )
            }

            // Live daily XP progress strip controlling the streak counter
            HorizontalDivider(
                color = BorderSoft.copy(alpha = 0.7f),
                thickness = 1.dp,
                modifier = Modifier.padding(horizontal = 14.dp)
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        if (dailyStreakAchievedToday) SuccessGreenSoft.copy(alpha = 0.55f)
                        else AdventureOrangeSoft.copy(alpha = 0.42f)
                    )
                    .padding(horizontal = 14.dp, vertical = 11.dp),
                verticalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(
                                if (dailyStreakAchievedToday) SuccessGreen.copy(alpha = 0.16f)
                                else AdventureOrange.copy(alpha = 0.18f)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (dailyStreakAchievedToday) Icons.Rounded.CheckCircle else Icons.Rounded.LocalFireDepartment,
                            contentDescription = if (dailyStreakAchievedToday) "هدف امروز ثبت شد" else "پیشرفت روزشمار",
                            tint = if (dailyStreakAchievedToday) SuccessGreen else AdventureOrange,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Text(
                        text = if (dailyStreakAchievedToday) {
                            "هدف امروز کامل شد! روزشمارت ثبت شد"
                        } else {
                            "امتیاز امروز: ${dailyXpToday.toPersianDigits()} از ${dailyStreakGoalXp.toPersianDigits()}"
                        },
                        style = MaterialTheme.typography.labelLarge,
                        color = DeepBlue,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = PureWhite.copy(alpha = 0.85f),
                        border = BorderStroke(
                            1.dp,
                            if (dailyStreakAchievedToday) SuccessGreen.copy(alpha = 0.35f)
                            else AdventureOrange.copy(alpha = 0.35f)
                        )
                    ) {
                        Text(
                            text = if (dailyStreakAchievedToday) {
                                "${streakDays.toPersianDigits()} روز متوالی"
                            } else {
                                "${remainingForStreak.toPersianDigits()} امتیاز تا +۱ روز"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = if (dailyStreakAchievedToday) SuccessGreen else AdventureOrange,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(50))
                        .background(PureWhite.copy(alpha = 0.85f))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(animatedDailyProgress.coerceIn(0f, 1f))
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(50))
                            .background(
                                if (dailyStreakAchievedToday) {
                                    Brush.horizontalGradient(listOf(Turquoise, SuccessGreen))
                                } else {
                                    Brush.horizontalGradient(listOf(AdventureOrange, GoldenYellow))
                                }
                            )
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeMiniMetric(
    icon: ImageVector,
    value: String,
    label: String,
    tint: Color,
    badgeBg: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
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
                tint = tint,
                modifier = Modifier.size(16.dp)
            )
        }
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            color = DeepBlue,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = TextSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun QuickActionTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    bgColor: Color,
    accent: Color,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.2f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            // Soft corner decorative circle for subtle visual polish
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .align(Alignment.TopEnd)
                    .offset(x = 22.dp, y = (-22).dp)
                    .clip(CircleShape)
                    .background(bgColor.copy(alpha = 0.7f))
            )
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(RoundedCornerShape(15.dp))
                            .background(
                                Brush.linearGradient(
                                    listOf(accent.copy(alpha = 0.9f), accent)
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = title,
                            tint = PureWhite,
                            modifier = Modifier.size(23.dp)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                            .background(bgColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = accent,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = DeepBlue,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
