package com.example.ui.screens

import android.graphics.Bitmap
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Print
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.ZoomIn
import androidx.compose.material.icons.rounded.ZoomOut
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ui.components.PanjomestanTopBar
import com.example.ui.components.subjectStyle
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenSoft
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise
import com.example.ui.theme.WarmCream
import com.example.worksheets.WorksheetContent
import com.example.worksheets.WorksheetExportHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

@Composable
fun WorksheetPreviewScreen(
    worksheet: WorksheetContent,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val style = subjectStyle(worksheet.lesson.subjectId)

    var pdfFile by remember(worksheet.lesson.id) { mutableStateOf<File?>(null) }
    var pageBitmaps by remember(worksheet.lesson.id) { mutableStateOf<List<Bitmap>>(emptyList()) }
    var currentPage by remember(worksheet.lesson.id) { mutableIntStateOf(0) }
    var isLoading by remember(worksheet.lesson.id) { mutableStateOf(true) }
    var errorFa by remember(worksheet.lesson.id) { mutableStateOf<String?>(null) }
    var zoomed by remember { mutableStateOf(false) }

    var isSaving by remember { mutableStateOf(false) }
    var savedMessageFa by remember { mutableStateOf<String?>(null) }

    BackHandler(onBack = onBack)

    // Generate actual PDF file offline & render pages with Android PdfRenderer
    LaunchedEffect(worksheet.lesson.id) {
        isLoading = true
        errorFa = null
        val loaded = withContext(Dispatchers.IO) {
            runCatching {
                val file = WorksheetExportHelper.getOrGenerateCachedPdf(context, worksheet)
                val pfd = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
                val renderer = PdfRenderer(pfd)
                val bmps = mutableListOf<Bitmap>()
                try {
                    for (i in 0 until renderer.pageCount) {
                        val page = renderer.openPage(i)
                        val scale = 2.0f
                        val bmp = Bitmap.createBitmap(
                            (page.width * scale).toInt(),
                            (page.height * scale).toInt(),
                            Bitmap.Config.ARGB_8888
                        )
                        bmp.eraseColor(android.graphics.Color.WHITE)
                        page.render(bmp, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                        page.close()
                        bmps.add(bmp)
                    }
                } finally {
                    renderer.close()
                    pfd.close()
                }
                file to bmps
            }
        }
        loaded.onSuccess { (file, bmps) ->
            pdfFile = file
            pageBitmaps = bmps
            isLoading = false
        }.onFailure { err ->
            errorFa = "خطا در آماده‌سازی پیش‌نمایش PDF: ${err.localizedMessage ?: "نامشخص"}"
            isLoading = false
        }
    }

    DisposableEffect(worksheet.lesson.id) {
        onDispose {
            pageBitmaps.forEach { if (!it.isRecycled) it.recycle() }
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(WarmCream)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp)
                .align(Alignment.TopCenter)
        ) {
            PanjomestanTopBar(
                title = "پیش‌نمایش کاربرگ A4",
                onBackClick = onBack,
                trailing = {
                    IconButton(
                        onClick = { zoomed = !zoomed },
                        modifier = Modifier.testTag("worksheet_zoom_button")
                    ) {
                        Icon(
                            imageVector = if (zoomed) Icons.Rounded.ZoomOut else Icons.Rounded.ZoomIn,
                            contentDescription = "بزرگ‌نمایی",
                            tint = DeepBlue
                        )
                    }
                }
            )

            // Lesson title & page switcher
            Surface(
                color = PureWhite,
                border = BorderStroke(1.dp, BorderSoft),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = worksheet.lesson.titleFa,
                        style = MaterialTheme.typography.titleMedium,
                        color = DeepBlue,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val totalPages = pageBitmaps.size.coerceAtLeast(worksheet.pageCount)
                        repeat(totalPages) { idx ->
                            val selected = currentPage == idx
                            Surface(
                                onClick = { currentPage = idx },
                                shape = RoundedCornerShape(12.dp),
                                color = if (selected) style.color else style.bgColor,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("worksheet_page_tab_$idx")
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = "صفحه ${toWsFaDigits(idx + 1)} از ${toWsFaDigits(totalPages)}",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (selected) PureWhite else style.color,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // PDF Rendered Canvas Area
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                when {
                    isLoading -> {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CircularProgressIndicator(color = style.color)
                            Text(
                                text = "در حال تولید نسخه چاپی PDF با فونت لاله‌زار و وزیرمتن...",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                        }
                    }

                    errorFa != null -> {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = PureWhite),
                            border = BorderStroke(1.dp, BorderSoft)
                        ) {
                            Text(
                                text = errorFa!!,
                                style = MaterialTheme.typography.bodyMedium,
                                color = DeepBlue,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }

                    pageBitmaps.isNotEmpty() -> {
                        val bmp = pageBitmaps.getOrNull(currentPage) ?: pageBitmaps.first()
                        val vScroll = rememberScrollState()
                        val hScroll = rememberScrollState()
                        Card(
                            shape = RoundedCornerShape(14.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                            border = BorderStroke(1.dp, BorderSoft),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            modifier = Modifier
                                .fillMaxSize()
                                .pointerInput(Unit) {
                                    detectTapGestures(onDoubleTap = { zoomed = !zoomed })
                                }
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .verticalScroll(vScroll)
                                    .then(
                                        if (zoomed) Modifier.horizontalScroll(hScroll) else Modifier
                                    ),
                                contentAlignment = Alignment.TopCenter
                            ) {
                                Image(
                                    bitmap = bmp.asImageBitmap(),
                                    contentDescription = "پیش‌نمایش صفحه ${toWsFaDigits(currentPage + 1)} کاربرگ",
                                    contentScale = ContentScale.FillWidth,
                                    modifier = (if (zoomed) Modifier.width(680.dp) else Modifier.fillMaxWidth())
                                        .aspectRatio(595f / 842f)
                                        .clip(RoundedCornerShape(12.dp))
                                )
                            }
                        }
                    }
                }
            }

            // Saved banner
            savedMessageFa?.let { msg ->
                Surface(
                    color = SuccessGreenSoft,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(18.dp))
                        Text(msg, style = MaterialTheme.typography.bodySmall, color = DeepBlue, fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Action Buttons Bar
            Surface(
                color = PureWhite,
                border = BorderStroke(1.dp, BorderSoft),
                shadowElevation = 6.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = {
                            if (!isSaving) {
                                isSaving = true
                                scope.launch {
                                    WorksheetExportHelper.saveSinglePdfToDownloads(context, worksheet)
                                        .onSuccess { res ->
                                            pdfFile = res.cacheFile
                                            savedMessageFa = "ذخیره شد: ${res.fileNameFa} (${res.savedLocationLabelFa})"
                                        }
                                        .onFailure {
                                            savedMessageFa = "ذخیره فایل ناموفق بود؛ از دکمه اشتراک استفاده کنید."
                                        }
                                    isSaving = false
                                }
                            }
                        },
                        enabled = !isLoading && !isSaving,
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = DeepBlue),
                        modifier = Modifier
                            .weight(1.3f)
                            .height(50.dp)
                            .testTag("worksheet_preview_download_button")
                    ) {
                        if (isSaving) {
                            CircularProgressIndicator(
                                color = PureWhite,
                                strokeWidth = 2.dp,
                                modifier = Modifier.size(18.dp)
                            )
                        } else {
                            Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("دانلود PDF", style = MaterialTheme.typography.labelLarge, color = PureWhite)
                    }

                    OutlinedButton(
                        onClick = {
                            pdfFile?.let { file ->
                                WorksheetExportHelper.openPdfForPrintOrView(context, file)
                            }
                        },
                        enabled = pdfFile != null,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.2.dp, Turquoise),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("worksheet_preview_print_button")
                    ) {
                        Icon(Icons.Rounded.Print, contentDescription = null, tint = Turquoise, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("چاپ / باز", style = MaterialTheme.typography.labelLarge, color = DeepBlue)
                    }

                    IconButton(
                        onClick = {
                            pdfFile?.let { file ->
                                WorksheetExportHelper.shareFile(
                                    context,
                                    file,
                                    "application/pdf",
                                    "اشتراک‌گذاری کاربرگ ${worksheet.lesson.titleFa}"
                                )
                            }
                        },
                        enabled = pdfFile != null,
                        modifier = Modifier
                            .size(50.dp)
                            .testTag("worksheet_preview_share_button")
                    ) {
                        Icon(Icons.Rounded.Share, contentDescription = "اشتراک‌گذاری PDF", tint = DeepBlue)
                    }
                }
            }
        }
    }
}

private fun toWsFaDigits(n: Int): String {
    val fa = charArrayOf('۰', '۱', '۲', '۳', '۴', '۵', '۶', '۷', '۸', '۹')
    return n.toString().map { if (it in '0'..'9') fa[it - '0'] else it }.joinToString("")
}
