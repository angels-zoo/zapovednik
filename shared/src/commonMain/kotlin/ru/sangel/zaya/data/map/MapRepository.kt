package ru.sangel.zaya.data.map

import kotlinx.coroutines.flow.StateFlow
import ru.sangel.zaya.data.map.entities.CamPos

interface MapRepository {

    val cameraPosition: StateFlow<CamPos?>

    fun plusZoom()

    fun minusZoom()

    fun updateCameraPosition(cameraPosition: CamPos)

    suspend fun moveCameraToUser()

    /**
     * Единоразово отдает местоположение и представляет его ссылкой на Яндекс Карты
     */
    suspend fun getLinkLocation(): String?

    suspend fun updateLocation(lat: Double, lon: Double)
}
