package ru.sangel.zaya.presentation.components.main.map

import com.arkivanov.decompose.ComponentContext
import kotlinx.coroutines.Dispatchers
import ru.sangel.zaya.domain.map.MapUseCase
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultMapComponent(
    private val mapUseCase: MapUseCase,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.Main
) : MapComponent, BaseComponent(componentContext, coroutineContext) {

    override fun cameraToUser() {
        coroutineScope.launchWithExceptionHandler {
            mapUseCase.moveCameraToUser()
        }
    }

    override fun plusZoom() = mapUseCase.plusZoom()

    override fun minusZoom() = mapUseCase.minusZoom()

    override fun onException(error: String?) {}
}
