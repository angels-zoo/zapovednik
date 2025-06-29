package ru.sangel.zaya

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.replaceAll
import com.arkivanov.decompose.value.Value
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import org.koin.java.KoinJavaComponent.inject
import ru.sangel.auth.contract.AuthRepository
import ru.sangel.auth.ui.DefaultLoginComponent
import ru.sangel.auth.ui.LoginComponent
import ru.sangel.auth.ui.signUp.component.entities.PersonalInfo
import ru.sangel.zaya.data.device.DeviceRepository
import ru.sangel.zaya.data.firebase.FirebaseRepository
import ru.sangel.zaya.data.map.repo.LocationRepository
import ru.sangel.zaya.data.users.UsersRemoteRepository
import ru.sangel.zaya.data.users.user_local.UserLocalRepository
import ru.sangel.zaya.domain.map.map_actions.MapActions
import ru.sangel.zaya.presentation.components.BaseComponent
import ru.sangel.zaya.presentation.components.main.DefaultMainComponent
import ru.sangel.zaya.presentation.components.main.MainComponent

class DefaultRootComponent(
    componentContext: ComponentContext,
    startScreen: TopConfig,
) : RootComponent, BaseComponent(componentContext) {

    private val authRepository: AuthRepository by inject(AuthRepository::class.java)
    private val userLocalRepository: UserLocalRepository by inject(UserLocalRepository::class.java)
    private val usersRepository: UsersRemoteRepository by inject(UsersRemoteRepository::class.java)
    private val mapActions: MapActions by inject(MapActions::class.java)
    private val deviceRepository: DeviceRepository by inject(DeviceRepository::class.java)
    private val firebaseRepository: FirebaseRepository by inject(FirebaseRepository::class.java)
    private val locationRepository: LocationRepository by inject(LocationRepository::class.java)

    private val navigation = StackNavigation<TopConfig>()
    override val stack: Value<ChildStack<*, RootComponent.Child>> =
        childStack(
            source = navigation,
            key = ROOT_STACK,
            serializer = TopConfig.serializer(),
            initialConfiguration = startScreen,
            handleBackButton = false,
            childFactory = ::child,
        )

    override fun onBack() {
        navigation.pop()
    }

    private fun child(
        topConfig: TopConfig,
        componentContext: ComponentContext,
    ): RootComponent.Child =
        when (topConfig) {
            is TopConfig.Login -> RootComponent.Child.LoginChild(loginComponent(componentContext))
            is TopConfig.Main -> RootComponent.Child.MainChild(mainComponent(componentContext))
        }

    private fun loginComponent(componentContext: ComponentContext): LoginComponent =
        DefaultLoginComponent(
            authRepository = authRepository,
            firebaseRepository = firebaseRepository,
            toMain = {
                coroutineScope.launch {
                    withContext(Dispatchers.Main) {
                        navigation.replaceAll(TopConfig.Main)
                    }
                }
            },
            componentContext = componentContext,
            userLocalRepository = userLocalRepository,
            signUpPersonalInfoTypes = PersonalInfo.getZayaInfoTypes()
        )

    private fun mainComponent(componentContext: ComponentContext): MainComponent =
        DefaultMainComponent(
            componentContext = componentContext,
            usersRepository = usersRepository,
            mapActions = mapActions,
            deviceRepository = deviceRepository,
            locationRepository = locationRepository,
        )

    @Serializable
    sealed interface TopConfig {
        @Serializable
        data object Login : TopConfig

        @Serializable
        data object Main : TopConfig
    }
}
