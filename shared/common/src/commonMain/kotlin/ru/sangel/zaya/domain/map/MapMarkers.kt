package ru.sangel.zaya.domain.map

import com.yandex.mapkit.geometry.Point
import com.yandex.mapkit.map.MapObject

interface MapMarkers {
    fun addPoint(id: String, placemark: MapObject)

    fun getPoint(id: String): MapObject?

    fun deletePoint(id: String)

    fun updatePoint(id: String, location: Point)

    fun isPointExist(id: String): Boolean

    fun deleteAllPoints()
}