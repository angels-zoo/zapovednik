package ru.sangel.zaya.data.map.source

import com.yandex.mapkit.location.LocationManager
import ru.sangel.zaya.data.map.entities.LocationEntity

interface LocationSource {
    suspend fun getLocationCoarse(locationManager: LocationManager): LocationEntity?
    suspend fun getLinkLocation(): String?
}