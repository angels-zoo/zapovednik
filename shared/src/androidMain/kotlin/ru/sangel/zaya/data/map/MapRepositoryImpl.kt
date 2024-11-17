package ru.sangel.zaya.data.map

import com.yandex.mapkit.location.FilteringMode
import com.yandex.mapkit.location.Location
import com.yandex.mapkit.location.LocationListener
import com.yandex.mapkit.location.LocationManager
import com.yandex.mapkit.location.LocationStatus
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.get
import ru.sangel.zaya.data.map.entities.CamPos
import ru.sangel.zaya.data.map.entities.LocationEntity
import ru.sangel.zaya.data.users.UsersRemoteRepository
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

class MapRepositoryImpl(
    private val usersRepository: UsersRemoteRepository,
) : MapRepository,
    KoinComponent {

    private val _cameraPosition = MutableStateFlow<CamPos?>(null)
    override val cameraPosition: StateFlow<CamPos?> = _cameraPosition

    override fun plusZoom() {
        CoroutineScope(Dispatchers.IO).launch {
            _cameraPosition.update { it?.copy(zoom = it.zoom + 1) }
        }
    }

    override fun minusZoom() {
        CoroutineScope(Dispatchers.IO).launch {
            _cameraPosition.update { it?.copy(zoom = it.zoom - 1) }
        }
    }

    override fun updateCameraPosition(cameraPosition: CamPos) {
        _cameraPosition.value = cameraPosition
    }

    override suspend fun moveCameraToUser() {
        val locationManager = get<LocationManager>()
        getLocationCoarse(locationManager)?.let { location ->
            _cameraPosition.value = CamPos(lat = location.latitude, lon = location.longitude)
        }
    }

    override suspend fun updateLocation(lat: Double, lon: Double) {
        usersRepository.setMineLocation(lat, lon)
    }

    override suspend fun getLinkLocation(): String? {
        val locationManager = get<LocationManager>()
        val location = getLocationCoarse(locationManager)

        return location?.let { "https://yandex.ru/maps/?pt=${it.longitude},${it.latitude}&l=map" }
    }

    private suspend fun getLocationCoarse(
        locationManager: LocationManager
    ): LocationEntity? = suspendCoroutine { continuation ->
        val locationListener = object : LocationListener {
            override fun onLocationUpdated(p0: Location) {
                val locationEntity = LocationEntity(p0.position.latitude, p0.position.longitude)
                locationManager.unsubscribe(this)
                continuation.resume(locationEntity)
            }

            override fun onLocationStatusUpdated(p0: LocationStatus) {
                if (p0 == LocationStatus.NOT_AVAILABLE) {
                    locationManager.unsubscribe(this)
                    continuation.resume(null)
                }
            }
        }
        locationManager.subscribeForLocationUpdates(
            ACCURACY_METERS,
            MIN_UPDATE_TIME_MILLIS,
            MIN_UPDATE_DISTANCE_METERS,
            ALLOW_USE_IN_BACKGROUND,
            FilteringMode.ON,
            locationListener
        )
    }

    companion object {
        const val ACCURACY_METERS = 10.0
        const val MIN_UPDATE_TIME_MILLIS = 1_000L
        const val MIN_UPDATE_DISTANCE_METERS = 10.0
        const val ALLOW_USE_IN_BACKGROUND = false
    }

}
