package ru.sangel.zaya.presentation.map

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.annotation.DrawableRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yandex.mapkit.map.CameraPosition
import com.yandex.mapkit.map.IconStyle
import com.yandex.mapkit.map.PlacemarkMapObject
import com.yandex.mapkit.map.RotationType
import com.yandex.mapkit.user_location.UserLocationView
import com.yandex.runtime.image.ImageProvider
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import ru.sangel.zaya.data.map.MapPoints
import ru.sangel.zaya.data.map.MapRepository
import ru.sangel.zaya.domain.MapUseCase

class MapViewModel(
    private val mapUseCase: MapUseCase,
    private val mapRepository: MapRepository,
    private val mapPointsI: MapPoints
) : ViewModel() {

    val mapPts = mapPointsI

    val mapPoints = flow {
        mapUseCase.mapPoints.collect { points ->
            points.forEach { point ->
                if (!mapPts.isPointExist(point.userId)) {
                    emit(MapPointAction.AddPoint(point.userId, point.location, point.name))
                } else {
                    emit(MapPointAction.UpdatePoint(point.userId, point.location))
                }
            }
        }
    }

    val zoom = mapRepository.zoom

    fun updateLocation(
        latitude: Double,
        longitude: Double,
    ) {
        viewModelScope.launch {
            mapRepository.updateLocation(latitude, longitude)
        }
    }

    fun setZoom(zoom: Float) {
        mapRepository.setZoom(zoom)
    }

    fun getCameraPosition(): CameraPosition? = mapRepository.cameraPosition.value

    fun updateCamera(cameraPosition: CameraPosition) {
        mapRepository.updateCameraPosition(cameraPosition)
    }

    fun checkPermission(context: Context): Boolean {
        val permission = context.checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION)
        return permission == PackageManager.PERMISSION_GRANTED
    }

    fun onObjectAdded(p0: PlacemarkMapObject, context: Context, @DrawableRes resourceId: Int) {
        p0.setIcon(
            ImageProvider.fromResource(
                context,
                resourceId,
            ),
            IconStyle().setScale(0.5f),
        )
    }

    fun onObjectUpdated(
        p0: PlacemarkMapObject,
        context: Context,
        @DrawableRes resourceId: Int
    ) {
        p0.setIcon(
            ImageProvider.fromResource(context, resourceId),
            IconStyle()
                .setScale(0.5f)
                .setRotationType(RotationType.ROTATE),
        )
    }

    fun onObjectRemoved(p0: UserLocationView) {}
}
