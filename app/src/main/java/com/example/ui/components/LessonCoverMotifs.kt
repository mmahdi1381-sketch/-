package com.example.ui.components

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private const val TWO_PI = (2.0 * PI).toFloat()

/**
 * Draws a subtle, seamless animated topic motif over a lesson's Yoozi illustration.
 * Uses integer harmonics of `t` in [0, 1) so the animation loops with zero jumps.
 */
fun DrawScope.drawLessonMotifOverlay(
    motif: LessonVisualMotif,
    t: Float,
    accent: Color,
    secondary: Color,
    phase: Float
) {
    val angle = (t + phase) * TWO_PI
    val w = size.width
    val h = size.height

    when (motif) {
        LessonVisualMotif.FRACTION_PIES -> {
            val c1 = Offset(w * 0.14f, h * (0.26f + 0.04f * sin(angle)))
            val r1 = h * 0.11f
            drawCircle(color = Color.White.copy(alpha = 0.25f), radius = r1, center = c1)
            drawArc(
                color = accent.copy(alpha = 0.72f),
                startAngle = (t * 360f) % 360f,
                sweepAngle = 210f,
                useCenter = true,
                topLeft = Offset(c1.x - r1, c1.y - r1),
                size = Size(r1 * 2f, r1 * 2f)
            )
            drawCircle(color = Color.White.copy(alpha = 0.7f), radius = r1, center = c1, style = Stroke(2f))
            drawSparkleStar(Offset(w * 0.88f, h * (0.22f + 0.03f * cos(angle))), h * 0.045f, secondary.copy(alpha = 0.85f))
        }

        LessonVisualMotif.RAINBOW_PRISM -> {
            val colors = listOf(
                Color(0xFFE53935), Color(0xFFFB8C00), Color(0xFFFDD835),
                Color(0xFF43A047), Color(0xFF1E88E5), Color(0xFF8E24AA)
            )
            val pulse = 0.88f + 0.12f * sin(angle)
            colors.forEachIndexed { i, c ->
                val inset = i * h * 0.025f
                drawArc(
                    color = c.copy(alpha = 0.34f * pulse),
                    startAngle = 195f,
                    sweepAngle = 150f,
                    useCenter = false,
                    topLeft = Offset(w * 0.04f + inset, h * 0.08f + inset),
                    size = Size(w * 0.92f - inset * 2f, h * 1.15f - inset * 2f),
                    style = Stroke(width = h * 0.022f)
                )
            }
            drawSparkleStar(Offset(w * 0.86f, h * 0.24f), h * 0.05f, Color.White.copy(alpha = 0.75f * pulse))
        }

        LessonVisualMotif.EARTH_ORBIT, LessonVisualMotif.CIRCLE_ORBIT -> {
            val center = Offset(w * 0.83f, h * 0.29f)
            val rx = h * 0.21f
            val ry = h * 0.11f
            drawOval(
                color = Color.White.copy(alpha = 0.55f),
                topLeft = Offset(center.x - rx, center.y - ry),
                size = Size(rx * 2f, ry * 2f),
                style = Stroke(2.2f)
            )
            drawCircle(color = accent.copy(alpha = 0.82f), radius = h * 0.055f, center = center)
            val moon = Offset(center.x + rx * cos(angle), center.y + ry * sin(angle))
            drawCircle(color = secondary.copy(alpha = 0.95f), radius = h * 0.03f, center = moon)
        }

        LessonVisualMotif.WATER_WAVES, LessonVisualMotif.RAIN_DROPS -> {
            if (motif == LessonVisualMotif.RAIN_DROPS) {
                for (i in 0 until 10) {
                    val fx = ((i * 0.11f + phase) % 1f) * w
                    val fy = ((t + i * 0.17f) % 1f) * h
                    drawLine(
                        color = Color.White.copy(alpha = 0.52f),
                        start = Offset(fx, fy),
                        end = Offset(fx - h * 0.04f, fy + h * 0.11f),
                        strokeWidth = 2.6f
                    )
                }
            } else {
                val path = Path()
                val baseY = h * 0.86f
                path.moveTo(0f, h)
                var x = 0f
                while (x <= w + 16f) {
                    val y = baseY + sin((x / w) * TWO_PI * 2f + angle) * (h * 0.035f)
                    path.lineTo(x, y)
                    x += 16f
                }
                path.lineTo(w, h)
                path.close()
                drawPath(path, color = secondary.copy(alpha = 0.34f))
                drawCircle(color = Color.White.copy(alpha = 0.45f), radius = h * 0.028f, center = Offset(w * 0.14f, h * (0.28f + 0.06f * sin(angle))))
                drawCircle(color = Color.White.copy(alpha = 0.35f), radius = h * 0.018f, center = Offset(w * 0.22f, h * (0.36f + 0.05f * cos(angle))))
            }
        }

        LessonVisualMotif.BAR_CHARTS, LessonVisualMotif.RATIO_PERCENT -> {
            val baseX = w * 0.07f
            val baseY = h * 0.52f
            val barW = w * 0.026f
            val heights = listOf(0.14f, 0.24f, 0.19f, 0.30f)
            heights.forEachIndexed { idx, baseH ->
                val anim = 0.72f + 0.28f * sin(angle + idx * 1.1f)
                val bh = h * baseH * anim
                drawRoundRect(
                    color = (if (idx % 2 == 0) accent else secondary).copy(alpha = 0.68f),
                    topLeft = Offset(baseX + idx * (barW + 6f), baseY - bh),
                    size = Size(barW, bh),
                    cornerRadius = CornerRadius(6f, 6f)
                )
            }
        }

        LessonVisualMotif.PROBABILITY_WHEEL, LessonVisualMotif.LAB_SPINNERS, LessonVisualMotif.WORK_GEARS -> {
            val c = Offset(w * 0.87f, h * 0.25f)
            val r = h * 0.11f
            rotate(degrees = (t * 360f) % 360f, pivot = c) {
                val slices = listOf(accent, secondary, Color(0xFF43A047), Color(0xFFE53935), Color(0xFF1E88E5), Color(0xFFFDD835))
                slices.forEachIndexed { i, col ->
                    drawArc(
                        color = col.copy(alpha = 0.65f),
                        startAngle = i * 60f,
                        sweepAngle = 60f,
                        useCenter = true,
                        topLeft = Offset(c.x - r, c.y - r),
                        size = Size(r * 2f, r * 2f)
                    )
                }
            }
            drawCircle(color = Color.White.copy(alpha = 0.85f), radius = r, center = c, style = Stroke(2.2f))
            drawCircle(color = Color.White, radius = r * 0.2f, center = c)
        }

        LessonVisualMotif.SYMMETRY_MIRROR -> {
            val cx = w * 0.5f
            drawLine(
                color = Color.White.copy(alpha = 0.45f + 0.25f * sin(angle)),
                start = Offset(cx, h * 0.08f),
                end = Offset(cx, h * 0.82f),
                strokeWidth = 2.5f
            )
            val off = w * (0.14f + 0.03f * sin(angle))
            val cy = h * 0.24f
            drawCircle(color = secondary.copy(alpha = 0.72f), radius = h * 0.045f, center = Offset(cx - off, cy))
            drawCircle(color = secondary.copy(alpha = 0.72f), radius = h * 0.045f, center = Offset(cx + off, cy))
        }

        LessonVisualMotif.POLYGONS_SHAPE, LessonVisualMotif.TILE_MOSAIC, LessonVisualMotif.ANGLES_PROTRACTOR -> {
            val c = Offset(w * 0.86f, h * 0.25f)
            val r = h * 0.11f
            rotate(degrees = (t * 360f) % 360f, pivot = c) {
                val starPath = Path()
                val pts = 8
                for (i in 0 until pts * 2) {
                    val rr = if (i % 2 == 0) r else r * 0.5f
                    val a = i * (PI / pts).toFloat()
                    val px = c.x + rr * cos(a)
                    val py = c.y + rr * sin(a)
                    if (i == 0) starPath.moveTo(px, py) else starPath.lineTo(px, py)
                }
                starPath.close()
                drawPath(starPath, color = secondary.copy(alpha = 0.48f))
                drawPath(starPath, color = Color.White.copy(alpha = 0.78f), style = Stroke(2f))
            }
        }

        LessonVisualMotif.VOLUME_CUBES, LessonVisualMotif.DECIMAL_GRID, LessonVisualMotif.PATTERNS_STEPS -> {
            for (i in 0 until 4) {
                val x = w * (0.08f + i * 0.055f)
                val y = h * (0.20f + 0.035f * sin(angle + i * 0.9f))
                val s = h * 0.075f
                drawRoundRect(
                    color = (if (i % 2 == 0) accent else secondary).copy(alpha = 0.45f),
                    topLeft = Offset(x, y),
                    size = Size(s, s),
                    cornerRadius = CornerRadius(6f, 6f)
                )
                drawRoundRect(
                    color = Color.White.copy(alpha = 0.65f),
                    topLeft = Offset(x, y),
                    size = Size(s, s),
                    cornerRadius = CornerRadius(6f, 6f),
                    style = Stroke(1.6f)
                )
            }
        }

        LessonVisualMotif.SIMPLE_MACHINES -> {
            val pivot = Offset(w * 0.16f, h * 0.30f)
            val tilt = sin(angle) * 14f
            rotate(degrees = tilt, pivot = pivot) {
                drawLine(
                    color = secondary.copy(alpha = 0.85f),
                    start = Offset(pivot.x - h * 0.16f, pivot.y),
                    end = Offset(pivot.x + h * 0.16f, pivot.y),
                    strokeWidth = 6f
                )
                drawCircle(color = accent.copy(alpha = 0.85f), radius = h * 0.04f, center = Offset(pivot.x - h * 0.14f, pivot.y - h * 0.04f))
                drawCircle(color = Color.White.copy(alpha = 0.85f), radius = h * 0.04f, center = Offset(pivot.x + h * 0.14f, pivot.y - h * 0.04f))
            }
            val tri = Path().apply {
                moveTo(pivot.x, pivot.y)
                lineTo(pivot.x - h * 0.05f, pivot.y + h * 0.08f)
                lineTo(pivot.x + h * 0.05f, pivot.y + h * 0.08f)
                close()
            }
            drawPath(tri, color = accent.copy(alpha = 0.9f))
        }

        LessonVisualMotif.FLOWERS_GIFT, LessonVisualMotif.FABLE_LEAVES, LessonVisualMotif.PLANT_SPROUT, LessonVisualMotif.ROOT_LEAF -> {
            for (i in 0 until 7) {
                val px = ((i * 0.16f + phase) % 1f) * w + sin(angle + i) * 14f
                val py = ((t * 0.9f + i * 0.18f) % 1f) * h
                val col = if (i % 2 == 0) secondary else accent
                rotate(degrees = (t * 180f + i * 47f) % 360f, pivot = Offset(px, py)) {
                    drawOval(
                        color = col.copy(alpha = 0.62f),
                        topLeft = Offset(px - 7f, py - 4f),
                        size = Size(14f, 8f)
                    )
                }
            }
        }

        LessonVisualMotif.LANTERNS_GLOW, LessonVisualMotif.SUN_CLOUDS -> {
            val sunCenter = Offset(w * 0.86f, h * 0.24f)
            val glowR = h * (0.14f + 0.03f * sin(angle))
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(secondary.copy(alpha = 0.62f), Color.Transparent),
                    center = sunCenter,
                    radius = glowR
                ),
                radius = glowR,
                center = sunCenter
            )
            drawSparkleStar(Offset(w * 0.12f, h * (0.24f + 0.03f * cos(angle))), h * 0.045f, secondary.copy(alpha = 0.88f))
            drawSparkleStar(Offset(w * 0.21f, h * (0.16f + 0.03f * sin(angle))), h * 0.03f, Color.White.copy(alpha = 0.85f))
        }

        LessonVisualMotif.MATTER_BUBBLES, LessonVisualMotif.SOIL_PARTICLES, LessonVisualMotif.POPULATION_DOTS -> {
            for (i in 0 until 8) {
                val cx = ((i * 0.13f + phase) % 0.92f + 0.04f) * w
                val cy = (1f - ((t + i * 0.15f) % 1f)) * h
                val rr = h * (0.018f + (i % 3) * 0.01f)
                drawCircle(color = (if (i % 2 == 0) secondary else Color.White).copy(alpha = 0.42f), radius = rr, center = Offset(cx, cy))
                drawCircle(color = Color.White.copy(alpha = 0.65f), radius = rr, center = Offset(cx, cy), style = Stroke(1.4f))
            }
        }

        LessonVisualMotif.COLOR_PALETTE, LessonVisualMotif.POTTERY_SWIRL -> {
            val swatches = listOf(Color(0xFFE53935), Color(0xFFFFB300), Color(0xFF43A047), Color(0xFF1E88E5), Color(0xFF8E24AA))
            swatches.forEachIndexed { idx, col ->
                val cx = w * (0.08f + idx * 0.045f)
                val cy = h * (0.22f + 0.04f * sin(angle + idx * 0.9f))
                drawCircle(color = col.copy(alpha = 0.72f), radius = h * 0.036f, center = Offset(cx, cy))
                drawCircle(color = Color.White.copy(alpha = 0.8f), radius = h * 0.036f, center = Offset(cx, cy), style = Stroke(1.6f))
            }
        }

        LessonVisualMotif.SENSORY_WAVES, LessonVisualMotif.BODY_MOTION, LessonVisualMotif.TRANSPORT_TRACK -> {
            val center = Offset(w * 0.13f, h * 0.28f)
            for (i in 0 until 3) {
                val p = (t + i * 0.33f) % 1f
                drawCircle(
                    color = secondary.copy(alpha = (1f - p) * 0.68f),
                    radius = h * (0.04f + p * 0.14f),
                    center = center,
                    style = Stroke(2.4f)
                )
            }
        }

        LessonVisualMotif.HEARTS_CONNECT, LessonVisualMotif.DOVES_PEACE -> {
            for (i in 0 until 4) {
                val x = w * (0.09f + i * 0.07f)
                val y = h * (0.22f + 0.05f * sin(angle + i * 1.4f))
                drawSparkleStar(Offset(x, y), h * 0.032f, Color.White.copy(alpha = 0.82f))
            }
            val glowX = w * (0.85f - 0.03f * sin(angle))
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(secondary.copy(alpha = 0.4f), Color.Transparent),
                    center = Offset(glowX, h * 0.24f),
                    radius = h * 0.16f
                ),
                radius = h * 0.16f,
                center = Offset(glowX, h * 0.24f)
            )
        }

        else -> {
            // Subtle floating sparkles & corner glow for stories, heroes, scholars, festivals, flags, theater, history
            for (i in 0 until 6) {
                val x = ((i * 0.17f + phase) % 0.9f + 0.05f) * w
                val y = ((0.14f + (i % 3) * 0.18f) + 0.04f * sin(angle + i * 1.3f)) * h
                val twinkle = 0.45f + 0.55f * ((sin(angle * 2f + i) + 1f) * 0.5f)
                val col = if (i % 2 == 0) secondary else Color.White
                drawSparkleStar(Offset(x, y), h * 0.036f * twinkle, col.copy(alpha = 0.88f * twinkle))
            }
        }
    }
}

private fun DrawScope.drawSparkleStar(center: Offset, radius: Float, color: Color) {
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        quadraticTo(center.x, center.y, center.x + radius, center.y)
        quadraticTo(center.x, center.y, center.x, center.y + radius)
        quadraticTo(center.x, center.y, center.x - radius, center.y)
        quadraticTo(center.x, center.y, center.x, center.y - radius)
        close()
    }
    drawPath(path, color = color)
}
