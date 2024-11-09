package ru.sangel.zaya.presentation.components.login.signUp

import android.graphics.Bitmap
import androidx.core.text.isDigitsOnly
import com.arkivanov.decompose.value.Value
import ru.sangel.zaya.presentation.entities.States
import ru.sangel.zaya.presentation.utils.Validator

interface SignUpComponent {
    val model: Value<Model>

    fun changeFirstName(name: String)

    fun changePhone(phone: String)

    fun changeMail(mail: String)

    fun changePassword(password: String)

    fun changePhoto(bitmap: Bitmap)

    fun onConsentBoxClick(consent: Consent)

    fun singUp()

    fun onBack()

    data class Model(
        val photo: Bitmap?,
        val personalInfo: List<PersonalInfo>,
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
            return consents.all { it.isChecked } && photo != null
                    && personalInfo.all { it.validity == PersonalInfo.Validity.VALID }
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
                    consents = Consent.ConsentType.entries.map { Consent(consentType = it) },
                    personalInfo = listOf(
                        PersonalInfo(
                            placeholder = "Фамилия",
                            inputType = PersonalInfo.KeyboardInputType.NAME
                        ),
                        PersonalInfo(
                            placeholder = "Имя",
                            inputType = PersonalInfo.KeyboardInputType.NAME
                        ),
                        PersonalInfo(
                            placeholder = "Отчество",
                            inputType = PersonalInfo.KeyboardInputType.NAME
                        ),
                        PersonalInfo(
                            placeholder = "Телефон",
                            inputType = PersonalInfo.KeyboardInputType.PHONE
                        ),
                        PersonalInfo(
                            placeholder = "Почта",
                            inputType = PersonalInfo.KeyboardInputType.EMAIL
                        )
                    )
                )
        }
    }

    data class PersonalInfo(
        val inputType: KeyboardInputType,
        val placeholder: String,
        val text: String = ""
    ) {
        // TODO("Сделать нормальную обработку плохого ввода + написать UI с подсказками)
        val validity: Validity get() = when(inputType) {
            KeyboardInputType.NAME -> {
                if (text.isBlank()) Validity.EMPTY
                else if (text.isDigitsOnly()) Validity.INVALID
                else Validity.VALID
            }
            KeyboardInputType.EMAIL -> {
                if (text.isBlank()) Validity.EMPTY
                else if (Validator.isValidEmail(text)) Validity.VALID
                else Validity.INVALID
            }
            KeyboardInputType.PHONE -> {
                if (text.isBlank()) Validity.EMPTY
                else if (Validator.isValidRussianPhoneNumber(text)) Validity.INVALID
                else Validity.VALID
            }
        }

        enum class Validity {
            EMPTY, VALID, INVALID
        }

        enum class KeyboardInputType {
            NAME, EMAIL, PHONE
        }
    }

    data class Consent(
        val consentType: ConsentType,
        val isChecked: Boolean = false
    ) {
        enum class ConsentType {
            USER_AGREEMENT, PERSONAL_DATA, RULES_OF_DEVICE_USE
        }
    }
}
