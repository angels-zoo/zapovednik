package ru.sangel.zaya.ui.main.sos.common

import androidx.compose.ui.unit.dp

internal object SliderSpecs {

    object Thumb {
        val size = 60.dp
        val padding = 4.dp
    }

    object Track {
        val padding = 8.dp
        val cornerRadius = 42.dp
        val borderWidth = 2.dp

        const val COLOR_ANIMATION_LABEL = "slider_track_color_animation_label"
    }

    object Hint {
        val offset = 16.dp

        const val OFFSET_ANIMATION_LABEL = "slider_hint_offset_animation_label"
    }

    val velocityThreshold = 500.dp
    const val SNAP_THRESHOLD = 1.0f
    const val MAX_FULL_WIDTH = 1400
}
