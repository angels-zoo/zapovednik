package ru.sangel.zaya.utils

import com.yandex.mapkit.geometry.Point
import com.yandex.mapkit.map.CameraPosition
import ru.sangel.zaya.domain.entity.CamPos

fun CamPos.toPresentation() : CameraPosition = CameraPosition(
    /* target = */ Point(lat, lon),
    /* zoom = */ zoom,
    /* azimuth = */ azimuth,
    /* tilt = */ tilt
)

fun CameraPosition.toDomain() : CamPos = CamPos(
    lat = target.latitude,
    lon = target.longitude,
    zoom = zoom,
    azimuth = azimuth,
    tilt = tilt
)

