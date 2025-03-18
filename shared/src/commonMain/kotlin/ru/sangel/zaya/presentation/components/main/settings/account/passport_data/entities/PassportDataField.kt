package ru.sangel.zaya.presentation.components.main.settings.account.passport_data.entities

data class PassportDataField(
    val text: String = "",
    val fieldType: PassportFieldType
)

enum class PassportFieldType {
    SURNAME,
    NAME,
    SECOND_NAME,
    PASSPORT_SERIES,
    PASSPORT_NUMBER,
    REGISTRATION_ADDRESS,
    HOUSE_NUM,
    BLOCK_NUM,
    ROOM_NUM,
}
