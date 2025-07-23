package ru.sangel.zaya.presentation.components.main.settings.root

import kotlinx.coroutines.flow.StateFlow
import ru.sangel.zaya.data.users.user_local.UserLocal
import ru.sangel.zaya.presentation.components.main.settings.SettingsComponent

interface SettingsRootComponent {

    val screenState: StateFlow<Model>

    fun navigateToAccount()
    fun navigateToContacts()
    fun navigateToPrivacy()
    fun navigateToAbout()
    fun navigateToDebug()

    sealed class Model {
        object Loading : Model()
        data class Success(val userLocal: UserLocal) : Model()
    }
}
