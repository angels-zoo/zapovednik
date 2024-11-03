package ru.sangel.common.ui.theme.type

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import ru.sangel.common.ui.theme.color.FigmaColors

@Composable
fun sangelTypography() = Typography(
    bodyMedium = MaterialTheme.typography.bodyMedium.merge(fontFamily = sangelFontFamily),
    titleSmall = MaterialTheme.typography.titleSmall.merge(fontFamily = sangelFontFamily),
    labelSmall = MaterialTheme.typography.labelSmall.merge(fontFamily = sangelFontFamily),
    labelLarge = MaterialTheme.typography.labelLarge.merge(fontFamily = sangelFontFamily),
    titleMedium = MaterialTheme.typography.titleMedium.merge(fontFamily = sangelFontFamily),
    displayLarge = MaterialTheme.typography.displayLarge.merge(fontFamily = sangelFontFamily),
    displayMedium = MaterialTheme.typography.displayMedium.merge(fontFamily = sangelFontFamily),
    displaySmall = MaterialTheme.typography.displaySmall.merge(fontFamily = sangelFontFamily),
    headlineSmall = MaterialTheme.typography.headlineSmall.merge(fontFamily = sangelFontFamily),
    headlineMedium = MaterialTheme.typography.headlineMedium.merge(fontFamily = sangelFontFamily),
    headlineLarge = MaterialTheme.typography.headlineLarge.merge(fontFamily = sangelFontFamily),
    bodyLarge = MaterialTheme.typography.bodyLarge.merge(fontFamily = sangelFontFamily),
    bodySmall = MaterialTheme.typography.bodySmall.merge(fontFamily = sangelFontFamily),
    labelMedium = MaterialTheme.typography.labelMedium.merge(fontFamily = sangelFontFamily),
    titleLarge = MaterialTheme.typography.titleLarge
        .merge(fontFamily = sangelFontFamily)
        .merge(TextStyle(fontWeight = FontWeight.Bold))
)

object FigmaTextStyles {
    val body_txt_inter = TextStyle(
        fontSize = 16.sp,
        fontFamily = interFontFamily,
        fontWeight = FontWeight.SemiBold,
        color = FigmaColors.major_white
    )
    val minor_txt_inter = TextStyle(
        fontSize = 16.sp,
        fontFamily = interFontFamily,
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

@Composable
fun sangelDefaultThemeExtendedTextStyles() : ExtendedTextStyles = ExtendedTextStyles(
    bodyTxtInter = FigmaTextStyles.body_txt_inter,
    minorTxtInter = FigmaTextStyles.minor_txt_inter
)