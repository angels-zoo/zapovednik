package ru.sangel.zaya.presentation.map

import com.yandex.mapkit.geometry.Point

sealed class MapPointAction {
    data class AddPoint(val userId: String, val location: Point, val name: String) : MapPointAction()
    data class UpdatePoint(val userId: String, val location: Point) : MapPointAction()
}