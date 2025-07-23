package ru.sangel.zaya.presentation.map

import androidx.lifecycle.ViewModel
import com.yandex.mapkit.map.CameraPosition
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import ru.sangel.zaya.data.map.MapMarkers
import ru.sangel.zaya.presentation.map.MapPoints
import ru.sangel.zaya.domain.map.MapPointsUseCase
import ru.sangel.zaya.domain.map.map_actions.MapActions
import ru.sangel.zaya.utils.toDomain
import ru.sangel.zaya.utils.toPresentation

class MapViewModel(
    private val mapPointsUseCase: MapPointsUseCase,
    private val mapActions: MapActions,
    val mMapPoints: MapPoints,
    val mMapMarkers: MapMarkers
) : ViewModel() {

    val cameraPosition: Flow<CameraPosition?> =
        mapActions.cameraPosition.map { it?.toPresentation() }

    val mapPoints: Flow<MapPointAction> = flow {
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

    @OptIn(ExperimentalCoroutinesApi::class)
    val mapMarkersActions: Flow<MapPointAction> = mapActions.mapMarkers
        .map { it.toPresentation() }
        .flatMapConcat { markers ->
            flow {
                markers.forEach { marker ->
                    val action = if (mMapMarkers.isPointExist(marker.id)) {
                        MapPointAction.UpdatePoint(marker.id, marker.location)
                    } else {
                        MapPointAction.AddPoint(marker.id, marker.location, "")
                    }
                    emit(action)
                }
            }
        }

    fun getCameraPosition(): CameraPosition? = mapActions.cameraPosition.value?.toPresentation()

    fun updateCamera(cameraPosition: CameraPosition) {
        mapActions.updateCameraPosition(cameraPosition.toDomain())
    }
}
