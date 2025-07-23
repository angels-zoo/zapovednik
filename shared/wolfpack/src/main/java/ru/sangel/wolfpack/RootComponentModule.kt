package ru.sangel.wolfpack

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.first
import org.koin.dsl.module
import ru.sangel.auth.domain.wolfpack.di.wolfAuthModule
import ru.sangel.zaya.data.settings.AppPrefs
import ru.sangel.zaya.di.commonModule
import ru.sangel.zaya.di.platformModule

val rootComponentModule = commonModule() + wolfAuthModule + platformModule + module {
    single {
        DefaultRootComponent(it.get(), it.get())
    }
    single {
        val appPrefs = get() as AppPrefs
        return@single CoroutineScope(Dispatchers.IO).async {
            if (appPrefs
                    .getValue(AppPrefs.ACCESS_TOKEN)
                    .first()
                    .isNullOrEmpty()
            ) {
                DefaultRootComponent.TopConfig.Login
            } else {
                DefaultRootComponent.TopConfig.Main
            }
        }
    }
}