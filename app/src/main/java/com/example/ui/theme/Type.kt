package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R

/**
 * Official Panjomestan offline Persian typography pairing (100% bundled local TTFs, zero internet):
 * - Lalezar (Version 1.004, SIL OFL, 908 glyphs): ALL main/secondary titles, card titles, headers,
 *   and game titles. Mapped across weights to avoid distorted faux-bold rendering.
 * - Vazirmatn (v33.003, SIL OFL, 811 glyphs): ALL long texts, questions, explanations, options,
 *   buttons, chips, Persian/Latin tabular numerals, and math expressions.
 */
val LalezarFontFamily = FontFamily(
    Font(R.font.lalezar, FontWeight.Normal),
    Font(R.font.lalezar, FontWeight.Medium),
    Font(R.font.lalezar, FontWeight.SemiBold),
    Font(R.font.lalezar, FontWeight.Bold),
    Font(R.font.lalezar, FontWeight.ExtraBold)
)

val VazirmatnFontFamily = FontFamily(
    Font(R.font.vazirmatn, FontWeight.Normal),
    Font(R.font.vazirmatn_medium, FontWeight.Medium),
    Font(R.font.vazirmatn_bold, FontWeight.SemiBold),
    Font(R.font.vazirmatn_bold, FontWeight.Bold),
    Font(R.font.vazirmatn_extrabold, FontWeight.ExtraBold)
)

// Aliases kept for backwards compatibility with any existing imports.
val BalooPersianFontFamily: FontFamily = VazirmatnFontFamily
val YekanFontFamily: FontFamily = VazirmatnFontFamily
val MathNumberFontFamily: FontFamily = VazirmatnFontFamily

fun buildPanjomestanTypography(fontScaleMultiplier: Float = 1f): Typography {
    fun s(size: Int) = (size * fontScaleMultiplier).sp
    return Typography(
        // ── Main & Secondary Titles, Headers, Card Titles, Game Titles (Lalezar) ──
        displayLarge = TextStyle(
            fontFamily = LalezarFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(36),
            lineHeight = s(46),
            fontFeatureSettings = "tnum"
        ),
        displayMedium = TextStyle(
            fontFamily = LalezarFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(32),
            lineHeight = s(42),
            fontFeatureSettings = "tnum"
        ),
        displaySmall = TextStyle(
            fontFamily = LalezarFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(28),
            lineHeight = s(38),
            fontFeatureSettings = "tnum"
        ),
        headlineLarge = TextStyle(
            fontFamily = LalezarFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(27),
            lineHeight = s(37),
            fontFeatureSettings = "tnum"
        ),
        headlineMedium = TextStyle(
            fontFamily = LalezarFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(24),
            lineHeight = s(34),
            fontFeatureSettings = "tnum"
        ),
        headlineSmall = TextStyle(
            fontFamily = LalezarFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(21),
            lineHeight = s(31),
            fontFeatureSettings = "tnum"
        ),
        titleLarge = TextStyle(
            fontFamily = LalezarFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(20),
            lineHeight = s(30),
            fontFeatureSettings = "tnum"
        ),
        titleMedium = TextStyle(
            fontFamily = LalezarFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(17),
            lineHeight = s(27),
            fontFeatureSettings = "tnum"
        ),
        titleSmall = TextStyle(
            fontFamily = LalezarFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(15),
            lineHeight = s(24),
            fontFeatureSettings = "tnum"
        ),

        // ── Body Texts, Questions, Explanations, Options & Buttons (Vazirmatn) ──
        bodyLarge = TextStyle(
            fontFamily = VazirmatnFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(15),
            lineHeight = s(27),
            fontFeatureSettings = "tnum"
        ),
        bodyMedium = TextStyle(
            fontFamily = VazirmatnFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(14),
            lineHeight = s(24),
            fontFeatureSettings = "tnum"
        ),
        bodySmall = TextStyle(
            fontFamily = VazirmatnFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(12),
            lineHeight = s(21),
            fontFeatureSettings = "tnum"
        ),
        labelLarge = TextStyle(
            fontFamily = VazirmatnFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = s(14),
            lineHeight = s(22),
            fontFeatureSettings = "tnum"
        ),
        labelMedium = TextStyle(
            fontFamily = VazirmatnFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = s(12),
            lineHeight = s(18),
            fontFeatureSettings = "tnum"
        ),
        labelSmall = TextStyle(
            fontFamily = VazirmatnFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = s(11),
            lineHeight = s(16),
            fontFeatureSettings = "tnum"
        )
    )
}

val AppTypography = buildPanjomestanTypography()
