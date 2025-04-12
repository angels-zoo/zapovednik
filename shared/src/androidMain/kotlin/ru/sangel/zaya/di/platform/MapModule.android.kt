package ru.sangel.zaya.di.platform

import com.yandex.mapkit.MapKitFactory
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import ru.sangel.zaya.domain.map.MapCameraActions
import ru.sangel.zaya.domain.map.MapPoints
import ru.sangel.zaya.data.map.MapPointsImpl
import ru.sangel.zaya.domain.map.MapCameraActionsImpl

actual fun mapModule(): Module =
    module {
        singleOf(::MapCameraActionsImpl) bind MapCameraActions::class
        singleOf(::MapPointsImpl) bind MapPoints::class
        single { MapKitFactory.getInstance().createLocationManager() }
    }
