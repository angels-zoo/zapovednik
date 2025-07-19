package ru.sangel.common.ui.theme.type

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import ru.sangel.common.ui.theme.color.FigmaColors

object FigmaTextStyles {
    val minor_txt = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal,
        color = FigmaColors.minor_grey
    )
    val body_txt = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.SemiBold,
        color = FigmaColors.major_black
    )
    val header = TextStyle(
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = FigmaColors.major_black
    )
    val for_comments = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal,
        color = FigmaColors.major_black
    )
    val subtitle = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.Medium,
        color = FigmaColors.grey_symbols
    )
    val title = TextStyle(
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold,
        color = FigmaColors.major_black
    )
    val caption1R = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.Normal,
        color = FigmaColors.major_black
    )
}

@Immutable
data class ExtendedTextStyles(
    val minorTxt: TextStyle,
    val bodyTxt: TextStyle,
    val header: TextStyle,
    val forComments: TextStyle,
    val subtitle: TextStyle,
    val title: TextStyle,
    val caption1R: TextStyle,
)

val LocalExtendedTextStyles = staticCompositionLocalOf<ExtendedTextStyles> {
    error("no extended text styles provided")
}

@Composable
fun sangelDefaultThemeExtendedTextStyles() : ExtendedTextStyles = ExtendedTextStyles(
    minorTxt = FigmaTextStyles.minor_txt,
    bodyTxt = FigmaTextStyles.body_txt,
    header = FigmaTextStyles.header,
    forComments = FigmaTextStyles.for_comments,
    subtitle = FigmaTextStyles.subtitle,
    title = FigmaTextStyles.title,
    caption1R = FigmaTextStyles.caption1R,
)