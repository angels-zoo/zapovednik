package ru.sangel.auth.ui

import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.value.Value
import ru.sangel.auth.ui.checkCode.ConfirmCodeComponent
import ru.sangel.auth.ui.onboarding.OnboardingComponent
import ru.sangel.auth.ui.signIn.SignInComponent
import ru.sangel.auth.ui.signUp.component.SignUpComponent

interface LoginComponent {
    val stack: Value<ChildStack<*, Child>>

    fun onBack()

    sealed class Child {
        class Onboarding(val onboardingComponent: OnboardingComponent) : Child()

        class SignIn(val signInComponent: SignInComponent) : Child()

        class SignUp(val signUpComponent: SignUpComponent) : Child()

        class ConfirmCode(val confirmCodeComponent: ConfirmCodeComponent) : Child()
    }
}
