package ru.sangel.zaya.data.map.repo

import com.yandex.mapkit.location.LocationManager
import ru.sangel.zaya.data.map.entities.LocationEntity

interface LocationRepository {
    suspend fun getLocationCoarse(locationManager: LocationManager): LocationEntity?
    suspend fun getLinkLocation(): String?
}