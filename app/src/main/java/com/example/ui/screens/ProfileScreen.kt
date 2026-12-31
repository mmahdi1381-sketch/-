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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ContactSupport
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.FamilyRestroom
import androidx.compose.material.icons.rounded.LocalLibrary
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.seed.SeedContent
import com.example.ui.components.LevelProgressCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.YooziAvatar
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
import com.example.ui.theme.SuccessGreenSoft
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise
import com.example.ui.theme.TurquoiseSoft
import com.example.ui.theme.WarmCream
import com.example.ui.viewmodel.PanjomestanUiState

@Composable
fun ProfileScreen(
    uiState: PanjomestanUiState,
    onOpenParentDashboard: () -> Unit,
    onOpenTeacherDashboard: () -> Unit,
    onOpenLibrary: () -> Unit,
    onOpenNotifications: () -> Unit,
    onOpenContact: () -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    val profile = uiState.profile
    val totalLessons = SeedContent.allLessons.size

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
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Profile Header Card
            item {
                Card(
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(containerColor = DeepBlue)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        YooziAvatar(avatarIndex = profile.avatarIndex, sizeDp = 72)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = profile.displayName,
                                style = MaterialTheme.typography.headlineMedium,
                                color = PureWhite,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${profile.role.titleFa} • ${profile.grade}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = GoldenYellow
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = PureWhite.copy(alpha = 0.16f)
                            ) {
                                Text(
                                    text = "${uiState.completedLessonIds.size.toPersianDigits()} از ${totalLessons.toPersianDigits()} درس تکمیل شده",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = PureWhite,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }

            item {
                LevelProgressCard(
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

            // Achievements Gallery
            item {
                SectionHeader(title = "گالری نشان‌ها و افتخارات")
                Spacer(modifier = Modifier.height(8.dp))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SeedContent.achievements.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            pair.forEach { badge ->
                                val earned = uiState.earnedBadges.any { it.id == badge.id }
                                Surface(
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(18.dp),
                                    color = if (earned) GoldenSoft else PureWhite,
                                    border = BorderStroke(1.dp, if (earned) GoldenYellow else BorderSoft)
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Box(
                                            modifier = Modifier
                                                .size(38.dp)
                                                .clip(CircleShape)
                                                .background(if (earned) PureWhite else WarmCream),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                imageVector = if (earned) Icons.Rounded.EmojiEvents else Icons.Rounded.AutoAwesome,
                                                contentDescription = null,
                                                tint = if (earned) GoldenDeep else TextSecondary,
                                                modifier = Modifier.size(20.dp)
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(badge.titleFa, style = MaterialTheme.typography.titleSmall, color = DeepBlue, fontWeight = FontWeight.Bold)
                                        Text(badge.descriptionFa, style = MaterialTheme.typography.bodySmall, color = TextSecondary, maxLines = 2)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Dashboards & Quick Menu
            item {
                SectionHeader(title = "بخش‌ها و تنظیمات")
                Spacer(modifier = Modifier.height(8.dp))
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    ProfileMenuRow(
                        title = "پنل والدین",
                        subtitle = "گزارش پیشرفت، زمان مطالعه و کنترل کودک",
                        icon = Icons.Rounded.FamilyRestroom,
                        tint = Turquoise,
                        bgColor = TurquoiseSoft,
                        testTag = "profile_parent_button",
                        onClick = onOpenParentDashboard
                    )
                    ProfileMenuRow(
                        title = "پنل معلم",
                        subtitle = "مدیریت کلاس، تکالیف و گزارش عملکرد",
                        icon = Icons.Rounded.School,
                        tint = DeepBlue,
                        bgColor = Color(0xFFE3ECF7),
                        testTag = "profile_teacher_button",
                        onClick = onOpenTeacherDashboard
                    )
                    ProfileMenuRow(
                        title = "کتابخانه آموزشی",
                        subtitle = "درسنامه‌ها، کاربرگ‌ها و نشان‌شده‌ها",
                        icon = Icons.Rounded.LocalLibrary,
                        tint = AdventureOrange,
                        bgColor = AdventureOrangeSoft,
                        testTag = "profile_library_button",
                        onClick = onOpenLibrary
                    )
                    ProfileMenuRow(
                        title = "اعلان‌ها و پیام‌های یوزی",
                        subtitle = "${uiState.unreadNotificationsCount.toPersianDigits()} پیام خوانده‌نشده",
                        icon = Icons.Rounded.Notifications,
                        tint = GoldenDeep,
                        bgColor = GoldenSoft,
                        testTag = "profile_notifications_button",
                        onClick = onOpenNotifications
                    )
                    ProfileMenuRow(
                        title = "ارتباط با ما",
                        subtitle = "وب‌سایت، کانال شاد و ایتا پنجمستان",
                        icon = Icons.Rounded.ContactSupport,
                        tint = Turquoise,
                        bgColor = TurquoiseSoft,
                        testTag = "profile_contact_button",
                        onClick = onOpenContact
                    )
                    ProfileMenuRow(
                        title = "تنظیمات و حریم خصوصی",
                        subtitle = "ویرایش پروفایل، صدا، فونت و خروج",
                        icon = Icons.Rounded.Settings,
                        tint = SuccessGreen,
                        bgColor = SuccessGreenSoft,
                        testTag = "profile_settings_button",
                        onClick = onOpenSettings
                    )
                }
            }

            // Quiz History
            if (uiState.quizAttempts.isNotEmpty()) {
                item {
                    SectionHeader(title = "تاریخچه آزمون‌ها و بازی‌ها")
                }
                items(uiState.quizAttempts.take(5)) { attempt ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = PureWhite,
                        border = BorderStroke(1.dp, BorderSoft)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(Icons.Rounded.Quiz, contentDescription = null, tint = DeepBlue)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(attempt.modeTitleFa, style = MaterialTheme.typography.titleSmall, color = DeepBlue, fontWeight = FontWeight.Bold)
                                Text("امتیاز: ${attempt.score.toPersianDigits()} از ${attempt.total.toPersianDigits()}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            }
                            Text("+${attempt.starsEarned.toPersianDigits()} ⭐", style = MaterialTheme.typography.labelLarge, color = GoldenDeep, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileMenuRow(
    title: String,
    subtitle: String,
    icon: ImageVector,
    tint: Color,
    bgColor: Color,
    testTag: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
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
                    .size(46.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(bgColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = tint)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, color = DeepBlue, fontWeight = FontWeight.Bold)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
            }
            Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null, tint = TextSecondary)
        }
    }
}
