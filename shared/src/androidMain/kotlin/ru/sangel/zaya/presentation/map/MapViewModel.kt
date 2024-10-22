package ru.sangel.zaya.presentation.map

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.activity.result.ActivityResultLauncher
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yandex.mapkit.Animation
import com.yandex.mapkit.MapKitFactory
import com.yandex.mapkit.geometry.Point
import com.yandex.mapkit.layers.ObjectEvent
import com.yandex.mapkit.map.CameraPosition
import com.yandex.mapkit.map.CameraUpdateReason
import com.yandex.mapkit.map.IconStyle
import com.yandex.mapkit.map.PlacemarkMapObject
import com.yandex.mapkit.map.RotationType
import kotlinx.coroutines.CoroutineScope
import com.yandex.mapkit.mapview.MapView
import com.yandex.mapkit.user_location.UserLocationObjectListener
import com.yandex.mapkit.user_location.UserLocationView
import com.yandex.runtime.image.ImageProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import org.koin.android.ext.android.get
import ru.sangel.zaya.app.ui.uiEntities.MapPointUiEntity
import ru.sangel.zaya.data.map.MapPoints
import ru.sangel.zaya.data.map.MapPointsImpl
import ru.sangel.zaya.data.map.MapRepository
import ru.sangel.zaya.domain.MapUseCase

class MapViewModel(
    private val mapUseCase: MapUseCase,
    private val mapRepository: MapRepository,
    private val mapPointsI: MapPoints
) : ViewModel() {
    val mapPoints = mapUseCase.mapPoints
    val zoom = mapRepository.zoom
    val mapPts = mapPointsI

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

    fun getPointAction(point: MapPointUiEntity): MapPointAction {
        return if (!mapPts.isPointExist(point.userId)) {
            MapPointAction.ADD
        } else {
            MapPointAction.UPDATE
        }
    }

    enum class MapPointAction {
        ADD,
        UPDATE
    }
}
