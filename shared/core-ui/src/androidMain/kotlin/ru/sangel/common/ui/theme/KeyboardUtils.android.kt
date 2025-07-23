package ru.sangel.common.ui.theme

import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.imeAnimationTarget
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalDensity

private const val CLOSING_KEYBOARD_TARGET_HEIGHT = 0

@OptIn(ExperimentalLayoutApi::class)
@Composable
actual fun keyboardOpenOrOpening(): Boolean =
    WindowInsets.imeAnimationTarget.getBottom(LocalDensity.current) != CLOSING_KEYBOARD_TARGET_HEIGHT
