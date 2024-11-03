package ru.sangel.common.ui.theme.type

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import ru.sangel.common.ui.theme.color.FigmaColors

object FigmaTextStyles {
    val body_txt_inter = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.SemiBold,
        color = FigmaColors.major_white
    )
    val minor_txt_inter = TextStyle(
        fontSize = 16.sp,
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