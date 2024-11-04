package ru.sangel.zaya.presentation.components.login.checkCode

import androidx.core.text.isDigitsOnly
import com.arkivanov.decompose.value.Value
import ru.sangel.zaya.presentation.entities.States

interface ConfirmCodeComponent {

    val model: Value<Model>

    val phoneNumber: String

    fun onCodeChanges(code: String)

    fun backToSignIn()

    fun enter()

    fun resendCode()

    data class Model(
        val code: String = "",
        val secondsLeft: Int = TIME_BETWEEN_CODES_SECONDS,
        val state: States = States.Loaded
    ) {
        val isCodeValid: Boolean get() {
            return code.isDigitsOnly() && code.length == CODE_LENGTH
        }

        val secondsLeftFormatted: String get() {
            val min = secondsLeft / 60
            val secNum = secondsLeft % 60
            val sec: String = if (secNum <= 10) "0$secNum" else secNum.toString()
            return "$min:$sec"
        }

        companion object {
            private const val TIME_BETWEEN_CODES_SECONDS = 60
            const val CODE_LENGTH = 6
        }
    }
}
