package ru.sangel.zaya.presentation.components.login

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.router.stack.replaceCurrent
import com.arkivanov.decompose.value.Value
import kotlinx.coroutines.Dispatchers
import kotlinx.serialization.Serializable
import ru.sangel.zaya.LOGIN_STACK
import ru.sangel.zaya.data.auth.AuthRepository
import ru.sangel.zaya.data.firebase.FirebaseRepository
import ru.sangel.zaya.data.settings.AppPrefs
import ru.sangel.zaya.data.users.user_local.UserLocalRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import ru.sangel.zaya.presentation.components.login.checkCode.DefaultConfirmCodeComponent
import ru.sangel.zaya.presentation.components.login.onboarding.DefaultOnboardingComponent
import ru.sangel.zaya.presentation.components.login.signIn.DefaultSignInComponent
import ru.sangel.zaya.presentation.components.login.signUp.DefaultSignUpComponent
import kotlin.coroutines.CoroutineContext

class DefaultLoginComponent(
    private val authRepository: AuthRepository,
    private val firebaseRepository: FirebaseRepository,
    private val userLocalRepository: UserLocalRepository,
    private val componentContext: ComponentContext,
    private val toMain: () -> Unit,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : LoginComponent, BaseComponent(componentContext, coroutineContext) {

    private val navigation = StackNavigation<LoginConfig>()
    override val stack: Value<ChildStack<*, LoginComponent.Child>> =
        childStack(
            source = navigation,
            key = LOGIN_STACK,
            serializer = LoginConfig.serializer(),
            initialConfiguration = LoginConfig.Onboarding,
            handleBackButton = true,
            childFactory = ::child,
        )

    private fun child(
        config: LoginConfig,
        componentContext: ComponentContext,
    ): LoginComponent.Child =
        when (config) {
            is LoginConfig.Onboarding -> LoginComponent.Child.Onboarding(
                onboardingComponent(componentContext)
            )

            is LoginConfig.SignIn -> LoginComponent.Child.SignIn(
                signInComponent(componentContext)
            )

            is LoginConfig.ConfirmCode -> LoginComponent.Child.ConfirmCode(
                confirmCodeComponent(
                    componentContext = componentContext,
                    phoneNumber = config.phoneNumber
                )
            )

            is LoginConfig.SignUp -> LoginComponent.Child.SignUp(
                signUpComponent(config.phoneNumber, config.registrationToken)
            )
        }

    private fun signUpComponent(phoneNumber: String, registrationToken: String) =
        DefaultSignUpComponent(
            phoneNumber = phoneNumber,
            authRepository = authRepository,
            componentContext = componentContext,
            onBack = navigation::pop,
            toMain = toMain,
            userRepo = userLocalRepository,
            registrationToken = registrationToken,
        )

    private fun onboardingComponent(componentContext: ComponentContext) =
        DefaultOnboardingComponent(componentContext) {
            navigation.push(LoginConfig.SignIn)
        }

    private fun signInComponent(componentContext: ComponentContext) =
        DefaultSignInComponent(
            firebaseRepository = firebaseRepository,
            authRepository = authRepository,
            componentContext = componentContext,
            toCheckCode = {
                navigation.push(LoginConfig.ConfirmCode(phoneNumber = it))
            }
        )

    private fun confirmCodeComponent(componentContext: ComponentContext, phoneNumber : String) =
        DefaultConfirmCodeComponent(
            authRepository = authRepository,
            componentContext = componentContext,
            phoneNumber = phoneNumber,
            backToSignIn = ::onBack,
            onCodeCorrectAndUserSignedUp = toMain,
            onCodeCorrectAndUserNotSignedUp = { phone, registrationToken ->
                navigation.replaceCurrent(LoginConfig.SignUp(phoneNumber = phone, registrationToken=registrationToken))
            }
        )

    override fun onBack() {
        navigation.pop()
    }

    @Serializable
    private sealed interface LoginConfig {
        @Serializable
        data object Onboarding : LoginConfig

        @Serializable
        data object SignIn : LoginConfig

        @Serializable
        data class SignUp(val phoneNumber: String, val registrationToken: String) : LoginConfig

        @Serializable
        data class ConfirmCode(val phoneNumber: String) : LoginConfig
    }
}
