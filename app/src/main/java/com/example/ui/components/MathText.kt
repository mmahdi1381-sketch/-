package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.MathNumberFontFamily
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SubjectMathBg
import com.example.ui.theme.Turquoise

private fun mathTextStyle(
    color: Color,
    fontSize: TextUnit,
    fontWeight: FontWeight = FontWeight.Bold,
    lineHeight: TextUnit = (fontSize.value * 1.25f).sp
): TextStyle = TextStyle(
    fontFamily = MathNumberFontFamily,
    fontWeight = fontWeight,
    fontSize = fontSize,
    lineHeight = lineHeight,
    letterSpacing = 0.4.sp,
    fontFeatureSettings = "tnum",
    color = color
)

/**
 * Structured representation of a mathematical expression that MUST render LTR
 * according to standard mathematical notation (with real stacked fractions!).
 *
 * Supported tokens in [expression]:
 * - Fractions: `[a/b]` renders a stacked fraction bar (a over b).
 * - Whole + fraction: `[2 1/3]` renders mixed number `2` beside stacked `1/3`.
 * - Squared/cubed units or powers: rendered directly with Unicode superscripts `²`, `³`.
 * - Operators: `+`, `−`, `×`, `÷`, `=`, `<`, `>`, `(`, `)`, `[`, `]`, `%`, `.`.
 */
@Composable
fun MathExpressionCard(
    expression: String,
    modifier: Modifier = Modifier,
    captionFa: String? = null,
    backgroundColor: Color = SubjectMathBg.copy(alpha = 0.78f),
    borderColor: Color = Turquoise.copy(alpha = 0.4f),
    textColor: Color = DeepBlue,
    fontSize: TextUnit = 20.sp
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = backgroundColor,
        border = BorderStroke(1.25.dp, borderColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (!captionFa.isNullOrBlank()) {
                Text(
                    text = captionFa.toPersianDigits(),
                    style = MaterialTheme.typography.labelSmall,
                    color = textColor.copy(alpha = 0.8f),
                    textAlign = TextAlign.Center
                )
            }
            val lines = expression.split("|").map { it.trim() }.filter { it.isNotEmpty() }
            lines.forEach { line ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    contentAlignment = Alignment.Center
                ) {
                    MathFormulaRow(
                        expression = line,
                        color = textColor,
                        fontSize = fontSize
                    )
                }
            }
        }
    }
}

/**
 * Renders a mathematical formula strictly in LTR direction with real stacked fractions
 * and crisp tabular numerals.
 * Example input: "[1/2] + [1/4] = [3/4]" or "(8 × 5) ÷ 2 = 20 cm²"
 */
@Composable
fun MathFormulaRow(
    expression: String,
    modifier: Modifier = Modifier,
    color: Color = DeepBlue,
    fontSize: TextUnit = 18.sp,
    usePersianDigits: Boolean = true
) {
    val tokens = tokenizeMathExpression(expression)
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Row(
            modifier = modifier,
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally)
        ) {
            tokens.forEach { token ->
                when (token) {
                    is MathToken.Fraction -> {
                        val num = if (usePersianDigits) token.numerator.toPersianDigits() else token.numerator
                        val den = if (usePersianDigits) token.denominator.toPersianDigits() else token.denominator
                        StackedFraction(
                            numerator = num,
                            denominator = den,
                            color = color,
                            fontSize = (fontSize.value * 0.88f).sp
                        )
                    }

                    is MathToken.MixedNumber -> {
                        val whole = if (usePersianDigits) token.whole.toPersianDigits() else token.whole
                        val num = if (usePersianDigits) token.numerator.toPersianDigits() else token.numerator
                        val den = if (usePersianDigits) token.denominator.toPersianDigits() else token.denominator
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = whole,
                                style = mathTextStyle(color = color, fontSize = fontSize)
                            )
                            StackedFraction(
                                numerator = num,
                                denominator = den,
                                color = color,
                                fontSize = (fontSize.value * 0.86f).sp
                            )
                        }
                    }

                    is MathToken.Text -> {
                        val display = if (usePersianDigits) token.value.toPersianDigits() else token.value
                        Text(
                            text = display,
                            style = mathTextStyle(color = color, fontSize = fontSize)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun StackedFraction(
    numerator: String,
    denominator: String,
    color: Color = DeepBlue,
    fontSize: TextUnit = 16.sp
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
        modifier = Modifier.widthIn(min = 28.dp)
    ) {
        Text(
            text = numerator,
            style = mathTextStyle(
                color = color,
                fontSize = fontSize,
                lineHeight = (fontSize.value * 1.15f).sp
            ),
            textAlign = TextAlign.Center
        )
        Box(
            modifier = Modifier
                .widthIn(min = 28.dp)
                .fillMaxWidth()
                .height(2.25.dp)
                .background(color, RoundedCornerShape(2.dp))
        )
        Text(
            text = denominator,
            style = mathTextStyle(
                color = color,
                fontSize = fontSize,
                lineHeight = (fontSize.value * 1.15f).sp
            ),
            textAlign = TextAlign.Center
        )
    }
}

/**
 * Renders a quiz/exercise option smoothly: if it contains `[a/b]` or numeric/math content,
 * displays it inside an LTR formula row with stacked fractions and crisp tabular numerals!
 */
@Composable
fun SmartOptionLabel(
    text: String,
    color: Color = DeepBlue,
    isBold: Boolean = false
) {
    if (text.contains("[") && text.contains("/") && text.contains("]")) {
        MathFormulaRow(
            expression = text,
            color = color,
            fontSize = 17.sp
        )
    } else if (looksLikePureMathExpression(text)) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Text(
                text = text.toPersianDigits(),
                style = mathTextStyle(
                    color = color,
                    fontSize = 16.5.sp,
                    fontWeight = if (isBold) FontWeight.ExtraBold else FontWeight.Bold
                )
            )
        }
    } else {
        Text(
            text = text.toPersianDigits(),
            style = MaterialTheme.typography.bodyMedium.copy(
                fontFeatureSettings = "tnum"
            ),
            color = color,
            fontWeight = if (isBold) FontWeight.Bold else FontWeight.Medium
        )
    }
}

/**
 * Lightweight inline chip for showing formulas cleanly inside cards.
 */
@Composable
fun MathPillBadge(
    expression: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = PureWhite,
        border = BorderStroke(1.dp, Turquoise.copy(alpha = 0.4f))
    ) {
        MathFormulaRow(
            expression = expression,
            color = DeepBlue,
            fontSize = 15.sp,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        )
    }
}

private fun looksLikePureMathExpression(text: String): Boolean {
    if (text.isBlank()) return false
    val hasPersianLetter = text.any { it in '\u0621'..'\u064A' || it in listOf('پ', 'چ', 'ژ', 'گ', 'ک', 'ی') }
    if (hasPersianLetter) return false
    val hasDigit = text.any { it in '0'..'9' || it in '۰'..'۹' }
    val hasMathSign = text.any { it in listOf('+', '−', '-', '×', '÷', '=', '<', '>', '²', '³', '%', '/', '°', '≈') }
    return hasDigit || hasMathSign
}

private sealed class MathToken {
    data class Text(val value: String) : MathToken()
    data class Fraction(val numerator: String, val denominator: String) : MathToken()
    data class MixedNumber(val whole: String, val numerator: String, val denominator: String) : MathToken()
}

private val bracketFractionRegex = Regex("""\[(?:(\d+|[۰-۹]+)\s+)?([^/\[\]]+)/([^\[\]]+)]""")

private fun tokenizeMathExpression(input: String): List<MathToken> {
    val result = mutableListOf<MathToken>()
    var lastIndex = 0
    for (match in bracketFractionRegex.findAll(input)) {
        if (match.range.first > lastIndex) {
            val before = input.substring(lastIndex, match.range.first).trim()
            if (before.isNotEmpty()) result.add(MathToken.Text(before))
        }
        val whole = match.groupValues[1].trim()
        val num = match.groupValues[2].trim()
        val den = match.groupValues[3].trim()
        if (whole.isNotEmpty()) {
            result.add(MathToken.MixedNumber(whole, num, den))
        } else {
            result.add(MathToken.Fraction(num, den))
        }
        lastIndex = match.range.last + 1
    }
    if (lastIndex < input.length) {
        val tail = input.substring(lastIndex).trim()
        if (tail.isNotEmpty()) result.add(MathToken.Text(tail))
    }
    return result
}
