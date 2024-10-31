package ru.sangel.common.ui.theme.color

import android.annotation.SuppressLint
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

object FigmaColors {
    val major_green = Color(0xFFAEB884)
    val s_green = Color(0xFF7C8C39)
    val s_red = Color(0xFFBB2E2E)
    val major_black = Color(0xFF1A1A1A)
    val minor_grey = Color(0xFF939191)
    val major_white = Color(0xFFFFFFFF)
}

@Immutable
data class ExtendedColors(
    val majorGreen: Color,
    val sGreen: Color,
    val sRed: Color,
    val majorBlack: Color,
    val minorGrey: Color,
    val majorWhite: Color
)

val LocalExtendedColors = staticCompositionLocalOf<ExtendedColors> {
    error("no extended colors provided")
}

@SuppressLint("ComposableNaming")
@Composable
fun SangelDefaultThemeExtendedColors(
    isDarkTheme: Boolean = isSystemInDarkTheme()
) : ExtendedColors = ExtendedColors(
    majorGreen = FigmaColors.major_green,
    sGreen = FigmaColors.s_green,
    sRed = FigmaColors.s_red,
    majorBlack = FigmaColors.major_black,
    minorGrey = FigmaColors.minor_grey,
    majorWhite = FigmaColors.major_white
)

val SangelLightColorScheme = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    secondaryContainer = secondaryContainerLight,
    onSecondaryContainer = onSecondaryContainerLight,
    tertiary = tertiaryLight,
    onTertiary = onTertiaryLight,
    tertiaryContainer = tertiaryContainerLight,
    onTertiaryContainer = onTertiaryContainerLight,
    error = errorLight,
    onError = onErrorLight,
    errorContainer = errorContainerLight,
    onErrorContainer = onErrorContainerLight,
    background = backgroundLight,
    onBackground = onBackgroundLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight,
    surfaceVariant = surfaceVariantLight,
    onSurfaceVariant = onSurfaceVariantLight,
    outline = outlineLight,
    outlineVariant = outlineVariantLight,
    scrim = scrimLight,
    inverseSurface = inverseSurfaceLight,
    inverseOnSurface = inverseOnSurfaceLight,
    inversePrimary = inversePrimaryLight,
    surfaceDim = surfaceDimLight,
    surfaceBright = surfaceBrightLight,
    surfaceContainerLowest = surfaceContainerLowestLight,
    surfaceContainerLow = surfaceContainerLowLight,
    surfaceContainer = surfaceContainerLight,
    surfaceContainerHigh = surfaceContainerHighLight,
    surfaceContainerHighest = surfaceContainerHighestLight,
)