package ru.sangel.zaya.domain.map

import kotlinx.coroutines.flow.StateFlow
import ru.sangel.zaya.domain.entity.CamPos

interface MapUseCase {

    val cameraPosition: StateFlow<CamPos?>

    suspend fun moveCameraToUser()
    fun updateCameraPosition(cameraPosition: CamPos)
    fun plusZoom()
    fun minusZoom()
}
