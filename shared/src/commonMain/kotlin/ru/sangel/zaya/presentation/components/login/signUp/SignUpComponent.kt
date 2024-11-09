package ru.sangel.zaya.presentation.components.login.signUp

import android.graphics.Bitmap
import com.arkivanov.decompose.value.Value
import ru.sangel.zaya.presentation.entities.States

interface SignUpComponent {
    val model: Value<Model>

    fun changeName(name: String)

    fun changePhone(phone: String)

    fun changeMail(mail: String)

    fun changePassword(password: String)

    fun singUp()

    fun onBack()

    fun onConsentBoxClick(consent: Consent)

    data class Model(
        val photo: Bitmap?,
        val firstName: String,
        val secondName: String,
        val middleName: String,
        val phoneNumber: String,
        val email: String,
        val password: String,
        val state: States,
        val consents: List<Consent>
    ) {
        val canRegister: Boolean get() {
            return consents.all { it.isChecked }
        }

        companion object {
            fun init(): Model =
                Model(
                    photo = null,
                    firstName = "",
                    secondName = "",
                    middleName = "",
                    phoneNumber = "",
                    email = "",
                    password = "",
                    state = States.Loaded,
                    consents = Consent.Type.entries.map { Consent(type = it) }
                )
        }
    }

    data class Consent(
        val type: Type,
        val isChecked: Boolean = false
    ) {
        enum class Type {
            USER_AGREEMENT, PERSONAL_DATA, RULES_OF_DEVICE_USE
        }
    }
}
