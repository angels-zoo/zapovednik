package ru.sangel.zaya.presentation.entities

import com.yandex.mapkit.geometry.Point

data class MapMarkerUiEntity(
    val location: Point,
    val id: String
)
