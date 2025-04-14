package ru.sangel.zaya.presentation.components.main.settings.account.passport_data.entities

import ru.sangel.zaya.presentation.utils.Validator

data class PassportDataField(
    val text: String = "",
    val fieldType: PassportFieldType,
    val isValid: Validity,
){

    private val validityForNames = {
        if (text.isBlank()) Validity.EMPTY

        else if (Regex("""^.*[0-9]+.*""").matches(text)) Validity.INVALID
        else Validity.VALID
    }

    val validityStatus: Validity get() = when (fieldType) {
        PassportFieldType.SURNAME,
        PassportFieldType.NAME -> validityForNames()

        PassportFieldType.SECOND_NAME -> {
            if (text.isBlank()) Validity.VALID else validityForNames()
        }

        PassportFieldType.PASSPORT_SERIES -> {
            if (text.length == 4) Validity.VALID else Validity.INVALID
        }

        PassportFieldType.PASSPORT_NUMBER -> {
            if (text.length == 6) Validity.VALID else Validity.INVALID
        }

        PassportFieldType.PASSPORT_AGENCY,
        PassportFieldType.REGISTRATION_ADDRESS,
        PassportFieldType.HOUSE_NUM,
        PassportFieldType.ROOM_NUM -> {
            if (text.isNotBlank()) Validity.VALID else Validity.EMPTY
        }

        PassportFieldType.PASSPORT_CODE -> {
            if (Validator.isValidPassportCode(text)) Validity.VALID else Validity.INVALID
        }

        PassportFieldType.BLOCK_NUM -> Validity.VALID
    }

    enum class Validity {
        EMPTY, VALID, INVALID
    }
}

enum class PassportFieldType {
    SURNAME,
    NAME,
    SECOND_NAME,
    PASSPORT_SERIES,
    PASSPORT_NUMBER,
    PASSPORT_AGENCY,
    PASSPORT_CODE,
    REGISTRATION_ADDRESS,
    HOUSE_NUM,
    BLOCK_NUM,
    ROOM_NUM,
}