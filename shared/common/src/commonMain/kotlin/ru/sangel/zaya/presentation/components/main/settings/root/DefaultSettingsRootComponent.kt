package ru.sangel.zaya.presentation.components.main.settings.root

import com.arkivanov.decompose.ComponentContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import ru.sangel.zaya.data.users.UsersRemoteRepository
import ru.sangel.zaya.data.users.user_local.UserLocalRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import ru.sangel.zaya.presentation.components.main.settings.root.SettingsRootComponent.Model
import kotlin.coroutines.CoroutineContext

class DefaultSettingsRootComponent(
    private val toAccount: () -> Unit,
    private val toContact: () -> Unit,
    private val toPrivacy: () -> Unit,
    private val toAbout: () -> Unit,
    private val toDebug: () -> Unit,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : SettingsRootComponent, BaseComponent(componentContext, coroutineContext), KoinComponent {

    private val userRepo: UserLocalRepository by inject()
    private val usersRepository: UsersRemoteRepository by inject()

    private val _screenState: MutableStateFlow<Model> = MutableStateFlow(Model.Loading)
    override val screenState: StateFlow<Model> = _screenState.asStateFlow()

    override fun navigateToAccount() = toAccount()
    override fun navigateToContacts() = toContact()
    override fun navigateToPrivacy() = toPrivacy()
    override fun navigateToAbout() = toAbout()
    override fun navigateToDebug() = toDebug()

    init {
        getUser()
    }

    private fun getUser() {
        coroutineScope.launchWithExceptionHandler {
            val localUser = userRepo.getMyUser()
            if (localUser?.name != null && localUser.surname != null) {
                _screenState.value = Model.Success(localUser)
            } else {
                val result = usersRepository.getInfo()
                result.fold(
                    onSuccess = { userInfo ->
                        val updatedUser = localUser.copy(
                            name = userInfo.name ?: localUser?.name,
                            surname = userInfo.surname ?: localUser?.surname
                        )
                        userInfo.surname?.let { userRepo.setUserSurname(it) }
                        userInfo.name?.let { userRepo.setUserName(it) }
                        _screenState.value = Model.Success(updatedUser)
                    },
                    onFailure = {
                        _screenState.value = Model.Success(localUser)
                    }
                )
            }
        }
    }
}
