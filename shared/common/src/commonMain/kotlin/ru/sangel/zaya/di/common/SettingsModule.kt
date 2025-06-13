package ru.sangel.zaya.di.common

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.plus
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import ru.sangel.zaya.data.dataStorePreferences
import ru.sangel.zaya.data.settings.AppPrefs
import ru.sangel.zaya.data.settings.AppPrefsImpl

val settingsModule =
    module {
        single<DataStore<Preferences>> {
            dataStorePreferences(
                androidContext(),
                corruptionHandler = null,
                coroutineScope =
                    CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate) + Dispatchers.IO,
                migrations = emptyList(),
            )
        }
        singleOf(::AppPrefsImpl) bind AppPrefs::class
    }
