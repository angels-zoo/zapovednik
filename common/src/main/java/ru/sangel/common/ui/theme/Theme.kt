package ru.sangel.common.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import ru.sangel.common.ui.theme.color.ExtendedColors
import ru.sangel.common.ui.theme.color.LocalExtendedColors
import ru.sangel.common.ui.theme.color.SangelLightColorScheme
import ru.sangel.common.ui.theme.color.SangelDefaultThemeExtendedColors
import ru.sangel.common.ui.theme.type.ExtendedTextStyles
import ru.sangel.common.ui.theme.type.LocalExtendedTextStyles
import ru.sangel.common.ui.theme.type.SangelDefaultThemeExtendedTextStyles
import ru.sangel.common.ui.theme.type.SangelTypography

@Composable
fun SangelTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }
    val colors = SangelLightColorScheme
    val shapes = SangelShapes
    val typography = SangelTypography()

    CompositionLocalProvider(
        LocalExtendedColors provides SangelDefaultThemeExtendedColors(),
        LocalExtendedTextStyles provides SangelDefaultThemeExtendedTextStyles()
    ) {
        MaterialTheme(
            colorScheme = colors,
            typography = typography,
            shapes = shapes,
            content = content,
        )
    }
}

object SangelTheme {
    val colors: ExtendedColors @Composable get() = LocalExtendedColors.current
    val textStyles: ExtendedTextStyles @Composable get() = LocalExtendedTextStyles.current
}
