package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.seed.SeedContent
import com.example.ui.components.PanjomestanTopBar
import com.example.ui.components.toPersianDigits
import com.example.ui.theme.AdventureOrange
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.GoldenSoft
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise
import com.example.ui.theme.TurquoiseSoft
import com.example.ui.theme.WarmCream
import com.example.ui.viewmodel.PanjomestanUiState

@Composable
fun ParentDashboardScreen(
    uiState: PanjomestanUiState,
    onBack: () -> Unit,
    onUpdateSettings: (notificationsEnabled: Boolean?, missionReminder: Boolean?, safePrivacy: Boolean?) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    var verified by remember { mutableStateOf(false) }
    var pinInput by remember { mutableStateOf("") }
    var pinError by remember { mutableStateOf(false) }

    val profile = uiState.profile
    val totalLessons = SeedContent.allLessons.size
    val overallProgress = if (totalLessons > 0) uiState.completedLessonIds.size.toFloat() / totalLessons else 0f

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(WarmCream)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp)
                .align(Alignment.TopCenter)
        ) {
            PanjomestanTopBar(title = "پنل والدین", onBackClick = onBack)

            if (!verified) {
                // Parental verification gate
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Card(
                        shape = RoundedCornerShape(26.dp),
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        border = BorderStroke(1.dp, BorderSoft)
                    ) {
                        Column(
                            modifier = Modifier.padding(22.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(Icons.Rounded.Lock, contentDescription = null, tint = DeepBlue, modifier = Modifier.size(44.dp))
                            Text("تأیید هویت والدین", style = MaterialTheme.typography.titleLarge, color = DeepBlue, fontWeight = FontWeight.Bold)
                            Text(
                                text = "برای مشاهده گزارش یادگیری و مدیریت تنظیمات کودک، رمز ۴ رقمی والدین را وارد کنید. (رمز پیش‌فرض نسخه آزمایشی: ۱۲۳۴)",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary,
                                textAlign = TextAlign.Center
                            )
                            OutlinedTextField(
                                value = pinInput,
                                onValueChange = { if (it.length <= 4) pinInput = it; pinError = false },
                                label = { Text("رمز ۴ رقمی") },
                                singleLine = true,
                                visualTransformation = PasswordVisualTransformation(),
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("parent_pin_input"),
                                shape = RoundedCornerShape(14.dp)
                            )
                            if (pinError) {
                                Text("رمز واردشده صحیح نیست (۱۲۳۴)", color = ErrorCoral, style = MaterialTheme.typography.bodySmall)
                            }
                            Button(
                                onClick = {
                                    if (pinInput == profile.parentPin || pinInput == "۱۲۳۴" || pinInput == "1234") {
                                        verified = true
                                    } else {
                                        pinError = true
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("parent_verify_button"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = DeepBlue)
                            ) {
                                Text("ورود به پنل والدین", color = PureWhite, style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Summary Cards
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        ParentMetricCard(
                            title = "زمان یادگیری امروز",
                            value = "${profile.learningMinutesToday.toPersianDigits()} دقیقه",
                            icon = Icons.Rounded.Schedule,
                            bgColor = TurquoiseSoft,
                            modifier = Modifier.weight(1f)
                        )
                        ParentMetricCard(
                            title = "درس‌های تکمیل‌شده",
                            value = "${uiState.completedLessonIds.size.toPersianDigits()} از ${totalLessons.toPersianDigits()}",
                            icon = Icons.Rounded.CheckCircle,
                            bgColor = GoldenSoft,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    // Progress card
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        border = BorderStroke(1.dp, BorderSoft)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("پیشرفت کلی ${profile.displayName}", style = MaterialTheme.typography.titleMedium, color = DeepBlue, fontWeight = FontWeight.Bold)
                            LinearProgressIndicator(
                                progress = { overallProgress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(10.dp)
                                    .clip(RoundedCornerShape(50)),
                                color = Turquoise,
                                trackColor = TurquoiseSoft
                            )
                            Text(
                                text = "سطح فعلی: ${profile.level.toPersianDigits()} • مجموع ستاره‌ها: ${profile.totalStars.toPersianDigits()} • نشان‌های کسب‌شده: ${uiState.earnedBadges.size.toPersianDigits()}",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                        }
                    }

                    // Quiz results
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        border = BorderStroke(1.dp, BorderSoft)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = AdventureOrange)
                                Text("نتایج آزمون‌ها و بازی‌ها", style = MaterialTheme.typography.titleMedium, color = DeepBlue, fontWeight = FontWeight.Bold)
                            }
                            if (uiState.quizAttempts.isEmpty()) {
                                Text("هنوز آزمونی ثبت نشده است.", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            } else {
                                uiState.quizAttempts.take(5).forEach { attempt ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(attempt.modeTitleFa, style = MaterialTheme.typography.bodyMedium, color = DeepBlue)
                                        Text("${attempt.score.toPersianDigits()}/${attempt.total.toPersianDigits()}", style = MaterialTheme.typography.labelLarge, color = SuccessGreen, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }

                    // Parental Controls
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        border = BorderStroke(1.dp, BorderSoft)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.Shield, contentDescription = null, tint = DeepBlue)
                                Text("حریم خصوصی و اعلان‌ها", style = MaterialTheme.typography.titleMedium, color = DeepBlue, fontWeight = FontWeight.Bold)
                            }
                            ParentSwitchRow(
                                title = "نمایش اعلان‌های آموزشی",
                                checked = profile.notificationsEnabled,
                                onCheckedChange = { onUpdateSettings(it, null, null) }
                            )
                            ParentSwitchRow(
                                title = "یادآور مأموریت روزانه",
                                checked = profile.missionReminderEnabled,
                                onCheckedChange = { onUpdateSettings(null, it, null) }
                            )
                            ParentSwitchRow(
                                title = "حالت امن و خصوصی کودک",
                                checked = profile.safePrivacyMode,
                                onCheckedChange = { onUpdateSettings(null, null, it) }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
private fun ParentMetricCard(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    bgColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = bgColor
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Icon(icon, contentDescription = null, tint = DeepBlue)
            Text(value, style = MaterialTheme.typography.titleLarge, color = DeepBlue, fontWeight = FontWeight.Bold)
            Text(title, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
        }
    }
}

@Composable
private fun ParentSwitchRow(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(title, style = MaterialTheme.typography.bodyMedium, color = DeepBlue, modifier = Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
