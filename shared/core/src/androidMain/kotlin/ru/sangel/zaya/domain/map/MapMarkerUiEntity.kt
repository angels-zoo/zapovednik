package ru.sangel.zaya.domain.map

import com.yandex.mapkit.geometry.Point

data class MapMarkerUiEntity(
    val location: Point,
    val id: String
)