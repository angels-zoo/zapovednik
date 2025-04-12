package ru.sangel.zaya.presentation.map

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.annotation.DrawableRes
import androidx.lifecycle.ViewModel
import com.yandex.mapkit.map.CameraPosition
import com.yandex.mapkit.map.IconStyle
import com.yandex.mapkit.map.PlacemarkMapObject
import com.yandex.mapkit.map.RotationType
import com.yandex.mapkit.user_location.UserLocationView
import com.yandex.runtime.image.ImageProvider
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import ru.sangel.zaya.domain.map.MapPoints
import ru.sangel.zaya.domain.map.MapPointsUseCase
import ru.sangel.zaya.domain.map.MapCameraActions
import ru.sangel.zaya.utils.toDomain
import ru.sangel.zaya.utils.toPresentation

class MapViewModel(
    private val mapPointsUseCase: MapPointsUseCase,
    private val mapCameraActions: MapCameraActions,
    val mMapPoints: MapPoints
) : ViewModel() {

    val cameraPosition: Flow<CameraPosition?> = mapCameraActions.cameraPosition.map { it?.toPresentation() }

    val mapPoints = flow {
        mapPointsUseCase.mapPoints.collect { points ->
            points.forEach { point ->
                if (!mMapPoints.isPointExist(point.userId)) {
                    emit(MapPointAction.AddPoint(point.userId, point.location, point.name))
                } else {
                    emit(MapPointAction.UpdatePoint(point.userId, point.location))
                }
            }
        }
    }

    fun getCameraPosition(): CameraPosition? = mapCameraActions.cameraPosition.value?.toPresentation()

    fun updateCamera(cameraPosition: CameraPosition) {
        mapCameraActions.updateCameraPosition(cameraPosition.toDomain())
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
