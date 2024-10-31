package ru.sangel.common.ui.theme.type

import android.annotation.SuppressLint
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import ru.sangel.common.ui.theme.color.FigmaColors

@SuppressLint("ComposableNaming")
@Composable
fun SangelTypography() = Typography(
    bodyMedium = MaterialTheme.typography.bodyMedium.merge(fontFamily = SangelFontFamily),
    titleSmall = MaterialTheme.typography.titleSmall.merge(fontFamily = SangelFontFamily),
    labelSmall = MaterialTheme.typography.labelSmall.merge(fontFamily = SangelFontFamily),
    labelLarge = MaterialTheme.typography.labelLarge.merge(fontFamily = SangelFontFamily),
    titleMedium = MaterialTheme.typography.titleMedium.merge(fontFamily = SangelFontFamily),
    displayLarge = MaterialTheme.typography.displayLarge.merge(fontFamily = SangelFontFamily),
    displayMedium = MaterialTheme.typography.displayMedium.merge(fontFamily = SangelFontFamily),
    displaySmall = MaterialTheme.typography.displaySmall.merge(fontFamily = SangelFontFamily),
    headlineSmall = MaterialTheme.typography.headlineSmall.merge(fontFamily = SangelFontFamily),
    headlineMedium = MaterialTheme.typography.headlineMedium.merge(fontFamily = SangelFontFamily),
    headlineLarge = MaterialTheme.typography.headlineLarge.merge(fontFamily = SangelFontFamily),
    bodyLarge = MaterialTheme.typography.bodyLarge.merge(fontFamily = SangelFontFamily),
    bodySmall = MaterialTheme.typography.bodySmall.merge(fontFamily = SangelFontFamily),
    labelMedium = MaterialTheme.typography.labelMedium.merge(fontFamily = SangelFontFamily),
    titleLarge = MaterialTheme.typography.titleLarge
        .merge(fontFamily = SangelFontFamily)
        .merge(TextStyle(fontWeight = FontWeight.Bold))
)

object FigmaTextStyles {
    val body_txt_inter = TextStyle(
        fontSize = 16.sp,
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.SemiBold,
        color = FigmaColors.major_white
    )
    val minor_txt_inter = TextStyle(
        fontSize = 16.sp,
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.Light,
        color = FigmaColors.major_black
    )
}

@Immutable
data class ExtendedTextStyles(
    val bodyTxtInter: TextStyle,
    val minorTxtInter: TextStyle
)

val LocalExtendedTextStyles = staticCompositionLocalOf<ExtendedTextStyles> {
    error("no extended text styles provided")
}

@SuppressLint("ComposableNaming")
@Composable
fun SangelDefaultThemeExtendedTextStyles() : ExtendedTextStyles = ExtendedTextStyles(
    bodyTxtInter = FigmaTextStyles.body_txt_inter,
    minorTxtInter = FigmaTextStyles.minor_txt_inter
)