package ru.sangel.zaya.data.map.source

import com.yandex.mapkit.location.FilteringMode
import com.yandex.mapkit.location.Location
import com.yandex.mapkit.location.LocationListener
import com.yandex.mapkit.location.LocationManager
import com.yandex.mapkit.location.LocationStatus
import ru.sangel.zaya.data.map.entities.LocationEntity
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

class LocationSourceImpl(
    private val locationManager: LocationManager
) : LocationSource {

    override suspend fun getLinkLocation(): String? {
        val location = getLocationCoarse(locationManager)
        return location?.let { "https://yandex.ru/maps/?pt=${it.longitude},${it.latitude}&l=map" }
    }

    override suspend fun getLocationCoarse(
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