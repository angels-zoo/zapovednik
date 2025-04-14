package ru.sangel.zaya.presentation.components.main.map

import com.arkivanov.decompose.ComponentContext
import kotlinx.coroutines.Dispatchers
import ru.sangel.zaya.domain.map.MapCameraActions
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultMapComponent(
    private val mapCameraActions: MapCameraActions,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.Main
) : MapComponent, BaseComponent(componentContext, coroutineContext) {

    override fun cameraToUser() {
        coroutineScope.launchWithExceptionHandler {
            mapCameraActions.moveCameraToUser()
        }
    }

    override fun plusZoom() = mapCameraActions.plusZoom()

    override fun minusZoom() = mapCameraActions.minusZoom()
    override fun getUser(id: String) {
//        TODO("Not yet implemented")
    }

    override fun onException(error: String?) {}
}
