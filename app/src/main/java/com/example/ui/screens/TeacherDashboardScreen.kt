package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Assignment
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.seed.SeedContent
import com.example.ui.components.PanjomestanTopBar
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatBadgePill
import com.example.ui.components.toPersianDigits
import com.example.ui.theme.AdventureOrange
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.GoldenDeep
import com.example.ui.theme.GoldenSoft
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise
import com.example.ui.theme.TurquoiseSoft
import com.example.ui.theme.WarmCream
import com.example.ui.viewmodel.PanjomestanUiState

@Composable
fun TeacherDashboardScreen(
    uiState: PanjomestanUiState,
    onBack: () -> Unit,
    onAddAssignment: (title: String, subject: String, className: String, dueDate: String, type: String) -> Unit,
    onDeleteAssignment: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    var showForm by remember { mutableStateOf(false) }
    var title by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf("ریاضی") }
    var className by remember { mutableStateOf("کلاس پنجم الف") }
    var dueDate by remember { mutableStateOf("پنجشنبه این هفته") }
    var type by remember { mutableStateOf("تمرین") }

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
            PanjomestanTopBar(title = "پنل معلم", onBackClick = onBack)
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(18.dp),
                            color = TurquoiseSoft
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Icon(Icons.Rounded.Groups, contentDescription = null, tint = DeepBlue)
                                Text("${SeedContent.demoStudents.size.toPersianDigits()} دانش‌آموز", style = MaterialTheme.typography.titleMedium, color = DeepBlue, fontWeight = FontWeight.Bold)
                                Text("کلاس‌های فعال (نمونه)", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                            }
                        }
                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(18.dp),
                            color = GoldenSoft
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Icon(Icons.Rounded.Assignment, contentDescription = null, tint = GoldenDeep)
                                Text("${uiState.assignments.size.toPersianDigits()} تکلیف", style = MaterialTheme.typography.titleMedium, color = DeepBlue, fontWeight = FontWeight.Bold)
                                Text("ثبت‌شده در سیستم", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                            }
                        }
                    }
                }

                // Create assignment / quiz button & form
                item {
                    Button(
                        onClick = { showForm = !showForm },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("teacher_toggle_form_button"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AdventureOrange)
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = null, tint = PureWhite)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (showForm) "بستن فرم ثبت تکلیف/آزمون" else "ثبت تکلیف، آزمون یا منبع جدید",
                            color = PureWhite,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }

                if (showForm) {
                    item {
                        Card(
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(containerColor = PureWhite),
                            border = BorderStroke(1.dp, BorderSoft)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                OutlinedTextField(
                                    value = title,
                                    onValueChange = { title = it },
                                    label = { Text("عنوان تکلیف یا آزمون") },
                                    singleLine = true,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("teacher_assignment_title_input"),
                                    shape = RoundedCornerShape(14.dp)
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedTextField(
                                        value = subject,
                                        onValueChange = { subject = it },
                                        label = { Text("درس") },
                                        singleLine = true,
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(14.dp)
                                    )
                                    OutlinedTextField(
                                        value = type,
                                        onValueChange = { type = it },
                                        label = { Text("نوع") },
                                        singleLine = true,
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(14.dp)
                                    )
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedTextField(
                                        value = className,
                                        onValueChange = { className = it },
                                        label = { Text("نام کلاس") },
                                        singleLine = true,
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(14.dp)
                                    )
                                    OutlinedTextField(
                                        value = dueDate,
                                        onValueChange = { dueDate = it },
                                        label = { Text("مهلت") },
                                        singleLine = true,
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(14.dp)
                                    )
                                }
                                Button(
                                    onClick = {
                                        if (title.isNotBlank()) {
                                            onAddAssignment(title.trim(), subject.trim(), className.trim(), dueDate.trim(), type.trim())
                                            title = ""
                                            showForm = false
                                        }
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("teacher_save_assignment_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = DeepBlue)
                                ) {
                                    Text("ذخیره و ارسال اعلان", color = PureWhite)
                                }
                            }
                        }
                    }
                }

                // Assignments List
                item {
                    SectionHeader(title = "تکالیف و آزمون‌های ثبت‌شده")
                }
                items(uiState.assignments, key = { it.id }) { item ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        color = PureWhite,
                        border = BorderStroke(1.dp, BorderSoft)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(item.titleFa, style = MaterialTheme.typography.titleSmall, color = DeepBlue, fontWeight = FontWeight.Bold)
                                Text("${item.typeFa} • ${item.subjectFa} • ${item.classNameFa}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                Text("مهلت: ${item.dueDateFa}", style = MaterialTheme.typography.labelSmall, color = Turquoise)
                            }
                            IconButton(onClick = { onDeleteAssignment(item.id) }) {
                                Icon(Icons.Rounded.Delete, contentDescription = "حذف تکلیف", tint = ErrorCoral)
                            }
                        }
                    }
                }

                // Demo Student Progress Report
                item {
                    SectionHeader(title = "گزارش عملکرد دانش‌آموزان (نمونه)")
                }
                items(SeedContent.demoStudents) { st ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        color = PureWhite,
                        border = BorderStroke(1.dp, BorderSoft)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(st.nameFa, style = MaterialTheme.typography.titleSmall, color = DeepBlue, fontWeight = FontWeight.Bold)
                                Text(
                                    "${st.gradeFa} • ${st.completedLessons.toPersianDigits()} درس • میانگین ${st.averageScore.toPersianDigits()}٪",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = SuccessGreen
                                )
                            }
                            StatBadgePill(Icons.Rounded.Star, st.stars.toString(), GoldenDeep, GoldenSoft)
                        }
                    }
                }
            }
        }
    }
}
