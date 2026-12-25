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
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.FamilyRestroom
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.seed.SeedContent
import com.example.domain.model.UserRole
import com.example.ui.components.OfflineDemoNotice
import com.example.ui.components.PanjomestanTopBar
import com.example.ui.components.YooziAvatar
import com.example.ui.components.avatarBackground
import com.example.ui.theme.AdventureOrange
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise
import com.example.ui.theme.TurquoiseSoft
import com.example.ui.theme.WarmCream

private enum class AuthStep {
    LOGIN, REGISTER, FORGOT_PASSWORD, OTP_VERIFY, PROFILE_SETUP
}

@Composable
fun AuthScreen(
    onAuthenticated: (name: String, grade: String, role: UserRole, avatarIndex: Int) -> Unit
) {
    var step by remember { mutableStateOf(AuthStep.LOGIN) }
    var selectedRole by remember { mutableStateOf(UserRole.STUDENT) }
    var phoneOrUser by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var displayName by remember { mutableStateOf("") }
    var selectedGrade by remember { mutableStateOf("پایه پنجم") }
    var avatarIndex by remember { mutableIntStateOf(0) }
    var otpCode by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    BackHandler(enabled = step != AuthStep.LOGIN) {
        errorMessage = null
        step = when (step) {
            AuthStep.OTP_VERIFY -> AuthStep.FORGOT_PASSWORD
            else -> AuthStep.LOGIN
        }
    }

    val grades = listOf("پایه چهارم", "پایه پنجم", "پایه ششم")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream)
            .safeDrawingPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 560.dp)
                .align(Alignment.TopCenter)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (step != AuthStep.LOGIN) {
                PanjomestanTopBar(
                    title = when (step) {
                        AuthStep.REGISTER -> "ساخت حساب کاربری"
                        AuthStep.FORGOT_PASSWORD -> "بازیابی رمز عبور"
                        AuthStep.OTP_VERIFY -> "تأیید کد یک‌بارمصرف"
                        AuthStep.PROFILE_SETUP -> "تکمیل پروفایل قهرمان"
                        AuthStep.LOGIN -> ""
                    },
                    onBackClick = {
                        errorMessage = null
                        step = if (step == AuthStep.OTP_VERIFY) AuthStep.FORGOT_PASSWORD else AuthStep.LOGIN
                    }
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            YooziAvatar(avatarIndex = avatarIndex, sizeDp = 88)
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = when (step) {
                    AuthStep.LOGIN -> "ورود به پنجمستان"
                    AuthStep.REGISTER -> "نقش خود را انتخاب کن"
                    AuthStep.FORGOT_PASSWORD -> "نگران نباش، یوزی کمکت می‌کند!"
                    AuthStep.OTP_VERIFY -> "کد آزمایشی ۱۲۳۴ را وارد کن"
                    AuthStep.PROFILE_SETUP -> "بیا با هم آشناتر بشیم!"
                },
                style = MaterialTheme.typography.headlineMedium,
                color = DeepBlue,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "بدون نیاز به جمع‌آوری اطلاعات شخصی غیرضروری کودکان",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(12.dp))
            OfflineDemoNotice()
            Spacer(modifier = Modifier.height(18.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                border = BorderStroke(1.dp, BorderSoft),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    when (step) {
                        AuthStep.LOGIN -> {
                            RolePickerRow(
                                selectedRole = selectedRole,
                                onSelect = { selectedRole = it }
                            )
                            OutlinedTextField(
                                value = phoneOrUser,
                                onValueChange = { phoneOrUser = it; errorMessage = null },
                                label = { Text("نام کاربری یا شماره همراه") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("auth_username_input"),
                                shape = RoundedCornerShape(16.dp),
                                colors = fieldColors()
                            )
                            OutlinedTextField(
                                value = password,
                                onValueChange = { password = it; errorMessage = null },
                                label = { Text("رمز عبور") },
                                singleLine = true,
                                visualTransformation = PasswordVisualTransformation(),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("auth_password_input"),
                                shape = RoundedCornerShape(16.dp),
                                colors = fieldColors()
                            )
                            if (errorMessage != null) {
                                Text(errorMessage!!, color = ErrorCoral, style = MaterialTheme.typography.bodySmall)
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                TextButton(
                                    onClick = { errorMessage = null; step = AuthStep.FORGOT_PASSWORD },
                                    modifier = Modifier.testTag("auth_forgot_button")
                                ) {
                                    Text("رمز عبور را فراموش کرده‌ای؟", color = Turquoise, style = MaterialTheme.typography.labelMedium)
                                }
                            }
                            Button(
                                onClick = {
                                    val resolvedName = phoneOrUser.trim().ifBlank {
                                        when (selectedRole) {
                                            UserRole.STUDENT -> "آرش"
                                            UserRole.PARENT -> "والد گرامی"
                                            UserRole.TEACHER -> "معلم گرامی"
                                        }
                                    }
                                    onAuthenticated(resolvedName, selectedGrade, selectedRole, avatarIndex)
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("auth_login_button"),
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = DeepBlue)
                            ) {
                                Text("ورود به دهکده", style = MaterialTheme.typography.labelLarge, color = PureWhite)
                            }
                            Button(
                                onClick = { errorMessage = null; step = AuthStep.REGISTER },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("auth_go_register_button"),
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = TurquoiseSoft)
                            ) {
                                Text("ثبت‌نام جدید", style = MaterialTheme.typography.labelLarge, color = DeepBlue)
                            }
                        }

                        AuthStep.REGISTER -> {
                            RolePickerCards(
                                selectedRole = selectedRole,
                                onSelect = { selectedRole = it }
                            )
                            OutlinedTextField(
                                value = phoneOrUser,
                                onValueChange = { phoneOrUser = it; errorMessage = null },
                                label = { Text("نام کاربری دلخواه (مستعار برای کودک)") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors = fieldColors()
                            )
                            Button(
                                onClick = {
                                    displayName = phoneOrUser.trim()
                                    step = AuthStep.OTP_VERIFY
                                    errorMessage = null
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("auth_register_continue_button"),
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = AdventureOrange)
                            ) {
                                Text("ادامه و دریافت کد آزمایشی", color = PureWhite, style = MaterialTheme.typography.labelLarge)
                            }
                        }

                        AuthStep.FORGOT_PASSWORD -> {
                            OutlinedTextField(
                                value = phoneOrUser,
                                onValueChange = { phoneOrUser = it; errorMessage = null },
                                label = { Text("شماره همراه والدین یا نام کاربری") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors = fieldColors()
                            )
                            Button(
                                onClick = {
                                    errorMessage = null
                                    step = AuthStep.OTP_VERIFY
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp),
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = DeepBlue)
                            ) {
                                Text("ارسال کد تأیید آزمایشی", color = PureWhite, style = MaterialTheme.typography.labelLarge)
                            }
                        }

                        AuthStep.OTP_VERIFY -> {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = TurquoiseSoft,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(Icons.Rounded.Security, contentDescription = null, tint = DeepBlue)
                                    Text(
                                        text = "برای آزمایش آفلاین از کد ۱۲۳۴ استفاده کنید.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = DeepBlue
                                    )
                                }
                            }
                            OutlinedTextField(
                                value = otpCode,
                                onValueChange = { if (it.length <= 4) otpCode = it; errorMessage = null },
                                label = { Text("کد ۴ رقمی") },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("auth_otp_input"),
                                shape = RoundedCornerShape(16.dp),
                                colors = fieldColors()
                            )
                            if (errorMessage != null) {
                                Text(errorMessage!!, color = ErrorCoral, style = MaterialTheme.typography.bodySmall)
                            }
                            Button(
                                onClick = {
                                    if (otpCode == "1234" || otpCode == "۱۲۳۴") {
                                        errorMessage = null
                                        step = AuthStep.PROFILE_SETUP
                                    } else {
                                        errorMessage = "کد آزمایشی ۱۲۳۴ را وارد کنید."
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("auth_verify_otp_button"),
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = DeepBlue)
                            ) {
                                Text("تأیید کد", color = PureWhite, style = MaterialTheme.typography.labelLarge)
                            }
                        }

                        AuthStep.PROFILE_SETUP -> {
                            OutlinedTextField(
                                value = displayName,
                                onValueChange = { displayName = it },
                                label = { Text("اسم یا لقب دلخواه تو") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("profile_setup_name_input"),
                                shape = RoundedCornerShape(16.dp),
                                colors = fieldColors()
                            )
                            if (selectedRole == UserRole.STUDENT) {
                                Text(
                                    text = "پایه تحصیلی:",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = DeepBlue,
                                    fontWeight = FontWeight.Bold
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    grades.forEach { grade ->
                                        val selected = selectedGrade == grade
                                        Surface(
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(48.dp)
                                                .clip(RoundedCornerShape(14.dp))
                                                .clickable { selectedGrade = grade },
                                            shape = RoundedCornerShape(14.dp),
                                            color = if (selected) DeepBlue else WarmCream,
                                            border = BorderStroke(1.dp, if (selected) DeepBlue else BorderSoft)
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Text(
                                                    text = grade,
                                                    color = if (selected) PureWhite else DeepBlue,
                                                    style = MaterialTheme.typography.labelMedium,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                            Text(
                                text = "رنگ قاب آواتار یوزی:",
                                style = MaterialTheme.typography.titleSmall,
                                color = DeepBlue,
                                fontWeight = FontWeight.Bold
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                SeedContent.avatarLabels.forEachIndexed { idx, label ->
                                    val selected = avatarIndex == idx
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(14.dp))
                                            .clickable { avatarIndex = idx }
                                            .padding(6.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(50.dp)
                                                .clip(CircleShape)
                                                .background(avatarBackground(idx)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            if (selected) {
                                                Icon(
                                                    Icons.Rounded.CheckCircle,
                                                    contentDescription = "انتخاب شده",
                                                    tint = PureWhite
                                                )
                                            }
                                        }
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(label, style = MaterialTheme.typography.labelSmall, color = DeepBlue)
                                    }
                                }
                            }
                            Button(
                                onClick = {
                                    onAuthenticated(
                                        displayName.trim().ifBlank { "قهرمان پنجمستان" },
                                        selectedGrade,
                                        selectedRole,
                                        avatarIndex
                                    )
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("profile_setup_finish_button"),
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = AdventureOrange)
                            ) {
                                Text("شروع یادگیری در پنجمستان!", color = PureWhite, style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(Icons.Rounded.Lock, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(16.dp))
                Text(
                    text = "محیط امن و کودک‌دوست • بدون چت عمومی",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun RolePickerRow(
    selectedRole: UserRole,
    onSelect: (UserRole) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        UserRole.entries.forEach { role ->
            val selected = role == selectedRole
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .clickable { onSelect(role) }
                    .testTag("role_chip_${role.name.lowercase()}"),
                shape = RoundedCornerShape(14.dp),
                color = if (selected) DeepBlue else WarmCream,
                border = BorderStroke(1.dp, if (selected) DeepBlue else BorderSoft)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = role.titleFa,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (selected) PureWhite else DeepBlue,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun RolePickerCards(
    selectedRole: UserRole,
    onSelect: (UserRole) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        UserRole.entries.forEach { role ->
            val selected = role == selectedRole
            val icon = when (role) {
                UserRole.STUDENT -> Icons.Rounded.Person
                UserRole.PARENT -> Icons.Rounded.FamilyRestroom
                UserRole.TEACHER -> Icons.Rounded.School
            }
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onSelect(role) },
                shape = RoundedCornerShape(16.dp),
                color = if (selected) TurquoiseSoft else WarmCream,
                border = BorderStroke(if (selected) 2.dp else 1.dp, if (selected) Turquoise else BorderSoft)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(if (selected) DeepBlue else GoldenYellow.copy(alpha = 0.4f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(icon, contentDescription = null, tint = if (selected) PureWhite else DeepBlue)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(role.titleFa, style = MaterialTheme.typography.titleSmall, color = DeepBlue, fontWeight = FontWeight.Bold)
                        Text(role.subtitleFa, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    if (selected) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = "انتخاب شده", tint = Turquoise)
                    }
                }
            }
        }
    }
}

@Composable
private fun fieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = Turquoise,
    unfocusedBorderColor = BorderSoft,
    focusedLabelColor = DeepBlue,
    unfocusedContainerColor = Color(0xFFFFFCF6),
    focusedContainerColor = PureWhite
)
