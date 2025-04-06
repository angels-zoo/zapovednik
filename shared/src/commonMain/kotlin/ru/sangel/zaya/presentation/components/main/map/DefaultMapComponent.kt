package ru.sangel.zaya.presentation.components.main.map

import com.arkivanov.decompose.ComponentContext
import kotlinx.coroutines.Dispatchers
import ru.sangel.zaya.data.map.MapRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultMapComponent(
    private val mapRepository: MapRepository,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.Main
) : MapComponent, BaseComponent(componentContext, coroutineContext) {

    override fun cameraToUser() {
        coroutineScope.launchWithExceptionHandler {
            mapRepository.moveCameraToUser()
        }
    }

    override fun plusZoom() = mapRepository.plusZoom()

    override fun minusZoom() = mapRepository.minusZoom()

    override fun onException(error: String?) {}
}
