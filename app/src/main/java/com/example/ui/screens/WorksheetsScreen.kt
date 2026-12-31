package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.FolderZip
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.seed.SeedContent
import com.example.domain.model.SubjectId
import com.example.ui.components.PanjomestanTopBar
import com.example.ui.components.subjectStyle
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.GoldenSoft
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenSoft
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise
import com.example.ui.theme.TurquoiseSoft
import com.example.ui.theme.WarmCream
import com.example.worksheets.BookWorksheetBundle
import com.example.worksheets.WorksheetContent
import com.example.worksheets.WorksheetExportHelper
import com.example.worksheets.WorksheetRepository
import kotlinx.coroutines.launch
import java.io.File

@Composable
fun WorksheetsScreen(
    onBack: () -> Unit,
    onPreviewWorksheet: (WorksheetContent) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var selectedSubject by remember { mutableStateOf<SubjectId?>(null) }
    var searchQuery by remember { mutableStateOf("") }

    val allWorksheets = remember { WorksheetRepository.buildAll(context, null) }
    val bundles = remember { WorksheetRepository.bookBundles() }

    val filteredWorksheets = remember(selectedSubject, searchQuery, allWorksheets) {
        allWorksheets.filter { ws ->
            val matchBook = selectedSubject == null || ws.lesson.subjectId == selectedSubject
            val matchQuery = searchQuery.isBlank() ||
                ws.lesson.titleFa.contains(searchQuery, ignoreCase = true) ||
                ws.lesson.chapterTitleFa.contains(searchQuery, ignoreCase = true)
            matchBook && matchQuery
        }
    }

    var busyLessonId by remember { mutableStateOf<String?>(null) }
    var zipBusySubject by remember { mutableStateOf<SubjectId?>(null) }
    var zipDoneCount by remember { mutableIntStateOf(0) }
    var zipTotalCount by remember { mutableIntStateOf(1) }
    var statusBannerFa by remember { mutableStateOf<String?>(null) }
    var lastZipFile by remember { mutableStateOf<Pair<File, String>?>(null) }

    BackHandler(onBack = onBack)

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(WarmCream)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .align(Alignment.TopCenter)
        ) {
            PanjomestanTopBar(
                title = "کاربرگ‌های آموزشی پنجمستان",
                onBackClick = onBack
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 6.dp, bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Hero Banner
                item {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = DeepBlue),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(DeepBlue, Color(0xFF1F5D8C), Turquoise.copy(alpha = 0.85f))
                                    )
                                )
                                .padding(16.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.img_yoozi_icon),
                                    contentDescription = "یوزی",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(66.dp)
                                        .clip(CircleShape)
                                        .border(2.5.dp, GoldenYellow, CircleShape)
                                )
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = "۹۸ کاربرگ ۲ صفحه‌ای A4 (۱۹۶ صفحه)",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = PureWhite
                                    )
                                    Text(
                                        text = "همه ۶ کتاب درسی • ۸ نوع تمرین متنوع • چاپ آفلاین با فونت لاله‌زار و وزیرمتن",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = PureWhite.copy(alpha = 0.92f)
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Surface(
                                        color = GoldenSoft.copy(alpha = 0.96f),
                                        shape = RoundedCornerShape(10.dp)
                                    ) {
                                        Text(
                                            text = "۶ فایل نمونه آماده + تولید آفلاین PDF تمام ۹۸ درس و ZIP کتاب‌ها",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = DeepBlue,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Status / feedback banner after download or ZIP
                statusBannerFa?.let { msg ->
                    item {
                        Surface(
                            color = SuccessGreenSoft,
                            border = BorderStroke(1.dp, SuccessGreen.copy(alpha = 0.35f)),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(20.dp))
                                Text(
                                    text = msg,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = DeepBlue,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )
                                lastZipFile?.let { (file, title) ->
                                    Surface(
                                        onClick = {
                                            WorksheetExportHelper.shareFile(
                                                context,
                                                file,
                                                "application/zip",
                                                "اشتراک‌گذاری $title"
                                            )
                                        },
                                        shape = RoundedCornerShape(10.dp),
                                        color = PureWhite,
                                        modifier = Modifier.height(40.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Icon(Icons.Rounded.Share, contentDescription = "اشتراک ZIP", tint = DeepBlue, modifier = Modifier.size(16.dp))
                                            Text("ارسال", style = MaterialTheme.typography.labelSmall, color = DeepBlue, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Search bar
                item {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("جست‌وجوی درس یا فصل...", style = MaterialTheme.typography.bodyMedium) },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = TextSecondary) },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = PureWhite,
                            unfocusedContainerColor = PureWhite,
                            focusedBorderColor = Turquoise,
                            unfocusedBorderColor = BorderSoft
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("worksheets_search_input")
                    )
                }

                // Subject Filter Chips
                item {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        item {
                            SubjectFilterPill(
                                label = "همه (${toFaDigitsInt(allWorksheets.size)})",
                                selected = selectedSubject == null,
                                color = DeepBlue,
                                softBg = TurquoiseSoft,
                                onClick = { selectedSubject = null },
                                testTag = "worksheet_filter_all"
                            )
                        }
                        items(bundles) { bundle ->
                            val st = subjectStyle(bundle.subjectId)
                            SubjectFilterPill(
                                label = "${bundle.titleFa} (${toFaDigitsInt(bundle.lessonCount)})",
                                selected = selectedSubject == bundle.subjectId,
                                color = st.color,
                                softBg = st.bgColor,
                                onClick = { selectedSubject = bundle.subjectId },
                                testTag = "worksheet_filter_${bundle.subjectId.key}"
                            )
                        }
                    }
                }

                // Book ZIP Download Section
                item {
                    val activeBundles = if (selectedSubject == null) bundles else bundles.filter { it.subjectId == selectedSubject }
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "دانلود یک‌جای کتاب‌ها (فایل ZIP)",
                            style = MaterialTheme.typography.titleMedium,
                            color = DeepBlue
                        )
                        activeBundles.forEach { bundle ->
                            val st = subjectStyle(bundle.subjectId)
                            val isZipping = zipBusySubject == bundle.subjectId
                            Card(
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = PureWhite),
                                border = BorderStroke(1.dp, st.color.copy(alpha = 0.28f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(42.dp)
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(st.bgColor),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(Icons.Rounded.FolderZip, contentDescription = null, tint = st.color)
                                        }
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = "بسته کامل کاربرگ‌های ${bundle.titleFa}",
                                                style = MaterialTheme.typography.titleSmall,
                                                color = DeepBlue
                                            )
                                            Text(
                                                text = "${toFaDigitsInt(bundle.lessonCount)} درس • ${toFaDigitsInt(bundle.totalPages)} صفحه A4",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = TextSecondary
                                            )
                                        }
                                        Button(
                                            onClick = {
                                                if (zipBusySubject == null) {
                                                    val bookList = allWorksheets.filter { it.lesson.subjectId == bundle.subjectId }
                                                    zipBusySubject = bundle.subjectId
                                                    zipDoneCount = 0
                                                    zipTotalCount = bookList.size
                                                    statusBannerFa = null
                                                    lastZipFile = null
                                                    scope.launch {
                                                        WorksheetExportHelper.saveBookZipToDownloads(
                                                            context = context,
                                                            bundle = bundle,
                                                            worksheets = bookList,
                                                            onProgress = { d, t ->
                                                                zipDoneCount = d
                                                                zipTotalCount = t
                                                            }
                                                        ).onSuccess { res ->
                                                            lastZipFile = res.cacheFile to bundle.zipFileNameFa
                                                            statusBannerFa = "فایل ${res.fileNameFa} در ${res.savedLocationLabelFa} ذخیره شد."
                                                        }.onFailure {
                                                            statusBannerFa = "ساخت فایل ZIP کتاب با خطا روبه‌رو شد."
                                                        }
                                                        zipBusySubject = null
                                                    }
                                                }
                                            },
                                            enabled = zipBusySubject == null || isZipping,
                                            shape = RoundedCornerShape(12.dp),
                                            colors = ButtonDefaults.buttonColors(containerColor = st.color),
                                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                                            modifier = Modifier
                                                .height(48.dp)
                                                .testTag("worksheet_zip_button_${bundle.subjectId.key}")
                                        ) {
                                            if (isZipping) {
                                                CircularProgressIndicator(color = PureWhite, strokeWidth = 2.dp, modifier = Modifier.size(16.dp))
                                            } else {
                                                Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(16.dp))
                                            }
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("ZIP کتاب", style = MaterialTheme.typography.labelMedium, color = PureWhite)
                                        }
                                    }
                                    if (isZipping) {
                                        LinearProgressIndicator(
                                            progress = { (zipDoneCount.toFloat() / zipTotalCount.coerceAtLeast(1)) },
                                            color = st.color,
                                            trackColor = st.bgColor,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(6.dp)
                                                .clip(RoundedCornerShape(4.dp))
                                        )
                                        Text(
                                            text = "در حال تولید PDFها: ${toFaDigitsInt(zipDoneCount)} از ${toFaDigitsInt(zipTotalCount)}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = TextSecondary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Individual Lessons Header
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "کاربرگ‌های درس‌به‌درس (${toFaDigitsInt(filteredWorksheets.size)})",
                            style = MaterialTheme.typography.titleMedium,
                            color = DeepBlue
                        )
                        Text(
                            text = "هر کاربرگ: ۲ صفحه A4",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                    }
                }

                items(filteredWorksheets, key = { it.lesson.id }) { ws ->
                    WorksheetLessonCard(
                        worksheet = ws,
                        isDownloading = busyLessonId == ws.lesson.id,
                        onPreview = { onPreviewWorksheet(ws) },
                        onDownload = {
                            if (busyLessonId == null) {
                                busyLessonId = ws.lesson.id
                                scope.launch {
                                    WorksheetExportHelper.saveSinglePdfToDownloads(context, ws)
                                        .onSuccess { res ->
                                            lastZipFile = null
                                            statusBannerFa = "کاربرگ «${ws.lesson.titleFa}» در ${res.savedLocationLabelFa} ذخیره شد."
                                        }
                                        .onFailure {
                                            statusBannerFa = "دانلود PDF ناموفق بود."
                                        }
                                    busyLessonId = null
                                }
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun SubjectFilterPill(
    label: String,
    selected: Boolean,
    color: Color,
    softBg: Color,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        color = if (selected) color else softBg,
        border = BorderStroke(1.dp, color.copy(alpha = if (selected) 1f else 0.25f)),
        modifier = Modifier
            .height(48.dp)
            .testTag(testTag)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = if (selected) PureWhite else color,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun WorksheetLessonCard(
    worksheet: WorksheetContent,
    isDownloading: Boolean,
    onPreview: () -> Unit,
    onDownload: () -> Unit
) {
    val style = subjectStyle(worksheet.lesson.subjectId)
    val bookTitle = remember(worksheet.lesson.subjectId) {
        SeedContent.subjectById(worksheet.lesson.subjectId).titleFa
    }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        border = BorderStroke(1.dp, BorderSoft),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onPreview)
            .testTag("worksheet_card_${worksheet.lesson.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Miniature A4 Worksheet Thumbnail Preview
            Box(
                modifier = Modifier
                    .width(74.dp)
                    .height(104.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(0xFFFFFBF2))
                    .border(1.5.dp, style.color.copy(alpha = 0.65f), RoundedCornerShape(10.dp))
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    // Mini colored header band
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(22.dp)
                            .background(style.color)
                            .padding(horizontal = 4.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_yoozi_icon),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(14.dp)
                                .clip(CircleShape)
                                .border(1.dp, GoldenYellow, CircleShape)
                        )
                    }
                    // Mini lesson cover photo
                    Image(
                        painter = painterResource(id = worksheet.coverImageRes),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp)
                            .padding(horizontal = 4.dp, vertical = 3.dp)
                            .clip(RoundedCornerShape(5.dp))
                    )
                    // Mini exercise bars
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 5.dp, vertical = 2.dp),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Box(modifier = Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(2.dp)).background(style.bgColor))
                        Box(modifier = Modifier.fillMaxWidth(0.75f).height(4.dp).clip(RoundedCornerShape(2.dp)).background(BorderSoft))
                        Box(modifier = Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(2.dp)).background(GoldenSoft))
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    // Mini A4 footer pill
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(style.bgColor)
                            .padding(vertical = 2.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "۲ صفحه A4",
                            fontSize = 8.sp,
                            color = style.color,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Details & Action Buttons
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(color = style.bgColor, shape = RoundedCornerShape(8.dp)) {
                        Text(
                            text = bookTitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = style.color,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                        )
                    }
                    Surface(color = GoldenSoft, shape = RoundedCornerShape(8.dp)) {
                        Row(
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Icon(Icons.Rounded.Description, contentDescription = null, tint = DeepBlue, modifier = Modifier.size(11.dp))
                            Text(
                                text = "PDF",
                                style = MaterialTheme.typography.labelSmall,
                                color = DeepBlue,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Text(
                    text = worksheet.lesson.titleFa,
                    style = MaterialTheme.typography.titleSmall,
                    color = DeepBlue,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = worksheet.lesson.chapterTitleFa,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = onPreview,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, style.color.copy(alpha = 0.6f)),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("worksheet_preview_btn_${worksheet.lesson.id}")
                    ) {
                        Icon(Icons.Rounded.Visibility, contentDescription = null, tint = style.color, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("پیش‌نمایش", style = MaterialTheme.typography.labelMedium, color = style.color)
                    }

                    Button(
                        onClick = onDownload,
                        enabled = !isDownloading,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = DeepBlue),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("worksheet_download_btn_${worksheet.lesson.id}")
                    ) {
                        if (isDownloading) {
                            CircularProgressIndicator(color = PureWhite, strokeWidth = 2.dp, modifier = Modifier.size(16.dp))
                        } else {
                            Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(16.dp))
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("دانلود", style = MaterialTheme.typography.labelMedium, color = PureWhite)
                    }
                }
            }
        }
    }
}

private fun toFaDigitsInt(n: Int): String {
    val fa = charArrayOf('۰', '۱', '۲', '۳', '۴', '۵', '۶', '۷', '۸', '۹')
    return n.toString().map { if (it in '0'..'9') fa[it - '0'] else it }.joinToString("")
}
