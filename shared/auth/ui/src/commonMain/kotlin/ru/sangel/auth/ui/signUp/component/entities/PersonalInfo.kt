package ru.sangel.auth.ui.signUp.component.entities

import ru.sangel.zaya.presentation.utils.Validator

data class PersonalInfo(
    val infoType: InfoType,
    val text: String = ""
) {
    private val validityForNames = {
        if (text.isBlank()) Validity.EMPTY
        // this regex does not allow any digits in a name
        else if (Regex("""^.*[0-9]+.*""").matches(text)) Validity.INVALID
        else Validity.VALID
    }
    val validity: Validity get() = when(infoType) {
        InfoType.FIRST_NAME -> validityForNames()
        InfoType.LAST_NAME -> validityForNames()
        InfoType.MIDDLE_NAME -> if (text.isBlank()) Validity.VALID else validityForNames()

        InfoType.EMAIL -> {
            if (text.isBlank()) Validity.EMPTY
            else if (Validator.isValidEmail(text)) Validity.VALID
            else Validity.INVALID
        }
        InfoType.PHONE -> {
            if (text.isBlank()) Validity.EMPTY
            else if (Validator.isValidRussianPhoneNumber(text)) Validity.VALID
            else Validity.INVALID
        }

        InfoType.ORGANIZATION_CODE -> {
            if (text.isBlank()) Validity.EMPTY
            else if (text.length == 7) Validity.VALID
            else Validity.INVALID
        }
    }

    enum class Validity {
        EMPTY, VALID, INVALID
    }

    enum class InfoType {
        LAST_NAME, FIRST_NAME, MIDDLE_NAME, EMAIL, ORGANIZATION_CODE, PHONE
    }


    companion object {
        fun getZayaInfoTypes() = getDefaultInfoTypes() + InfoType.PHONE + InfoType.EMAIL

        fun getWolfpackInfoTypes() = getDefaultInfoTypes() + InfoType.ORGANIZATION_CODE

        private fun getDefaultInfoTypes() = listOf(
            InfoType.LAST_NAME, InfoType.FIRST_NAME, InfoType.MIDDLE_NAME
        )
    }
}
