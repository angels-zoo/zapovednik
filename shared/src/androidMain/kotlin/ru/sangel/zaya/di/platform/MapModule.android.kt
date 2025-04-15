package ru.sangel.zaya.di.platform

import com.yandex.mapkit.MapKitFactory
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import ru.sangel.zaya.domain.map.MapPoints
import ru.sangel.zaya.domain.map.MapMarkers
import ru.sangel.zaya.data.map.MapPointsImpl
import ru.sangel.zaya.data.map.MapMarkersImpl
import ru.sangel.zaya.domain.map.map_actions.MapCameraController
import ru.sangel.zaya.domain.map.map_actions.MapActions
import ru.sangel.zaya.domain.map.map_actions.MapMarkerController
import ru.sangel.zaya.domain.map.MapCameraControllerImpl
import ru.sangel.zaya.domain.map.MapActionsImpl
import ru.sangel.zaya.domain.map.MapMarkerControllerImpl

actual fun mapModule(): Module =
    module {
        singleOf(::MapCameraControllerImpl) bind MapCameraController::class
        singleOf(::MapMarkerControllerImpl) bind MapMarkerController::class
        singleOf(::MapActionsImpl) bind MapActions::class
        singleOf(::MapCameraControllerImpl) bind MapCameraController::class
        singleOf(::MapCameraControllerImpl) bind MapCameraController::class
        singleOf(::MapPointsImpl) bind MapPoints::class
        singleOf(::MapMarkersImpl) bind MapMarkers::class
        single { MapKitFactory.getInstance().createLocationManager() }
    }
