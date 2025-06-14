package ru.sangel.zaya.presentation.map

import com.yandex.mapkit.geometry.Point

sealed class MapPointAction {
    data class AddPoint(val pointId: String, val location: Point, val name: String) : MapPointAction()
    data class UpdatePoint(val pointId: String, val location: Point) : MapPointAction()
}