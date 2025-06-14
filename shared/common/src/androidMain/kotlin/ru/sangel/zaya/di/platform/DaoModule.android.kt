package ru.sangel.zaya.di.platform

import org.koin.core.module.Module
import org.koin.dsl.module
import ru.sangel.zaya.data.AppDatabase
import ru.sangel.zaya.data.getDatabase
import ru.sangel.zaya.data.users.user_local.UserLocalRepository
import ru.sangel.zaya.data.users.user_local.UserLocalRepositoryImpl

actual fun daoModule(): Module =
    module {
        single<AppDatabase> {
            getDatabase(get())
        }
        single<UserLocalRepository> {
            UserLocalRepositoryImpl(context = get())
        }
    }
