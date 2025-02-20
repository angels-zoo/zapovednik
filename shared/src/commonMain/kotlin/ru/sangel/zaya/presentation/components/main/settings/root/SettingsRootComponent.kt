package ru.sangel.zaya.presentation.components.main.settings.root

import kotlinx.coroutines.flow.StateFlow
import ru.sangel.zaya.data.users.user_local.UserLocal

interface SettingsRootComponent {

    val screenState: StateFlow<Model>

    sealed class Model {
        object Loading : Model()
        data class Success(val userLocal: UserLocal) : Model()
    }
}
