package presentation.components.root

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.replaceAll
import com.arkivanov.decompose.value.Value
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import presentation.components.root.RootComponent.Child
import presentation.components.root.RootComponent.Child.LoginChild
import presentation.components.root.RootComponent.Child.MainChild
import presentation.components.root.main.DefaultMainComponent
import ru.sangel.auth.contract.AuthRepository
import ru.sangel.auth.ui.DefaultLoginComponent
import ru.sangel.auth.ui.signUp.component.entities.PersonalInfo
import ru.sangel.zaya.data.firebase.FirebaseRepository
import ru.sangel.zaya.data.users.user_local.UserLocalRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultRootComponent(
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : RootComponent, BaseComponent(componentContext, coroutineContext), KoinComponent {

    private val authRepository: AuthRepository by inject()
    private val userLocalRepository: UserLocalRepository by inject()
    private val firebaseRepository: FirebaseRepository by inject()

    private val navigation = StackNavigation<Config>()
    override val stack: Value<ChildStack<*, Child>> = childStack(
        source = navigation,
        serializer = Config.serializer(),
        initialConfiguration = Config.Main,
        handleBackButton = true,
        childFactory = ::child,
    )

    override fun onBack() = navigation.pop()

    private fun child(
        config: Config,
        componentContext: ComponentContext,
    ): Child = when (config) {
        Config.Login -> LoginChild(loginComponent(componentContext))
        Config.Main -> MainChild(mainComponent(componentContext))
    }

    private fun mainComponent(componentContext: ComponentContext) = DefaultMainComponent(
        componentContext = componentContext
    )

    private fun loginComponent(componentContext: ComponentContext) = DefaultLoginComponent(
        authRepository = authRepository,
        firebaseRepository = firebaseRepository,
        userLocalRepository = userLocalRepository,
        componentContext = componentContext,
        signUpPersonalInfoTypes = PersonalInfo.getWolfpackInfoTypes(),
        toMain = {
            coroutineScope.launch {
                withContext(Dispatchers.Main) {
                    navigation.replaceAll(Config.Main)
                }
            }
        }
    )

    @Serializable
    sealed interface Config {
        @Serializable
        data object Login : Config
        @Serializable
        data object Main : Config
    }
}