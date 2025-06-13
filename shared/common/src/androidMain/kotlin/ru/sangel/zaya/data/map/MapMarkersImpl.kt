package ru.sangel.zaya.data.map

import com.yandex.mapkit.geometry.Circle
import com.yandex.mapkit.geometry.Point
import com.yandex.mapkit.map.CircleMapObject
import com.yandex.mapkit.map.MapObject
import com.yandex.mapkit.map.PlacemarkMapObject
import ru.sangel.zaya.domain.map.MapMarkers

class MapMarkersImpl : MapMarkers {

    private val _mapPoints = hashMapOf<String, MapObject>()

    override fun addPoint(id: String, placemark: MapObject) {
        _mapPoints[id] = placemark
    }

    override fun getPoint(id: String): MapObject? = _mapPoints[id]

    override fun deletePoint(id: String) {
        _mapPoints.remove(id)
    }

    override fun updatePoint(id: String, location: Point) {
        val point = _mapPoints[id] ?: return
        if (point is CircleMapObject) {
            point.geometry = Circle(location, 400f)
        } else if (point is PlacemarkMapObject) {
            point.geometry = location
        }
    }

    override fun isPointExist(id: String): Boolean = _mapPoints[id] != null

    override fun deleteAllPoints() {
        _mapPoints.clear()
    }
}
