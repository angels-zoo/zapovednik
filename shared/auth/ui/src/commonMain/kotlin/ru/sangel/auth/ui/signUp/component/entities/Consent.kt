package ru.sangel.auth.ui.signUp.component.entities

data class Consent(
    val consentType: ConsentType,
    val isChecked: Boolean = false
) {
    enum class ConsentType {
        USER_AGREEMENT, PERSONAL_DATA, RULES_OF_DEVICE_USE
    }
}
