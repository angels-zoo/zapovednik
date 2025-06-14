package ru.sangel.zaya.presentation.components.main.map

import com.arkivanov.decompose.router.slot.ChildSlot
import com.arkivanov.decompose.value.Value

interface MapComponent {

    val helpVictimDialogSlot: Value<ChildSlot<*, HelpVictimDialogComponent>>

    val model: Value<Model>

    fun cameraToUser()

    fun plusZoom()

    fun minusZoom()

    fun onMapPointClick(id: String)

    data class Model(
        val someState: Any? = null
    )
}
