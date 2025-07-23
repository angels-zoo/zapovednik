package ru.sangel.wolfpack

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
import org.koin.java.KoinJavaComponent.inject
import ru.sangel.auth.contract.AuthRepository
import ru.sangel.auth.ui.DefaultLoginComponent
import ru.sangel.auth.ui.LoginComponent
import ru.sangel.auth.ui.signUp.component.entities.PersonalInfo
import ru.sangel.zaya.ROOT_STACK
import ru.sangel.zaya.data.firebase.FirebaseRepository
import ru.sangel.zaya.data.users.user_local.UserLocalRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlinx.serialization.Serializable


class DefaultRootComponent(
    componentContext: ComponentContext,
    startScreen: TopConfig,
) : RootComponent, BaseComponent(componentContext) {

    private val authRepository: AuthRepository by inject(AuthRepository::class.java)
    private val userLocalRepository: UserLocalRepository by inject(UserLocalRepository::class.java)
    private val firebaseRepository: FirebaseRepository by inject(FirebaseRepository::class.java)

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
            is TopConfig.Main -> TODO()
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
            signUpPersonalInfoTypes = PersonalInfo.getWolfpackInfoTypes()
        )

    @Serializable
    sealed interface TopConfig {
        @Serializable
        data object Login : TopConfig

        @Serializable
        data object Main : TopConfig
    }
}