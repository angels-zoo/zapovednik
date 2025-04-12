package ru.sangel.zaya.data.map.source

import com.yandex.mapkit.location.LocationManager
import ru.sangel.zaya.data.map.entities.LocationEntity

class StubLocationSource : LocationSource {
    override suspend fun getLocationCoarse(locationManager: LocationManager): LocationEntity? {
        return LocationEntity(0.0, 0.0)
    }

    override suspend fun getLinkLocation(): String? {return ""}
}