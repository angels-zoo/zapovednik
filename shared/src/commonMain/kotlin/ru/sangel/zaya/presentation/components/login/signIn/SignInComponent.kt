package ru.sangel.zaya.presentation.components.login.signIn

import com.arkivanov.decompose.value.Value
import ru.sangel.zaya.presentation.entities.States

interface SignInComponent {
    val model: Value<Model>

    fun onEmailOrPhoneFieldChange(email: String)

    fun signIn()

    fun toSignUp()

    fun toCheckCode()

    data class Model(
        val emailOrPhone: String,
        val state: States,
    ) {
        companion object {
            fun default() = Model(emailOrPhone = "", state = States.Loaded)
        }
    }
}
