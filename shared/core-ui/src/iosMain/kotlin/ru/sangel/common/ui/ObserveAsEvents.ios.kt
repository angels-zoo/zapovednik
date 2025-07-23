package ru.sangel.common.ui

import androidx.compose.runtime.Composable
import kotlinx.coroutines.flow.Flow

@Composable
actual fun <T> ObserveAsEvents(
    flow: Flow<T>,
    keyToRelaunchCollection: Any?,
    onEvent: (T) -> Unit,
) {
    TODO("Not yet implemented")
}
