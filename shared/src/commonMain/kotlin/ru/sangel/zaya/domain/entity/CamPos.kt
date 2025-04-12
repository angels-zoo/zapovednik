package ru.sangel.zaya.domain.entity

import ru.sangel.zaya.data.map.entities.LocationEntity

data class CamPos(
    val loc: LocationEntity,
    val zoom: Float = 10f,
    val azimuth: Float = 0f,
    val tilt: Float = 0f
) {
    constructor(
        lat: Double,
        lon: Double,
        zoom: Float = 10f,
        azimuth: Float = 0f,
        tilt: Float = 0f
    ) : this(
        loc = LocationEntity(lat, lon),
        zoom = zoom,
        azimuth = azimuth,
        tilt = tilt
    )

    val lat: Double get() = loc.latitude
    val lon: Double get() = loc.longitude
}
