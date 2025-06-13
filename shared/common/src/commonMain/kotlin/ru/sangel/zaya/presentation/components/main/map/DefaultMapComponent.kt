package ru.sangel.zaya.presentation.components.main.map

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.slot.ChildSlot
import com.arkivanov.decompose.router.slot.SlotNavigation
import com.arkivanov.decompose.router.slot.activate
import com.arkivanov.decompose.router.slot.childSlot
import com.arkivanov.decompose.router.slot.dismiss
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import kotlinx.coroutines.Dispatchers
import kotlinx.serialization.Serializable
import ru.sangel.zaya.domain.map.map_actions.MapActions
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultMapComponent(
    private val mapActions: MapActions,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.Main
) : MapComponent, BaseComponent(componentContext, coroutineContext) {

    private val slotNavigation = SlotNavigation<MapConfig>()
    override val helpVictimDialogSlot: Value<ChildSlot<*, HelpVictimDialogComponent>> = childSlot(
        source = slotNavigation,
        serializer = MapConfig.serializer(), // Or null to disable navigation state saving
        handleBackButton = true, // Close the dialog on back button press
    ) { config, childComponentContext ->
        DefaultHelpVictimDialogComponent(
            componentContext = childComponentContext,
            victimId = config.victimUserId,
            closeDialog = { slotNavigation.dismiss() }
        )
    }

    private val _model = MutableValue(MapComponent.Model())
    override val model: Value<MapComponent.Model> = _model

    override fun cameraToUser() {
        coroutineScope.launchWithExceptionHandler {
            mapActions.moveCameraToUser()
        }
    }

    override fun plusZoom() = mapActions.plusZoom()

    override fun minusZoom() = mapActions.minusZoom()

    override fun onMapPointClick(id: String) {
        slotNavigation.activate(MapConfig(id))
    }

    override fun onException(error: String?) {}

    @Serializable
    data class MapConfig(
        val victimUserId: String
    )
}
