package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

private val PanjomestanLightColorScheme = lightColorScheme(
    primary = DeepBlue,
    onPrimary = PureWhite,
    primaryContainer = SubjectMathBg,
    onPrimaryContainer = DeepBlueDark,
    secondary = Turquoise,
    onSecondary = PureWhite,
    secondaryContainer = TurquoiseSoft,
    onSecondaryContainer = DeepBlue,
    tertiary = AdventureOrange,
    onTertiary = PureWhite,
    tertiaryContainer = AdventureOrangeSoft,
    onTertiaryContainer = TextPrimary,
    background = WarmCream,
    onBackground = TextPrimary,
    surface = PureWhite,
    onSurface = TextPrimary,
    surfaceVariant = WarmCreamDark,
    onSurfaceVariant = TextSecondary,
    outline = BorderSoft,
    error = ErrorCoral,
    onError = PureWhite,
    errorContainer = ErrorCoralSoft,
    onErrorContainer = ErrorCoral
)

@Composable
fun PanjomestanTheme(
    largeText: Boolean = false,
    content: @Composable () -> Unit
) {
    val typography = buildPanjomestanTypography(if (largeText) 1.12f else 1.0f)
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(
            colorScheme = PanjomestanLightColorScheme,
            typography = typography,
            shapes = PanjomestanShapes,
            content = content
        )
    }
}
