package ru.sangel.common.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import ru.sangel.common.ui.theme.color.ExtendedColors
import ru.sangel.common.ui.theme.color.LocalExtendedColors
import ru.sangel.common.ui.theme.color.sangelDefaultThemeExtendedColors
import ru.sangel.common.ui.theme.color.sangelLightColorScheme
import ru.sangel.common.ui.theme.type.ExtendedTextStyles
import ru.sangel.common.ui.theme.type.LocalExtendedTextStyles
import ru.sangel.common.ui.theme.type.sangelDefaultThemeExtendedTextStyles

@Composable
fun SangelTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    SetupStatusBar(darkTheme)
    val colors = sangelLightColorScheme
    val shapes = sangelShapes

    CompositionLocalProvider(
        LocalExtendedColors provides sangelDefaultThemeExtendedColors(),
        LocalExtendedTextStyles provides sangelDefaultThemeExtendedTextStyles()
    ) {
        MaterialTheme(
            colorScheme = colors,
            shapes = shapes,
            content = content,
        )
    }
}

@Composable
expect fun SetupStatusBar(isDarkTheme: Boolean)

object SangelTheme {
    val colors: ExtendedColors @Composable get() = LocalExtendedColors.current
    val textStyles: ExtendedTextStyles @Composable get() = LocalExtendedTextStyles.current
}
