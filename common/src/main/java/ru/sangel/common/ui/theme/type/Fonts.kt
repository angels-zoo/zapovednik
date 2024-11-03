package ru.sangel.common.ui.theme.type

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import ru.sangel.common.R

val sangelFontFamily =
    FontFamily(
        Font(R.font.aavanteltlight, FontWeight.Light),
        Font(R.font.aavanteltlight, FontWeight.Normal),
        Font(R.font.aavanteltdemibold, FontWeight.Bold),
        Font(R.font.aavanteltdemibold, FontWeight.Medium),
        Font(R.font.aavanteltdemibold, FontWeight.SemiBold),
    )

val interFontFamily = FontFamily(
    Font(R.font.inter_18pt_regular, FontWeight.Normal),
    Font(R.font.inter_18pt_semi_bold, FontWeight.SemiBold)
)