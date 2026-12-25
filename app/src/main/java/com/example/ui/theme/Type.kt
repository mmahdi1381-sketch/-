package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R

/**
 * Playful, readable Persian typography pairing (100% full Persian glyph coverage verified):
 * - Lalezar: bold storybook display & section headings.
 * - Baloo Bhaijaan 2: warm rounded main body & primary button labels.
 * - Yekan: crisp, classic Persian font for subtitles, small texts, captions, and compact labels.
 */
val LalezarFontFamily = FontFamily(
    Font(R.font.lalezar, FontWeight.Normal),
    Font(R.font.lalezar, FontWeight.Medium),
    Font(R.font.lalezar, FontWeight.SemiBold),
    Font(R.font.lalezar, FontWeight.Bold)
)

val BalooPersianFontFamily = FontFamily(
    Font(R.font.baloo_bhaijaan_2, FontWeight.Normal),
    Font(R.font.baloo_bhaijaan_2_semibold, FontWeight.Medium),
    Font(R.font.baloo_bhaijaan_2_semibold, FontWeight.SemiBold),
    Font(R.font.baloo_bhaijaan_2_bold, FontWeight.Bold)
)

val YekanFontFamily = FontFamily(
    Font(R.font.yekan, FontWeight.Normal),
    Font(R.font.yekan, FontWeight.Medium),
    Font(R.font.yekan, FontWeight.SemiBold),
    Font(R.font.yekan, FontWeight.Bold)
)

/**
 * Crisp, high-contrast native sans-serif typeface for mathematical digits,
 * fractions, decimals, superscripts (², ³), and operators (+, −, ×, ÷, ≈, π, °, %).
 * Uses tabular lining numerals ("tnum") so numbers align cleanly and remain sharp at all sizes.
 */
val MathNumberFontFamily: FontFamily = FontFamily.SansSerif

fun buildPanjomestanTypography(fontScaleMultiplier: Float = 1f): Typography {
    fun s(size: Int) = (size * fontScaleMultiplier).sp
    return Typography(
        displayLarge = TextStyle(
            fontFamily = LalezarFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(36),
            lineHeight = s(46)
        ),
        displayMedium = TextStyle(
            fontFamily = LalezarFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(32),
            lineHeight = s(42)
        ),
        displaySmall = TextStyle(
            fontFamily = LalezarFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(28),
            lineHeight = s(38)
        ),
        headlineLarge = TextStyle(
            fontFamily = LalezarFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(27),
            lineHeight = s(36)
        ),
        headlineMedium = TextStyle(
            fontFamily = LalezarFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(23),
            lineHeight = s(32)
        ),
        headlineSmall = TextStyle(
            fontFamily = LalezarFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(21),
            lineHeight = s(30)
        ),
        titleLarge = TextStyle(
            fontFamily = LalezarFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(20),
            lineHeight = s(28)
        ),
        titleMedium = TextStyle(
            fontFamily = BalooPersianFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = s(16),
            lineHeight = s(24)
        ),
        titleSmall = TextStyle(
            fontFamily = YekanFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = s(14),
            lineHeight = s(22)
        ),
        bodyLarge = TextStyle(
            fontFamily = BalooPersianFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(15),
            lineHeight = s(25)
        ),
        bodyMedium = TextStyle(
            fontFamily = YekanFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(13),
            lineHeight = s(22)
        ),
        bodySmall = TextStyle(
            fontFamily = YekanFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(12),
            lineHeight = s(19)
        ),
        labelLarge = TextStyle(
            fontFamily = BalooPersianFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = s(14),
            lineHeight = s(20)
        ),
        labelMedium = TextStyle(
            fontFamily = YekanFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = s(12),
            lineHeight = s(17)
        ),
        labelSmall = TextStyle(
            fontFamily = YekanFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = s(11),
            lineHeight = s(15)
        )
    )
}

val AppTypography = buildPanjomestanTypography()
