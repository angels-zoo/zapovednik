package ru.sangel.common.ui.theme.color

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

object FigmaColors {
    val s_green = Color(0xFF7C8C39)
    val s_red = Color(0xFFBB2E2E)

    val grey_light = Color(0xFFF3F3F3)
    val grey_symbols = Color(0xFF818181)
    val grey_dark = Color(0xFFE4E4E4)

    val minor_grey = Color(0xFF939191)

    val major_beige = Color(0xFFF6DAA0)
    val major_black = Color(0xFF1A1A1A)
    val major_green = Color(0xFFAEB884)
    val major_white = Color(0xFFFFFFFF)
    val major_yellow = Color(0xFFFDAA33)
    val major_brown = Color(0xFFDF723D)
    val fills_Quaternary = Color(0X14787880)
    val labels_tertiary = Color(0x4D3C3C43)
    val labels_secondary = Color(0x993C3C43)
}

@Immutable
data class ExtendedColors(
    val sGreen: Color,
    val sRed: Color,

    val greyLight: Color,
    val greySymbols: Color,
    val greyDark: Color,

    val minorGrey: Color,

    val majorBeige: Color,
    val majorBlack: Color,
    val majorGreen: Color,
    val majorWhite: Color,
    val majorYellow: Color,
    val majorBrown: Color,
    val fillsQuaternary: Color,
    val labelsTertiary: Color,
    val labelsSecondary: Color
)

val LocalExtendedColors = staticCompositionLocalOf<ExtendedColors> {
    error("no extended colors provided")
}

@Composable
fun sangelDefaultThemeExtendedColors(
    isDarkTheme: Boolean = isSystemInDarkTheme()
) : ExtendedColors = ExtendedColors(
    sGreen = FigmaColors.s_green,
    sRed = FigmaColors.s_red,

    greyLight = FigmaColors.grey_light,
    greySymbols = FigmaColors.grey_symbols,
    greyDark = FigmaColors.grey_dark,

    minorGrey = FigmaColors.minor_grey,

    majorBeige = FigmaColors.major_beige,
    majorBlack = FigmaColors.major_black,
    majorGreen = FigmaColors.major_green,
    majorWhite = FigmaColors.major_white,
    majorYellow = FigmaColors.major_yellow,
    majorBrown = FigmaColors.major_brown,
    fillsQuaternary = FigmaColors.fills_Quaternary,
    labelsTertiary = FigmaColors.labels_tertiary,
    labelsSecondary = FigmaColors.labels_secondary,
)

val sangelLightColorScheme = lightColorScheme(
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
