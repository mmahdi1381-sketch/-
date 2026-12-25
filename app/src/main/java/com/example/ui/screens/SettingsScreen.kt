package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.SupportAgent
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.unit.dp
import com.example.domain.model.UserRole
import com.example.ui.components.OfflineDemoNotice
import com.example.ui.components.PanjomestanTopBar
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.ErrorCoralSoft
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TurquoiseSoft
import com.example.ui.theme.WarmCream
import com.example.ui.viewmodel.PanjomestanUiState

@Composable
fun SettingsScreen(
    uiState: PanjomestanUiState,
    onBack: () -> Unit,
    onUpdateProfile: (name: String, grade: String, avatarIndex: Int) -> Unit,
    onSwitchRole: (UserRole) -> Unit,
    onUpdateSettings: (
        notificationsEnabled: Boolean?,
        missionReminderEnabled: Boolean?,
        soundEnabled: Boolean?,
        largeTextEnabled: Boolean?,
        safePrivacyMode: Boolean?
    ) -> Unit,
    onOpenContact: () -> Unit,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val profile = uiState.profile
    var name by remember(profile.displayName) { mutableStateOf(profile.displayName) }
    var grade by remember(profile.grade) { mutableStateOf(profile.grade) }
    var savedBanner by remember { mutableStateOf(false) }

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
            PanjomestanTopBar(title = "تنظیمات", onBackClick = onBack)
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                OfflineDemoNotice()

                // Edit Profile
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, BorderSoft)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("ویرایش پروفایل", style = MaterialTheme.typography.titleMedium, color = DeepBlue, fontWeight = FontWeight.Bold)
                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it; savedBanner = false },
                            label = { Text("نام یا لقب نمایشی") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp)
                        )
                        OutlinedTextField(
                            value = grade,
                            onValueChange = { grade = it; savedBanner = false },
                            label = { Text("پایه تحصیلی") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp)
                        )
                        Button(
                            onClick = {
                                onUpdateProfile(name.trim(), grade.trim(), profile.avatarIndex)
                                savedBanner = true
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("settings_save_profile_button"),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = DeepBlue)
                        ) {
                            Icon(Icons.Rounded.Save, contentDescription = null, tint = PureWhite)
                            Spacer(modifier = Modifier.padding(horizontal = 4.dp))
                            Text("ذخیره تغییرات", color = PureWhite)
                        }
                        if (savedBanner) {
                            Text("تغییرات با موفقیت ذخیره شد!", color = SuccessGreen, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }

                // Switch Role
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, BorderSoft)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("مدیریت حساب و نقش کاربری", style = MaterialTheme.typography.titleMedium, color = DeepBlue, fontWeight = FontWeight.Bold)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            UserRole.entries.forEach { role ->
                                val selected = role == profile.role
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .clickable { onSwitchRole(role) },
                                    color = if (selected) DeepBlue else WarmCream,
                                    border = BorderStroke(1.dp, if (selected) DeepBlue else BorderSoft)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            role.titleFa,
                                            color = if (selected) PureWhite else DeepBlue,
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Preferences
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, BorderSoft)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("اعلان‌ها، صدا و دسترس‌پذیری", style = MaterialTheme.typography.titleMedium, color = DeepBlue, fontWeight = FontWeight.Bold)
                        SettingsSwitchItem("دریافت اعلان‌های برنامه", profile.notificationsEnabled) {
                            onUpdateSettings(it, null, null, null, null)
                        }
                        SettingsSwitchItem("یادآور مأموریت روزانه", profile.missionReminderEnabled) {
                            onUpdateSettings(null, it, null, null, null)
                        }
                        SettingsSwitchItem("موسیقی متن و جلوه‌های صوتی", profile.soundEnabled) {
                            onUpdateSettings(null, null, it, null, null)
                        }
                        SettingsSwitchItem("متن درشت‌تر (دسترس‌پذیری)", profile.largeTextEnabled) {
                            onUpdateSettings(null, null, null, it, null)
                        }
                        SettingsSwitchItem("حالت حریم خصوصی امن کودک", profile.safePrivacyMode) {
                            onUpdateSettings(null, null, null, null, it)
                        }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.Language, contentDescription = null, tint = DeepBlue)
                            Text("زبان برنامه: فارسی (راست‌به‌چپ RTL)", style = MaterialTheme.typography.bodyMedium, color = DeepBlue)
                        }
                    }
                }

                // Help & About
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = TurquoiseSoft.copy(alpha = 0.6f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Rounded.Info, contentDescription = null, tint = DeepBlue)
                            Text("درباره پنجمستان", style = MaterialTheme.typography.titleSmall, color = DeepBlue, fontWeight = FontWeight.Bold)
                        }
                        Text(
                            "پنجمستان یک دهکده آموزشی تعاملی برای کودکان است تا با راهنمایی یوزی، درس‌ها را مثل یک ماجراجویی شاد یاد بگیرند. نسخه ۱.۰ (آفلاین و آماده اتصال به API).",
                            style = MaterialTheme.typography.bodySmall,
                            color = DeepBlue
                        )
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Rounded.SupportAgent, contentDescription = null, tint = DeepBlue)
                            Text("راهنما و پشتیبانی: از طریق بخش والدین، معلم یا کانال‌های رسمی", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                        Button(
                            onClick = onOpenContact,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("settings_contact_button"),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = DeepBlue)
                        ) {
                            Text("ارتباط با ما (وب‌سایت، شاد و ایتا)", color = PureWhite, style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }

                // Logout
                Button(
                    onClick = onLogout,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("settings_logout_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ErrorCoralSoft)
                ) {
                    Icon(Icons.AutoMirrored.Rounded.Logout, contentDescription = null, tint = ErrorCoral)
                    Spacer(modifier = Modifier.padding(horizontal = 4.dp))
                    Text("خروج از حساب کاربری", color = ErrorCoral, style = MaterialTheme.typography.labelLarge)
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun SettingsSwitchItem(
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
