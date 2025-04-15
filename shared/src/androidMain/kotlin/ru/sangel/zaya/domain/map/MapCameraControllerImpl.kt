package ru.sangel.zaya.domain.map

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import ru.sangel.zaya.data.map.repo.LocationRepository
import ru.sangel.zaya.domain.entity.CamPos
import ru.sangel.zaya.domain.map.map_actions.MapCameraController

class MapCameraControllerImpl(
    private val locationRepository: LocationRepository
) : MapCameraController {

    private val _cameraPosition = MutableStateFlow<CamPos?>(null)
    override val cameraPosition: StateFlow<CamPos?> = _cameraPosition

    override fun plusZoom() {
        _cameraPosition.update { it?.copy(zoom = it.zoom + 1) }
    }

    override fun minusZoom() {
        _cameraPosition.update { it?.copy(zoom = it.zoom - 1) }
    }

    override fun updateCameraPosition(cameraPosition: CamPos) {
        _cameraPosition.value = cameraPosition
    }

    override suspend fun moveCameraToUser() {
        val myLocation = locationRepository.getLocationCoarse() ?: return
        _cameraPosition.value = CamPos(lat = myLocation.latitude, lon = myLocation.longitude)
    }
}
