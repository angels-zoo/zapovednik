package ru.sangel.zaya.di.common

import de.jensklingenberg.ktorfit.Ktorfit
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import ru.sangel.zaya.data.contacts.api.FavoritesSource
import ru.sangel.zaya.data.contacts.api.KtorfitFavoritesSource
import ru.sangel.zaya.data.contacts.api.StubFavoritesSource
import ru.sangel.zaya.data.device.api.DeviceApi
import ru.sangel.zaya.data.device.api.DeviceSource
import ru.sangel.zaya.data.device.api.KtorfitDeviceSource
import ru.sangel.zaya.data.device.api.StubDeviceSource
import ru.sangel.zaya.data.device.api.createDeviceApi
import ru.sangel.zaya.data.map.MapApi
import ru.sangel.zaya.data.map.createMapApi
import ru.sangel.zaya.data.map.repo.LocationRepository
import ru.sangel.zaya.data.map.repo.LocationRepositoryImpl
import ru.sangel.zaya.data.map.repo.MapRepository
import ru.sangel.zaya.data.map.repo.MapRepositoryImpl
import ru.sangel.zaya.data.map.source.LocationSource
import ru.sangel.zaya.data.map.source.MapSource
import ru.sangel.zaya.data.map.source.MapSourceImpl
import ru.sangel.zaya.data.map.source.StubLocationSource
import ru.sangel.zaya.data.map.source.StubMapSource
import ru.sangel.zaya.data.messages.source.KtorfitNotificationsSource
import ru.sangel.zaya.data.messages.source.NotificationsSource
import ru.sangel.zaya.data.messages.source.StubNotificationsSource
import ru.sangel.zaya.data.users.KtorfitUsersSource
import ru.sangel.zaya.data.users.StubUsersSource
import ru.sangel.zaya.data.users.UsersRemoteRepository
import ru.sangel.zaya.data.users.UsersRemoteRepositoryImpl
import ru.sangel.zaya.data.users.UsersSource

expect val platformModule : Module

val apiModule =
    module {
        single<DeviceApi> { get<Ktorfit>().createDeviceApi() }
        single<MapApi> { get<Ktorfit>().createMapApi() }
    }

val repoModule =
    module {
        singleOf(::MapRepositoryImpl) bind MapRepository::class
        singleOf(::LocationRepositoryImpl) bind LocationRepository::class
        singleOf(::UsersRemoteRepositoryImpl) bind UsersRemoteRepository::class
    }

val sourceModule =
    module {
        singleOf(::MapSourceImpl) bind MapSource::class
        singleOf(::KtorfitUsersSource) bind UsersSource::class
        singleOf(::KtorfitDeviceSource) bind DeviceSource::class
        singleOf(::KtorfitFavoritesSource) bind FavoritesSource::class
        singleOf(::KtorfitNotificationsSource) bind NotificationsSource::class
    }

val stubSourceModule = module {
    singleOf(::StubLocationSource) bind LocationSource::class
    singleOf(::StubMapSource) bind MapSource::class
    singleOf(::StubUsersSource) bind UsersSource::class
    singleOf(::StubFavoritesSource) bind FavoritesSource::class
    singleOf(::StubDeviceSource) bind DeviceSource::class
    singleOf(::StubNotificationsSource) bind StubNotificationsSource::class
}
