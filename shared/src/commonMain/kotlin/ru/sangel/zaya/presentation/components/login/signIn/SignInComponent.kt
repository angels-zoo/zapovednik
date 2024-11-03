package ru.sangel.zaya.presentation.components.login.signIn

import com.arkivanov.decompose.value.Value
import ru.sangel.zaya.presentation.entities.States

interface SignInComponent {
    val model: Value<Model>

    fun onPhoneFieldChange(phone: String)

    fun signIn()

    fun toSignUp()

    fun toCheckCode()

    data class Model(
        val phoneTextField: String = "",
        val state: States = States.Loaded,
        val canNavigateToNextScreen: Boolean = false
    )
}
