package ru.sangel.zaya.presentation.components

import com.arkivanov.decompose.ComponentContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import ru.sangel.zaya.presentation.utils.SnackbarController
import ru.sangel.zaya.presentation.utils.SnackbarEvent
import ru.sangel.zaya.presentation.utils.coroutineExceptionHandler
import kotlin.coroutines.CoroutineContext

abstract class BaseComponent(
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : ComponentContext by componentContext {

    val coroutineScope = CoroutineScope(SupervisorJob() + coroutineContext)

    private val exceptionHandler = coroutineExceptionHandler(::onException)

    /**
     * Поведение по умолчанию при исключении для компонентов - показ снекбара
     */
    open fun onException(error: String?) {
        coroutineScope.launch {
            SnackbarController.sendEvent(
                SnackbarEvent(
                    message = error ?: "Неизвестная ошибка",
                    action = null
                )
            )
        }
    }

    fun CoroutineScope.launchWithExceptionHandler(block: suspend CoroutineScope.() -> Unit) {
        launch(context = exceptionHandler, block = block)
    }
}
