package ru.sangel.zaya.utils

import com.yandex.mapkit.geometry.Point
import com.yandex.mapkit.map.CameraPosition
import com.yandex.mapkit.map.PlacemarkMapObject
import ru.sangel.zaya.domain.entity.CamPos
import ru.sangel.zaya.domain.entity.MapMarker
import ru.sangel.zaya.domain.entity.MarkerType
import ru.sangel.zaya.presentation.entities.MapMarkerUiEntity
import java.util.UUID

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

fun List<MapMarker>.toPresentation() : List<MapMarkerUiEntity> = map { it.toPresentation() }

fun MapMarker.toPresentation() = MapMarkerUiEntity(
    location = Point(latitude, longitude),
    id = when (type) {
        is MarkerType.Event -> type.eventId
        else -> UUID.randomUUID().toString()
    }
)

