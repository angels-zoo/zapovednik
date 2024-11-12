package ru.sangel.zaya.presentation.components.login.signUp.entities

import ru.sangel.zaya.presentation.entities.States

data class ModelSignUp(
    val isPhotoLoaded: Boolean,

    val lastName: PersonalInfo,
    val firstName: PersonalInfo,
    val middleName: PersonalInfo,
    val phone: PersonalInfo,
    val email: PersonalInfo,

    val consents: List<Consent>,
    val state: States = States.Loaded
) {
    val canRegister: Boolean get() {
        return consents.all { it.isChecked }
                && isPhotoLoaded
                && phone.validity == PersonalInfo.Validity.VALID
                && firstName.validity == PersonalInfo.Validity.VALID
                && middleName.validity == PersonalInfo.Validity.VALID
                && phone.validity == PersonalInfo.Validity.VALID
                && email.validity == PersonalInfo.Validity.VALID
    }

    companion object {
        fun init(): ModelSignUp =
            ModelSignUp(
                isPhotoLoaded = false,

                lastName = PersonalInfo(PersonalInfo.InfoType.LAST_NAME),
                firstName = PersonalInfo(PersonalInfo.InfoType.FIRST_NAME),
                middleName = PersonalInfo(PersonalInfo.InfoType.MIDDLE_NAME),
                phone = PersonalInfo(PersonalInfo.InfoType.PHONE),
                email = PersonalInfo(PersonalInfo.InfoType.EMAIL),

                consents = Consent.ConsentType.entries.map { Consent(consentType = it) },
                state = States.Loaded,
            )
    }
}