package ru.sangel.zaya.presentation.components.main.map

import com.arkivanov.decompose.ComponentContext
import kotlinx.coroutines.Dispatchers
import ru.sangel.zaya.domain.map.map_actions.MapActions
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultMapComponent(
    private val mapActions: MapActions,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.Main
) : MapComponent, BaseComponent(componentContext, coroutineContext) {

    override fun cameraToUser() {
        coroutineScope.launchWithExceptionHandler {
            mapActions.moveCameraToUser()
        }
    }

    override fun plusZoom() = mapActions.plusZoom()

    override fun minusZoom() = mapActions.minusZoom()

    override fun getUser(id: String) {
//        TODO("Not yet implemented")
    }

    override fun onException(error: String?) {}
}
