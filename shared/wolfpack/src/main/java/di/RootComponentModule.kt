package di

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.first
import org.koin.dsl.module
import presentation.components.root.DefaultRootComponent
import ru.sangel.auth.domain.wolfpack.di.wolfAuthModule
import ru.sangel.zaya.data.settings.AppPrefs

val rootComponentModule = wolfpackCommonModule + wolfAuthModule + module {
    single {
        DefaultRootComponent(componentContext = it.get())
    }
    single {
        val appPrefs = get() as AppPrefs
        return@single CoroutineScope(Dispatchers.IO).async {
            if (appPrefs
                    .getValue(AppPrefs.ACCESS_TOKEN)
                    .first()
                    .isNullOrEmpty()
            ) {
                DefaultRootComponent.Config.Login
            } else {
                DefaultRootComponent.Config.Main
            }
        }
    }
}