package ru.sangel.auth.ui.signUp.component.entities

import ru.sangel.zaya.presentation.entities.States

data class ModelSignUp(
    val isPhotoLoaded: Boolean,
    val personalInfos: List<PersonalInfo>,
    val consents: List<Consent>,
    val state: States = States.Loaded,
) {
    val canRegister: Boolean
        get() {
            return consents.all { it.isChecked } && isPhotoLoaded
                    && personalInfos.all { it.validity == PersonalInfo.Validity.VALID }
        }

    companion object {
        fun init(
            phoneNumber: String,
            personalInfoTypes: List<PersonalInfo.InfoType>,
            consents: List<Consent> = Consent.ConsentType.entries.map { Consent(consentType = it) },
        ): ModelSignUp =
            ModelSignUp(
                isPhotoLoaded = false,
                personalInfos = personalInfoTypes.map {
                    if (it != PersonalInfo.InfoType.PHONE) PersonalInfo(it) else PersonalInfo(it, phoneNumber)
                },
                consents = consents,
                state = States.Loaded,
            )
    }
}
