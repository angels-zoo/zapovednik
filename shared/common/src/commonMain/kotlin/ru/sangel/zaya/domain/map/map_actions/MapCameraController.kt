package ru.sangel.zaya.domain.map.map_actions

import kotlinx.coroutines.flow.StateFlow
import ru.sangel.zaya.domain.entity.CamPos

interface MapCameraController {

    val cameraPosition: StateFlow<CamPos?>

    suspend fun moveCameraToUser()
    fun updateCameraPosition(cameraPosition: CamPos)
    fun plusZoom()
    fun minusZoom()
}
