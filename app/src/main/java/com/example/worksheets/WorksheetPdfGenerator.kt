package com.example.worksheets

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.os.Build
import android.text.Layout
import android.text.StaticLayout
import android.text.TextDirectionHeuristics
import android.text.TextPaint
import androidx.core.content.res.ResourcesCompat
import com.example.R
import com.example.data.seed.SeedContent
import com.example.domain.model.SubjectId
import java.io.File
import java.io.FileOutputStream

object WorksheetPdfGenerator {

    private const val PAGE_W = 595 // A4 width in pt
    private const val PAGE_H = 842 // A4 height in pt
    private const val MARGIN = 28f
    private const val CONTENT_W = PAGE_W - MARGIN * 2

    private data class SubjectPalette(val primary: Int, val softBg: Int, val accent: Int)

    private fun paletteFor(subjectId: SubjectId): SubjectPalette = when (subjectId) {
        SubjectId.MATH -> SubjectPalette(0xFF173B67.toInt(), 0xFFE3ECF7.toInt(), 0xFF20B8B0.toInt())
        SubjectId.SCIENCE -> SubjectPalette(0xFF1A9E7E.toInt(), 0xFFDDF5EE.toInt(), 0xFFFFC857.toInt())
        SubjectId.PERSIAN -> SubjectPalette(0xFFCC5A3F.toInt(), 0xFFFCE6E0.toInt(), 0xFFFFC857.toInt())
        SubjectId.SOCIAL -> SubjectPalette(0xFF8A5A2B.toInt(), 0xFFF7ECDF.toInt(), 0xFF20B8B0.toInt())
        SubjectId.HEDIEHA -> SubjectPalette(0xFF0E7C9B.toInt(), 0xFFDCF3FA.toInt(), 0xFFFFC857.toInt())
        SubjectId.ART -> SubjectPalette(0xFFE07A22.toInt(), 0xFFFEE9D6.toInt(), 0xFF20B8B0.toInt())
    }

    fun generatePdfFile(
        context: Context,
        worksheet: WorksheetContent,
        outputFile: File
    ): File {
        outputFile.parentFile?.mkdirs()

        val lalezar = ResourcesCompat.getFont(context, R.font.lalezar) ?: Typeface.DEFAULT_BOLD
        val vazirReg = ResourcesCompat.getFont(context, R.font.vazirmatn) ?: Typeface.DEFAULT
        val vazirBold = ResourcesCompat.getFont(context, R.font.vazirmatn_bold) ?: Typeface.DEFAULT_BOLD
        val palette = paletteFor(worksheet.lesson.subjectId)
        val subjectTitle = SeedContent.subjectById(worksheet.lesson.subjectId).titleFa

        val yooziBmp = decodeScaledBitmap(context, R.drawable.img_yoozi_icon, 160)
        val visualBmp = decodeScaledBitmap(context, worksheet.visualExerciseImageRes, 460)
        val measureBmp = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888)
        val measureCanvas = Canvas(measureBmp)

        val pdf = PdfDocument()
        try {
            // ===== PAGE 1 =====
            val p1Info = PdfDocument.PageInfo.Builder(PAGE_W, PAGE_H, 1).create()
            val p1 = pdf.startPage(p1Info)
            drawPage1(
                canvas = p1.canvas,
                measureCanvas = measureCanvas,
                ws = worksheet,
                subjectTitle = subjectTitle,
                palette = palette,
                lalezar = lalezar,
                vazirReg = vazirReg,
                vazirBold = vazirBold,
                yooziBmp = yooziBmp
            )
            pdf.finishPage(p1)

            // ===== PAGE 2 =====
            val p2Info = PdfDocument.PageInfo.Builder(PAGE_W, PAGE_H, 2).create()
            val p2 = pdf.startPage(p2Info)
            drawPage2(
                canvas = p2.canvas,
                measureCanvas = measureCanvas,
                ws = worksheet,
                subjectTitle = subjectTitle,
                palette = palette,
                lalezar = lalezar,
                vazirReg = vazirReg,
                vazirBold = vazirBold,
                yooziBmp = yooziBmp,
                visualBmp = visualBmp
            )
            pdf.finishPage(p2)

            FileOutputStream(outputFile).use { fos ->
                pdf.writeTo(fos)
            }
        } finally {
            pdf.close()
            measureBmp.recycle()
            yooziBmp?.recycle()
            visualBmp?.recycle()
        }
        return outputFile
    }

    private fun drawPage1(
        canvas: Canvas,
        measureCanvas: Canvas,
        ws: WorksheetContent,
        subjectTitle: String,
        palette: SubjectPalette,
        lalezar: Typeface,
        vazirReg: Typeface,
        vazirBold: Typeface,
        yooziBmp: Bitmap?
    ) {
        drawPageFrame(canvas, palette)

        // Hero Header Banner
        val bannerRect = RectF(MARGIN, MARGIN, PAGE_W - MARGIN, MARGIN + 76f)
        drawRoundedRect(canvas, bannerRect, 14f, palette.primary, null)
        // Gold bottom accent strip
        drawRoundedRect(
            canvas,
            RectF(MARGIN + 18f, bannerRect.bottom - 5f, PAGE_W - MARGIN - 18f, bannerRect.bottom),
            3f,
            0xFFFFC857.toInt(),
            null
        )

        // Yoozi circular badge on left side of banner
        val yooziCenterX = bannerRect.left + 40f
        val yooziCenterY = bannerRect.centerY() - 2f
        val badgePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.WHITE }
        canvas.drawCircle(yooziCenterX, yooziCenterY, 26f, badgePaint)
        drawCircularBitmap(canvas, yooziBmp, yooziCenterX, yooziCenterY, 23f)

        val textAreaLeft = bannerRect.left + 76f
        val textAreaW = bannerRect.right - 14f - textAreaLeft
        drawRtlText(
            canvas,
            "کاربرگ آموزشی پنجمستان  •  $subjectTitle",
            textAreaLeft,
            bannerRect.top + 8f,
            textAreaW,
            vazirBold,
            9f,
            0xFFFFC857.toInt(),
            maxLines = 1
        )
        drawRtlText(
            canvas,
            cleanWorksheetText(ws.lesson.titleFa),
            textAreaLeft,
            bannerRect.top + 22f,
            textAreaW,
            lalezar,
            18f,
            Color.WHITE,
            maxLines = 1
        )
        drawRtlText(
            canvas,
            cleanWorksheetText("${ws.lesson.chapterTitleFa}  |  پایه پنجم دبستان"),
            textAreaLeft,
            bannerRect.top + 50f,
            textAreaW,
            vazirReg,
            9f,
            0xFFEAF3FF.toInt(),
            maxLines = 1
        )

        var y = bannerRect.bottom + 7f

        // Student Info Bar
        val infoRect = RectF(MARGIN, y, PAGE_W - MARGIN, y + 26f)
        drawRoundedRect(canvas, infoRect, 8f, Color.WHITE, palette.primary, 1f)
        drawRtlText(
            canvas,
            "نام و نام خانوادگی: ..............................      کلاس: ............      تاریخ: .... / .... / ....",
            infoRect.left + 10f,
            infoRect.top + 6f,
            infoRect.width() - 20f,
            vazirBold,
            9f,
            0xFF152942.toInt(),
            maxLines = 1
        )
        y = infoRect.bottom + 7f

        // Section 1: Summary & Yoozi Golden Tip
        y = drawSectionBox(
            canvas = canvas,
            measureCanvas = measureCanvas,
            top = y,
            badgeNumber = "۱",
            title = "مرور سریع و نکته طلایی یوزی",
            palette = palette,
            lalezar = lalezar,
            bgColor = palette.softBg
        ) { target, left, startY, width ->
            var cy = startY
            cy += drawRtlText(target, cleanWorksheetText(ws.summaryFa), left, cy, width, vazirReg, 9.2f, 0xFF152942.toInt(), maxLines = 3) + 4f
            cy += drawRtlText(target, "★ نکته طلایی: ${cleanWorksheetText(ws.keyPointFa)}", left, cy, width, vazirBold, 9.3f, palette.primary, maxLines = 3) + 4f
            if (!ws.mathFormula.isNullOrBlank()) {
                val fRect = RectF(left + 16f, cy, left + width - 16f, cy + 20f)
                drawRoundedRect(target, fRect, 6f, Color.WHITE, palette.accent, 1.2f)
                drawCenterText(target, cleanWorksheetText(ws.mathFormula), fRect, vazirBold, 10.2f, palette.primary)
                cy += 23f
            }
            cy
        }
        y += 7f

        // Section 2: Descriptive & Fill-in-the-blank
        y = drawSectionBox(
            canvas = canvas,
            measureCanvas = measureCanvas,
            top = y,
            badgeNumber = "۲",
            title = "سؤال تشریحی و جای خالی",
            palette = palette,
            lalezar = lalezar,
            bgColor = Color.WHITE
        ) { target, left, startY, width ->
            var cy = startY
            cy += drawRtlText(target, "الف) ${cleanWorksheetText(ws.descriptiveQuestionFa)}", left, cy, width, vazirBold, 9f, 0xFF152942.toInt(), maxLines = 2) + 4f
            cy = drawWritingLines(target, left, cy, width, count = 2, gap = 18f)
            cy += 4f
            cy += drawRtlText(target, "ب) جای خالی را با کلمه مناسب کامل کن:", left, cy, width, vazirBold, 9f, palette.primary, maxLines = 1) + 3f
            val blankBox = RectF(left, cy, left + width, cy + 34f)
            drawRoundedRect(target, blankBox, 7f, 0xFFFFFBF0.toInt(), 0xFFD99518.toInt(), 0.9f)
            drawRtlText(target, cleanWorksheetText(ws.fillBlankSentenceFa), left + 8f, cy + 5f, width - 16f, vazirReg, 8.9f, 0xFF152942.toInt(), maxLines = 2)
            blankBox.bottom + 3f
        }
        y += 7f

        // Section 3: Multiple Choice (2 questions)
        y = drawSectionBox(
            canvas = canvas,
            measureCanvas = measureCanvas,
            top = y,
            badgeNumber = "۳",
            title = "تمرین‌های چندگزینه‌ای (دور گزینه درست خط بکش)",
            palette = palette,
            lalezar = lalezar,
            bgColor = Color.WHITE
        ) { target, left, startY, width ->
            var cy = startY
            val letters = listOf("الف", "ب", "ج", "د")
            ws.multipleChoiceQuestions.take(2).forEachIndexed { idx, q ->
                val qNum = toFaDigits((idx + 1).toString())
                cy += drawRtlText(target, "$qNum) ${cleanWorksheetText(q.promptFa)}", left, cy, width, vazirBold, 9f, 0xFF152942.toInt(), maxLines = 2) + 2f
                if (!q.formula.isNullOrBlank()) {
                    val fRect = RectF(left + width * 0.22f, cy, left + width * 0.78f, cy + 18f)
                    drawRoundedRect(target, fRect, 5f, palette.softBg, null)
                    drawCenterText(target, cleanWorksheetText(q.formula), fRect, vazirBold, 9.6f, palette.primary)
                    cy += 21f
                }
                val opts = q.options.take(4)
                val colW = (width - 10f) / 2f
                val rows = (opts.size + 1) / 2
                for (r in 0 until rows) {
                    val rightOptIdx = r * 2
                    val leftOptIdx = r * 2 + 1
                    val rowH = 19.5f
                    if (rightOptIdx < opts.size) {
                        val rBox = RectF(left + colW + 10f, cy, left + width, cy + rowH)
                        drawRoundedRect(target, rBox, 5f, 0xFFFAFBFD.toInt(), 0xFFD5DFEB.toInt(), 0.8f)
                        drawRtlText(target, "◯ ${letters.getOrElse(rightOptIdx) { "" }}: ${cleanWorksheetText(opts[rightOptIdx])}", rBox.left + 6f, rBox.top + 3f, rBox.width() - 12f, vazirReg, 8.6f, 0xFF152942.toInt(), maxLines = 1)
                    }
                    if (leftOptIdx < opts.size) {
                        val lBox = RectF(left, cy, left + colW, cy + rowH)
                        drawRoundedRect(target, lBox, 5f, 0xFFFAFBFD.toInt(), 0xFFD5DFEB.toInt(), 0.8f)
                        drawRtlText(target, "◯ ${letters.getOrElse(leftOptIdx) { "" }}: ${cleanWorksheetText(opts[leftOptIdx])}", lBox.left + 6f, lBox.top + 3f, lBox.width() - 12f, vazirReg, 8.6f, 0xFF152942.toInt(), maxLines = 1)
                    }
                    cy += rowH + 4f
                }
                if (idx == 0 && ws.multipleChoiceQuestions.size > 1) cy += 4f
            }
            cy
        }
        y += 7f

        // Section 4: Matching Columns (always shown!)
        val maxBottom = PAGE_H - 42f
        if (y < maxBottom - 70f) {
            drawSectionBox(
                canvas = canvas,
                measureCanvas = measureCanvas,
                top = y,
                badgeNumber = "۴",
                title = "جورچین و تطبیق (با خط به هم وصل کن)",
                palette = palette,
                lalezar = lalezar,
                bgColor = Color.WHITE
            ) { target, left, startY, width ->
                var cy = startY
                val pairs = ws.matchPairs.take(4)
                val rightColW = width * 0.43f
                val leftColW = width * 0.43f
                val shuffledLeft = pairs.map { it.right }.let { list ->
                    if (list.size >= 2) list.drop(1) + list.first() else list
                }
                val dotPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = palette.accent }
                pairs.forEachIndexed { idx, pair ->
                    val rowH = 20f
                    val rRect = RectF(left + width - rightColW, cy, left + width, cy + rowH)
                    val lRect = RectF(left, cy, left + leftColW, cy + rowH)
                    drawRoundedRect(target, rRect, 5f, palette.softBg, palette.primary, 0.7f)
                    drawRoundedRect(target, lRect, 5f, 0xFFFFFBF0.toInt(), 0xFFD99518.toInt(), 0.7f)
                    drawRtlText(target, "${toFaDigits((idx + 1).toString())}. ${cleanWorksheetText(pair.left)}", rRect.left + 6f, rRect.top + 3f, rRect.width() - 12f, vazirBold, 8.4f, 0xFF152942.toInt(), maxLines = 1)
                    drawRtlText(target, cleanWorksheetText(shuffledLeft.getOrElse(idx) { "" }), lRect.left + 6f, lRect.top + 3f, lRect.width() - 12f, vazirReg, 8.4f, 0xFF152942.toInt(), maxLines = 1)
                    // Matching anchor dots
                    target.drawCircle(rRect.left - 7f, rRect.centerY(), 3f, dotPaint)
                    target.drawCircle(lRect.right + 7f, lRect.centerY(), 3f, dotPaint)
                    cy += rowH + 4.5f
                }
                cy
            }
        }

        drawFooter(canvas, "صفحه ۱ از ۲  •  $subjectTitle  •  کاربرگ‌های آموزشی پنجمستان", vazirReg, palette.primary)
    }

    private fun drawPage2(
        canvas: Canvas,
        measureCanvas: Canvas,
        ws: WorksheetContent,
        subjectTitle: String,
        palette: SubjectPalette,
        lalezar: Typeface,
        vazirReg: Typeface,
        vazirBold: Typeface,
        yooziBmp: Bitmap?,
        visualBmp: Bitmap?
    ) {
        drawPageFrame(canvas, palette)

        // Compact Page 2 Header
        val headRect = RectF(MARGIN, MARGIN, PAGE_W - MARGIN, MARGIN + 46f)
        drawRoundedRect(canvas, headRect, 12f, palette.primary, null)
        drawCircularBitmap(canvas, yooziBmp, headRect.left + 26f, headRect.centerY(), 17f)
        drawRtlText(
            canvas,
            cleanWorksheetText("${ws.lesson.titleFa}  —  ادامه کاربرگ آموزشی"),
            headRect.left + 50f,
            headRect.top + 10f,
            headRect.width() - 64f,
            lalezar,
            14.5f,
            Color.WHITE,
            maxLines = 1
        )
        var y = headRect.bottom + 12f

        // Section 5: Classification / Summary Table
        y = drawSectionBox(
            canvas = canvas,
            measureCanvas = measureCanvas,
            top = y,
            badgeNumber = "۵",
            title = cleanWorksheetText(ws.tableData.titleFa),
            palette = palette,
            lalezar = lalezar,
            bgColor = Color.WHITE
        ) { target, left, startY, width ->
            var cy = startY
            val halfW = width / 2f
            val hRectR = RectF(left + halfW, cy, left + width, cy + 24f)
            val hRectL = RectF(left, cy, left + halfW, cy + 24f)
            drawRoundedRect(target, hRectR, 4f, palette.primary, palette.primary, 0.7f)
            drawRoundedRect(target, hRectL, 4f, palette.accent, palette.accent, 0.7f)
            drawRtlText(target, cleanWorksheetText(ws.tableData.colRightHeader), hRectR.left + 6f, hRectR.top + 5f, hRectR.width() - 12f, vazirBold, 9f, Color.WHITE, maxLines = 1)
            drawRtlText(target, cleanWorksheetText(ws.tableData.colLeftHeader), hRectL.left + 6f, hRectL.top + 5f, hRectL.width() - 12f, vazirBold, 9f, Color.WHITE, maxLines = 1)
            cy += 25f
            ws.tableData.rows.take(4).forEachIndexed { i, (rightCell, leftCell) ->
                val bg = if (i % 2 == 0) 0xFFFAFBFD.toInt() else palette.softBg
                val rCell = RectF(left + halfW, cy, left + width, cy + 24f)
                val lCell = RectF(left, cy, left + halfW, cy + 24f)
                drawRoundedRect(target, rCell, 2f, bg, 0xFFD5DFEB.toInt(), 0.7f)
                drawRoundedRect(target, lCell, 2f, bg, 0xFFD5DFEB.toInt(), 0.7f)
                drawRtlText(target, cleanWorksheetText(rightCell), rCell.left + 6f, rCell.top + 5f, rCell.width() - 12f, vazirReg, 8.8f, 0xFF152942.toInt(), maxLines = 1)
                drawRtlText(target, cleanWorksheetText(leftCell), lCell.left + 6f, lCell.top + 5f, lCell.width() - 12f, vazirReg, 8.8f, 0xFF152942.toInt(), maxLines = 1)
                cy += 24f
            }
            cy + 4f
        }
        y += 10f

        // Section 6: Visual Exercise with REAL lesson/textbook image
        y = drawSectionBox(
            canvas = canvas,
            measureCanvas = measureCanvas,
            top = y,
            badgeNumber = "۶",
            title = "تمرین تصویری",
            palette = palette,
            lalezar = lalezar,
            bgColor = Color.WHITE
        ) { target, left, startY, width ->
            val boxH = 122f
            val imgW = 190f
            val imgRect = RectF(left, startY, left + imgW, startY + boxH)
            drawRoundedRect(target, imgRect, 8f, 0xFFF7F9FC.toInt(), palette.primary, 0.9f)
            if (visualBmp != null && target !== measureCanvas) {
                drawFitBitmap(target, visualBmp, RectF(imgRect.left + 5f, imgRect.top + 5f, imgRect.right - 5f, imgRect.bottom - 5f))
            }
            val txtLeft = imgRect.right + 12f
            val txtW = (left + width) - txtLeft
            var ty = startY + 2f
            ty += drawRtlText(target, cleanWorksheetText(ws.visualExercisePromptFa), txtLeft, ty, txtW, vazirBold, 9.2f, 0xFF152942.toInt(), maxLines = 3) + 12f
            drawWritingLines(target, txtLeft, ty, txtW, count = 3, gap = 22f)
            startY + boxH + 4f
        }
        y += 10f

        // Section 7: Riddle & Brain Challenge
        y = drawSectionBox(
            canvas = canvas,
            measureCanvas = measureCanvas,
            top = y,
            badgeNumber = "۷",
            title = cleanWorksheetText(ws.riddle.titleFa),
            palette = palette,
            lalezar = lalezar,
            bgColor = 0xFFFFF8E6.toInt()
        ) { target, left, startY, width ->
            var cy = startY
            cy += drawRtlText(target, cleanWorksheetText(ws.riddle.clueFa), left, cy, width, vazirBold, 9.2f, 0xFF152942.toInt(), maxLines = 2) + 5f
            if (!ws.riddle.scrambledLetters.isNullOrBlank()) {
                val scrRect = RectF(left + 30f, cy, left + width - 30f, cy + 25f)
                drawRoundedRect(target, scrRect, 7f, Color.WHITE, 0xFFD99518.toInt(), 1.1f)
                drawCenterText(target, ws.riddle.scrambledLetters, scrRect, lalezar, 12f, palette.primary)
                cy += 30f
            }
            cy += drawRtlText(target, cleanWorksheetText(ws.riddle.answerHintFa), left, cy, width, vazirReg, 8.8f, 0xFF536983.toInt(), maxLines = 1) + 4f
            cy += drawRtlText(target, "پاسخ من: ...........................................................", left, cy, width, vazirBold, 9.2f, palette.primary, maxLines = 1) + 2f
            cy
        }
        y += 8f

        // Section 8: Creative Drawing Box
        y = drawSectionBox(
            canvas = canvas,
            measureCanvas = measureCanvas,
            top = y,
            badgeNumber = "۸",
            title = "فعالیت خلاقانه و سرگرم‌کننده",
            palette = palette,
            lalezar = lalezar,
            bgColor = Color.WHITE
        ) { target, left, startY, width ->
            var cy = startY
            cy += drawRtlText(target, cleanWorksheetText(ws.creativeActivityFa), left, cy, width, vazirReg, 9.1f, 0xFF152942.toInt(), maxLines = 2) + 5f
            val drawBox = RectF(left, cy, left + width, cy + 98f)
            val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0xFFFFFDF8.toInt() }
            val dash = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = palette.accent
                style = Paint.Style.STROKE
                strokeWidth = 1.4f
                pathEffect = DashPathEffect(floatArrayOf(6f, 4f), 0f)
            }
            target.drawRoundRect(drawBox, 10f, 10f, fill)
            target.drawRoundRect(drawBox, 10f, 10f, dash)
            drawCenterText(target, "فضای نقاشی، طراحی یا آزمایش من", RectF(drawBox.left, drawBox.bottom - 20f, drawBox.right, drawBox.bottom - 4f), vazirReg, 8.5f, 0xFF8FA1B5.toInt())
            drawBox.bottom + 3f
        }
        y += 8f

        // Section 9: Review & 3-Star Self Assessment (always shown!)
        val footerTop = PAGE_H - 42f
        if (y < footerTop - 40f) {
            drawSectionBox(
                canvas = canvas,
                measureCanvas = measureCanvas,
                top = y,
                badgeNumber = "۹",
                title = "جمع‌بندی و خودارزیابی ۳ ستاره",
                palette = palette,
                lalezar = lalezar,
                bgColor = palette.softBg
            ) { target, left, startY, width ->
                var cy = startY
                ws.reviewChecklistFa.take(3).forEach { item ->
                    cy += drawRtlText(target, "☐  ${cleanWorksheetText(item)}", left + 120f, cy, width - 120f, vazirReg, 8.8f, 0xFF152942.toInt(), maxLines = 1) + 4f
                }
                val starBox = RectF(left, startY + 2f, left + 110f, startY + 46f)
                drawRoundedRect(target, starBox, 8f, Color.WHITE, palette.primary, 0.8f)
                drawCenterText(target, "☆   ☆   ☆", RectF(starBox.left, starBox.top + 3f, starBox.right, starBox.top + 26f), vazirBold, 15f, 0xFFD99518.toInt())
                drawCenterText(target, "امتیاز من از ۳ ستاره", RectF(starBox.left, starBox.top + 26f, starBox.right, starBox.bottom - 2f), vazirReg, 8f, 0xFF536983.toInt())
                val maxY = maxOf(cy + 4f, starBox.bottom + 6f)
                drawRtlText(target, "امضای یوزی / یادداشت معلم یا والدین: .................................................", left, maxY, width, vazirBold, 8.5f, palette.primary, maxLines = 1)
                maxY + 18f
            }
        }

        drawFooter(canvas, "صفحه ۲ از ۲  •  $subjectTitle  •  چاپ آفلاین با فونت لاله‌زار و وزیرمتن", vazirReg, palette.primary)
    }

    private fun drawPageFrame(canvas: Canvas, palette: SubjectPalette) {
        canvas.drawColor(0xFFFFFBF2.toInt())
        val outer = RectF(14f, 14f, PAGE_W - 14f, PAGE_H - 14f)
        val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = palette.primary
            style = Paint.Style.STROKE
            strokeWidth = 1.6f
        }
        canvas.drawRoundRect(outer, 14f, 14f, borderPaint)
        val inner = RectF(18f, 18f, PAGE_W - 18f, PAGE_H - 18f)
        val innerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = palette.accent
            style = Paint.Style.STROKE
            strokeWidth = 0.6f
        }
        canvas.drawRoundRect(inner, 11f, 11f, innerPaint)
    }

    private fun drawSectionBox(
        canvas: Canvas,
        measureCanvas: Canvas,
        top: Float,
        badgeNumber: String,
        title: String,
        palette: SubjectPalette,
        lalezar: Typeface,
        bgColor: Int,
        body: (target: Canvas, left: Float, startY: Float, width: Float) -> Float
    ): Float {
        val headerH = 24f
        val left = MARGIN + 10f
        val width = CONTENT_W - 20f

        // Pass 1: Measure exact body height on a lightweight dummy Bitmap canvas (no Picture API)
        val bodyEndY = body(measureCanvas, left, top + headerH + 8f, width)
        val cardBottom = (bodyEndY + 6f).coerceAtMost(PAGE_H - 42f)

        // Draw card background & header FIRST on the real PdfDocument canvas
        val cardRect = RectF(MARGIN, top, PAGE_W - MARGIN, cardBottom)
        drawRoundedRect(canvas, cardRect, 10f, bgColor, 0xFFD9CDB5.toInt(), 0.9f)

        val hRect = RectF(MARGIN, top, PAGE_W - MARGIN, top + headerH)
        drawRoundedRect(canvas, hRect, 10f, palette.softBg, null)
        // Badge circle on right side (RTL!)
        val badgePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = palette.primary }
        val bx = hRect.right - 16f
        val by = hRect.centerY()
        canvas.drawCircle(bx, by, 9.5f, badgePaint)
        drawCenterText(canvas, badgeNumber, RectF(bx - 10f, by - 10f, bx + 10f, by + 10f), lalezar, 10.5f, Color.WHITE)
        drawRtlText(canvas, title, hRect.left + 10f, hRect.top + 4f, hRect.width() - 42f, lalezar, 11.5f, palette.primary, maxLines = 1)

        // Pass 2: Draw ALL questions, options, tables, formulas & images directly onto PdfDocument canvas
        canvas.save()
        canvas.clipRect(cardRect)
        body(canvas, left, top + headerH + 8f, width)
        canvas.restore()

        return cardBottom
    }

    private fun cleanWorksheetText(raw: String): String {
        // Turn bracketed textbook fractions like [11/30] or [1 4/15] into clean Persian printable fractions
        // and ensure EVERY remaining ASCII digit is converted to Persian numerals (۰-۹).
        val formatted = raw.replace(Regex("\\[([0-9۰-۹]+)\\s+([0-9۰-۹]+)/([0-9۰-۹]+)]")) { m ->
            "${m.groupValues[1]} و ${m.groupValues[2]}/${m.groupValues[3]}"
        }.replace(Regex("\\[([0-9۰-۹]+)/([0-9۰-۹]+)]")) { m ->
            "${m.groupValues[1]}/${m.groupValues[2]}"
        }
        return toFaDigits(formatted)
    }

    private fun drawFooter(canvas: Canvas, text: String, font: Typeface, color: Int) {
        val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.color = 0xFFD9CDB5.toInt()
            strokeWidth = 0.7f
        }
        canvas.drawLine(MARGIN, PAGE_H - 36f, PAGE_W - MARGIN, PAGE_H - 36f, linePaint)
        drawCenterText(canvas, text, RectF(MARGIN, PAGE_H - 33f, PAGE_W - MARGIN, PAGE_H - 18f), font, 8.2f, color)
    }

    private fun drawWritingLines(canvas: Canvas, left: Float, startY: Float, width: Float, count: Int, gap: Float): Float {
        val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xFFB8C7D9.toInt()
            strokeWidth = 0.8f
            pathEffect = DashPathEffect(floatArrayOf(3f, 3f), 0f)
        }
        var cy = startY + 12f
        repeat(count) {
            canvas.drawLine(left, cy, left + width, cy, linePaint)
            cy += gap
        }
        return cy - 8f
    }

    private fun drawRoundedRect(
        canvas: Canvas,
        rect: RectF,
        radius: Float,
        fillColor: Int,
        strokeColor: Int?,
        strokeWidth: Float = 1f
    ) {
        val p = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = fillColor
            style = Paint.Style.FILL
        }
        canvas.drawRoundRect(rect, radius, radius, p)
        if (strokeColor != null) {
            val sp = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = strokeColor
                style = Paint.Style.STROKE
                this.strokeWidth = strokeWidth
            }
            canvas.drawRoundRect(rect, radius, radius, sp)
        }
    }

    private fun drawRtlText(
        canvas: Canvas,
        text: String,
        x: Float,
        y: Float,
        width: Float,
        typeface: Typeface,
        textSize: Float,
        color: Int,
        maxLines: Int = 4
    ): Float {
        if (width <= 8f || text.isBlank()) return 0f
        val tp = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            this.typeface = typeface
            this.textSize = textSize
            this.color = color
        }
        val layout = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            StaticLayout.Builder.obtain(text, 0, text.length, tp, width.toInt())
                .setAlignment(Layout.Alignment.ALIGN_NORMAL)
                .setTextDirection(TextDirectionHeuristics.RTL)
                .setLineSpacing(1.5f, 1.12f)
                .setMaxLines(maxLines)
                .build()
        } else {
            @Suppress("DEPRECATION")
            StaticLayout(text, tp, width.toInt(), Layout.Alignment.ALIGN_NORMAL, 1.12f, 1.5f, false)
        }
        canvas.save()
        canvas.translate(x, y)
        layout.draw(canvas)
        canvas.restore()
        return layout.height.toFloat()
    }

    private fun drawCenterText(
        canvas: Canvas,
        text: String,
        rect: RectF,
        typeface: Typeface,
        textSize: Float,
        color: Int
    ) {
        val p = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.typeface = typeface
            this.textSize = textSize
            this.color = color
            textAlign = Paint.Align.CENTER
        }
        val fm = p.fontMetrics
        val baseline = rect.centerY() - (fm.ascent + fm.descent) / 2f
        canvas.drawText(text, rect.centerX(), baseline, p)
    }

    private fun drawCircularBitmap(canvas: Canvas, bmp: Bitmap?, cx: Float, cy: Float, radius: Float) {
        if (bmp == null) return
        val path = android.graphics.Path().apply { addCircle(cx, cy, radius, android.graphics.Path.Direction.CW) }
        canvas.save()
        canvas.clipPath(path)
        val dst = RectF(cx - radius, cy - radius, cx + radius, cy + radius)
        val srcSize = minOf(bmp.width, bmp.height)
        val srcX = (bmp.width - srcSize) / 2
        val srcY = (bmp.height - srcSize) / 2
        canvas.drawBitmap(bmp, Rect(srcX, srcY, srcX + srcSize, srcY + srcSize), dst, Paint(Paint.FILTER_BITMAP_FLAG))
        canvas.restore()
    }

    private fun drawFitBitmap(canvas: Canvas, bmp: Bitmap, dst: RectF) {
        val scale = minOf(dst.width() / bmp.width, dst.height() / bmp.height)
        val dw = bmp.width * scale
        val dh = bmp.height * scale
        val out = RectF(
            dst.centerX() - dw / 2f,
            dst.centerY() - dh / 2f,
            dst.centerX() + dw / 2f,
            dst.centerY() + dh / 2f
        )
        canvas.drawBitmap(bmp, null, out, Paint(Paint.FILTER_BITMAP_FLAG or Paint.ANTI_ALIAS_FLAG))
    }

    private fun decodeScaledBitmap(context: Context, resId: Int, maxDim: Int): Bitmap? {
        return runCatching {
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            BitmapFactory.decodeResource(context.resources, resId, bounds)
            var sample = 1
            while (bounds.outWidth / sample > maxDim * 2 || bounds.outHeight / sample > maxDim * 2) {
                sample *= 2
            }
            BitmapFactory.decodeResource(
                context.resources,
                resId,
                BitmapFactory.Options().apply { inSampleSize = sample }
            )
        }.getOrNull()
    }

    private fun toFaDigits(s: String): String {
        val fa = charArrayOf('۰', '۱', '۲', '۳', '۴', '۵', '۶', '۷', '۸', '۹')
        return buildString(s.length) {
            s.forEach { ch ->
                if (ch in '0'..'9') append(fa[ch - '0']) else append(ch)
            }
        }
    }
}
