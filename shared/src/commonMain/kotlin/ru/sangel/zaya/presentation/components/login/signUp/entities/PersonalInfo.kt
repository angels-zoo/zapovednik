package ru.sangel.zaya.presentation.components.login.signUp.entities

import ru.sangel.zaya.presentation.utils.Validator

data class PersonalInfo(
    val infoType: InfoType,
    val text: String = ""
) {
    // TODO("Сделать нормальную обработку плохого ввода + написать UI с подсказками)
    private val validityForNames = {
        if (text.isBlank()) Validity.EMPTY
        // this regex does not allow any digits in a name
        else if (Regex("""^.*[0-9]+.*""").matches(text)) Validity.INVALID
        else Validity.VALID
    }
    val validity: Validity get() = when(infoType) {
        InfoType.FIRST_NAME -> validityForNames()
        InfoType.LAST_NAME -> validityForNames()
        InfoType.MIDDLE_NAME -> validityForNames()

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
    }.also { println("type = $infoType, valid = $it") }

    enum class Validity {
        EMPTY, VALID, INVALID
    }

    enum class InfoType {
        LAST_NAME, FIRST_NAME, MIDDLE_NAME, EMAIL, PHONE
    }
}