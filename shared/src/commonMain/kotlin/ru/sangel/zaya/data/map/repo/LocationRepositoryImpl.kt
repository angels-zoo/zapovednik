package ru.sangel.zaya.data.map.repo

import com.yandex.mapkit.location.LocationManager
import ru.sangel.zaya.data.map.entities.LocationEntity
import ru.sangel.zaya.data.map.source.LocationSource

class LocationRepositoryImpl(
    private val locationSource: LocationSource
) : LocationRepository {
    override suspend fun getLocationCoarse(locationManager: LocationManager): LocationEntity? {
        return locationSource.getLocationCoarse(locationManager)
    }

    override suspend fun getLinkLocation(): String? {
        return locationSource.getLinkLocation()
    }
}