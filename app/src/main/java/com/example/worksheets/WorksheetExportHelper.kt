package com.example.worksheets

import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import androidx.core.content.FileProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.BufferedOutputStream
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

data class ExportResult(
    val fileNameFa: String,
    val cacheFile: File,
    val savedLocationLabelFa: String
)

object WorksheetExportHelper {

    private const val GENERATOR_VERSION = "v3_persian_digits"

    private fun cacheDir(context: Context): File {
        val dir = File(context.cacheDir, "worksheets").apply { mkdirs() }
        val marker = File(dir, ".gen_version")
        val current = runCatching { if (marker.exists()) marker.readText().trim() else "" }.getOrDefault("")
        if (current != GENERATOR_VERSION) {
            dir.listFiles()?.forEach { it.delete() }
            runCatching { marker.writeText(GENERATOR_VERSION) }
        }
        return dir
    }

    fun getOrGenerateCachedPdf(context: Context, worksheet: WorksheetContent): File {
        val out = File(cacheDir(context), worksheet.fileNameFa)
        if (!out.exists() || out.length() < 1500L) {
            WorksheetPdfGenerator.generatePdfFile(context, worksheet, out)
        }
        return out
    }

    suspend fun saveSinglePdfToDownloads(
        context: Context,
        worksheet: WorksheetContent
    ): Result<ExportResult> = withContext(Dispatchers.IO) {
        runCatching {
            val cached = getOrGenerateCachedPdf(context, worksheet)
            val savedLabel = copyToDownloadsIfSupported(
                context = context,
                sourceFile = cached,
                displayName = worksheet.fileNameFa,
                mimeType = "application/pdf"
            )
            ExportResult(
                fileNameFa = worksheet.fileNameFa,
                cacheFile = cached,
                savedLocationLabelFa = savedLabel
            )
        }
    }

    suspend fun saveBookZipToDownloads(
        context: Context,
        bundle: BookWorksheetBundle,
        worksheets: List<WorksheetContent>,
        onProgress: (done: Int, total: Int) -> Unit
    ): Result<ExportResult> = withContext(Dispatchers.IO) {
        runCatching {
            val dir = cacheDir(context)
            val zipFile = File(dir, bundle.zipFileNameFa)
            val total = worksheets.size

            ZipOutputStream(BufferedOutputStream(FileOutputStream(zipFile))).use { zos ->
                worksheets.forEachIndexed { index, ws ->
                    val pdfFile = getOrGenerateCachedPdf(context, ws)
                    val entryName = "${(index + 1).toString().padStart(2, '0')}_${ws.fileNameFa}"
                    zos.putNextEntry(ZipEntry(entryName))
                    FileInputStream(pdfFile).use { fis -> fis.copyTo(zos) }
                    zos.closeEntry()
                    onProgress(index + 1, total)
                }
            }

            val savedLabel = copyToDownloadsIfSupported(
                context = context,
                sourceFile = zipFile,
                displayName = bundle.zipFileNameFa,
                mimeType = "application/zip"
            )
            ExportResult(
                fileNameFa = bundle.zipFileNameFa,
                cacheFile = zipFile,
                savedLocationLabelFa = savedLabel
            )
        }
    }

    private fun copyToDownloadsIfSupported(
        context: Context,
        sourceFile: File,
        displayName: String,
        mimeType: String
    ): String {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            val resolver = context.contentResolver
            val values = ContentValues().apply {
                put(MediaStore.Downloads.DISPLAY_NAME, displayName)
                put(MediaStore.Downloads.MIME_TYPE, mimeType)
                put(MediaStore.Downloads.RELATIVE_PATH, "${Environment.DIRECTORY_DOWNLOADS}/Panjomestan")
                put(MediaStore.Downloads.IS_PENDING, 1)
            }
            val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values)
            if (uri != null) {
                resolver.openOutputStream(uri)?.use { out ->
                    FileInputStream(sourceFile).use { inp -> inp.copyTo(out) }
                }
                values.clear()
                values.put(MediaStore.Downloads.IS_PENDING, 0)
                resolver.update(uri, values, null, null)
                return "پوشه Downloads/Panjomestan"
            }
        }
        return "حافظه داخلی برنامه (آماده اشتراک‌گذاری و چاپ)"
    }

    fun shareFile(context: Context, file: File, mimeType: String, chooserTitleFa: String) {
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = mimeType
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, chooserTitleFa))
    }

    fun openPdfForPrintOrView(context: Context, file: File) {
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
        val viewIntent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/pdf")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        runCatching {
            context.startActivity(Intent.createChooser(viewIntent, "باز کردن یا چاپ کاربرگ PDF"))
        }.onFailure {
            shareFile(context, file, "application/pdf", "اشتراک‌گذاری کاربرگ PDF")
        }
    }
}
