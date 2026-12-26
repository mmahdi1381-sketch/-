package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.LocalLibrary
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.TaskAlt
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.example.ui.components.LevelProgressCard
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
import com.example.ui.theme.GoldenDeep
import com.example.ui.theme.GoldenSoft
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise
import com.example.ui.theme.TurquoiseSoft
import com.example.ui.theme.WarmCream
import com.example.ui.viewmodel.PanjomestanUiState

@Composable
fun HomeScreen(
    uiState: PanjomestanUiState,
    onOpenSubject: (SubjectId) -> Unit,
    onOpenLesson: (LessonModel) -> Unit,
    onOpenGames: () -> Unit,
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
            .background(WarmCream)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp)
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Personalized Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        AnimatedYooziAvatar(avatarIndex = profile.avatarIndex, sizeDp = 44)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "سلام ${profile.displayName}! 👋",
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
                        Box {
                            IconButton(
                                onClick = onOpenNotifications,
                                modifier = Modifier.testTag("home_notifications_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Notifications,
                                    contentDescription = "اعلان‌ها",
                                    tint = DeepBlue
                                )
                            }
                            if (uiState.unreadNotificationsCount > 0) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .offset(x = (-6).dp, y = 6.dp)
                                        .size(18.dp)
                                        .clip(CircleShape)
                                        .background(AdventureOrange),
                                    contentAlignment = Alignment.Center
                                ) {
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

            // Living Animated Storybook Hero with Yoozi, Petals, Sparkles & Butterflies
            item {
                AnimatedYooziHeroCard(onOpenMap = onOpenMap)
            }

            // Level, Stars & Streak Progress Overview
            item {
                LevelProgressCard(
                    level = profile.level,
                    xpInLevel = profile.xpInCurrentLevel,
                    progress = profile.levelProgress,
                    totalStars = profile.totalStars,
                    streakDays = profile.streakDays
                )
            }

            // Daily Mission
            item {
                val mission = uiState.dailyMission
                val progress = (mission.currentCount.toFloat() / mission.targetCount.toFloat()).coerceIn(0f, 1f)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = GoldenSoft),
                    border = BorderStroke(1.dp, GoldenYellow)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.TaskAlt, contentDescription = null, tint = GoldenDeep)
                                Text(
                                    text = mission.titleFa,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = DeepBlue,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            StatBadgePill(
                                icon = Icons.Rounded.Star,
                                label = "+${mission.starReward}",
                                tint = GoldenDeep,
                                backgroundColor = PureWhite
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = mission.descriptionFa,
                            style = MaterialTheme.typography.bodyMedium,
                            color = DeepBlue.copy(alpha = 0.85f)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            LinearProgressIndicator(
                                progress = { progress },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(10.dp)
                                    .clip(RoundedCornerShape(50)),
                                color = AdventureOrange,
                                trackColor = PureWhite
                            )
                            Text(
                                text = "${mission.currentCount.toPersianDigits()}/${mission.targetCount.toPersianDigits()}",
                                style = MaterialTheme.typography.labelMedium,
                                color = DeepBlue,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Continue Learning Card
            item {
                val style = subjectStyle(nextLesson.subjectId)
                SectionHeader(title = "ادامه یادگیری")
                Spacer(modifier = Modifier.height(8.dp))
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenLesson(nextLesson) }
                        .testTag("home_continue_lesson_card"),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, BorderSoft),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(62.dp)
                                .clip(RoundedCornerShape(16.dp))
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
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = SeedContent.subjectById(nextLesson.subjectId).titleFa,
                                style = MaterialTheme.typography.labelMedium,
                                color = style.color,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = nextLesson.titleFa,
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepBlue,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${nextLesson.estimatedMinutes.toPersianDigits()} دقیقه • +${nextLesson.starReward.toPersianDigits()} ستاره",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                        }
                        PulsingPlayBadge()
                    }
                }
            }

            // Educational Subjects
            item {
                SectionHeader(
                    title = "درس‌های پنجمستان",
                    actionLabel = "همه",
                    onActionClick = { onOpenSubject(SubjectId.MATH) }
                )
                Spacer(modifier = Modifier.height(10.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(SeedContent.subjects) { subject ->
                        val style = subjectStyle(subject.id)
                        val doneCount = subject.chapters.flatMap { it.lessons }
                            .count { uiState.completedLessonIds.contains(it.id) }
                        Card(
                            modifier = Modifier
                                .width(158.dp)
                                .clickable { onOpenSubject(subject.id) }
                                .testTag("home_subject_${subject.id.key}"),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = style.bgColor),
                            border = BorderStroke(1.dp, style.color.copy(alpha = 0.25f))
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .aspectRatio(16f / 10f)
                                        .clip(RoundedCornerShape(14.dp))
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
                                        color = PureWhite.copy(alpha = 0.92f)
                                    ) {
                                        Icon(
                                            imageVector = style.icon,
                                            contentDescription = null,
                                            tint = style.color,
                                            modifier = Modifier
                                                .padding(5.dp)
                                                .size(16.dp)
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = subject.titleFa,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = DeepBlue,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${doneCount.toPersianDigits()} از ${subject.totalLessons.toPersianDigits()} درس",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = style.color
                                )
                            }
                        }
                    }
                }
            }

            // Quick Access: Games & Library
            item {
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

            // Recommended Lessons
            item {
                SectionHeader(title = "درس‌های پیشنهادی یوزی")
                Spacer(modifier = Modifier.height(8.dp))
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    recommendedLessons.forEach { lesson ->
                        val style = subjectStyle(lesson.subjectId)
                        val done = uiState.completedLessonIds.contains(lesson.id)
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(18.dp))
                                .clickable { onOpenLesson(lesson) },
                            color = PureWhite,
                            border = BorderStroke(1.dp, BorderSoft)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(52.dp)
                                        .clip(RoundedCornerShape(14.dp))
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
                                                .background(SuccessGreen.copy(alpha = 0.45f)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.CheckCircle,
                                                contentDescription = "تکمیل شده",
                                                tint = PureWhite,
                                                modifier = Modifier.size(22.dp)
                                            )
                                        }
                                    }
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = lesson.titleFa,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = DeepBlue,
                                        fontWeight = FontWeight.Bold
                                    )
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
                        }
                    }
                }
            }

            // Recent Achievements
            item {
                SectionHeader(title = "دستاوردهای اخیر")
                Spacer(modifier = Modifier.height(8.dp))
                val badges = if (uiState.earnedBadges.isNotEmpty()) uiState.earnedBadges else SeedContent.achievements.take(2)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(badges) { badge ->
                        val earned = uiState.earnedBadges.any { it.id == badge.id }
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = if (earned) GoldenSoft else PureWhite,
                            border = BorderStroke(1.dp, if (earned) GoldenYellow else BorderSoft)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = if (earned) Icons.Rounded.EmojiEvents else Icons.Rounded.AutoAwesome,
                                    contentDescription = null,
                                    tint = if (earned) GoldenDeep else TextSecondary
                                )
                                Column {
                                    Text(
                                        text = badge.titleFa,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = DeepBlue,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = if (earned) "کسب شده" else "در مسیر فتح",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TextSecondary
                                    )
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
private fun QuickActionTile(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    bgColor: androidx.compose.ui.graphics.Color,
    accent: androidx.compose.ui.graphics.Color,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.25f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(PureWhite),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = title, tint = accent)
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = DeepBlue,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary,
                maxLines = 2
            )
        }
    }
}
