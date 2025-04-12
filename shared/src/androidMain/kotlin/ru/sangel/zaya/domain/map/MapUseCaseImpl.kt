package ru.sangel.zaya.domain.map

import com.yandex.mapkit.location.LocationManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.get
import ru.sangel.zaya.data.map.repo.LocationRepository
import ru.sangel.zaya.data.map.repo.MapRepository
import ru.sangel.zaya.data.map.source.LocationSource
import ru.sangel.zaya.domain.entity.CamPos

class MapUseCaseImpl(
    private val mapRepository: MapRepository,
    private val locationRepository: LocationRepository
) : MapUseCase, KoinComponent {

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
        val locationManager = get<LocationManager>()
        locationRepository.getLocationCoarse(locationManager)?.let { location ->
            _cameraPosition.value = CamPos(lat = location.latitude, lon = location.longitude)
        }
    }
}
