package ru.sangel.zaya.presentation.components.login.checkCode

import com.arkivanov.decompose.value.Value
import ru.sangel.zaya.presentation.entities.States

interface ConfirmCodeComponent {
    val model: Value<Model>

    fun onCodeChanges(code: String)

    fun backToSignIn()

    fun enter()

    fun resendCode()

    data class Model(
        val code: String = "",
        val timer: Int = TIME_BETWEEN_CODES_SECONDS,
        val state: States = States.Loaded,
    ) {
        companion object {
            private const val TIME_BETWEEN_CODES_SECONDS = 60
        }
    }
}
