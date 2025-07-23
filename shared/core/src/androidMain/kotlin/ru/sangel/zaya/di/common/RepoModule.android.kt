package ru.sangel.zaya.di.common

import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import ru.sangel.zaya.data.contacts.ContactsRepository
import ru.sangel.zaya.data.contacts.ContactsRepositoryImpl
import ru.sangel.zaya.data.device.DeviceRepository
import ru.sangel.zaya.data.device.DeviceRepositoryImpl
import ru.sangel.zaya.data.firebase.FirebaseRepository
import ru.sangel.zaya.data.firebase.FirebaseRepositoryImpl
import ru.sangel.zaya.data.map.source.LocationSource
import ru.sangel.zaya.data.map.LocationSourceImpl
import ru.sangel.zaya.data.messages.DefaultMessagesSource
import ru.sangel.zaya.data.messages.MessagesSource

actual val platformModule: Module = module {
    singleOf(::ContactsRepositoryImpl) bind ContactsRepository::class
    singleOf(::FirebaseRepositoryImpl) bind FirebaseRepository::class
    singleOf(::DefaultMessagesSource) bind MessagesSource::class
    singleOf(::LocationSourceImpl) bind LocationSource::class
    singleOf(::DefaultMessagesSource) bind MessagesSource::class
    singleOf(::DeviceRepositoryImpl) bind DeviceRepository::class
}