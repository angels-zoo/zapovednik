package ru.sangel.zaya.presentation.components.login.signUp

import com.arkivanov.decompose.value.Value
import ru.sangel.zaya.presentation.components.login.signUp.entities.Consent
import ru.sangel.zaya.presentation.components.login.signUp.entities.ModelSignUp
import ru.sangel.zaya.presentation.components.login.signUp.entities.PersonalInfo

interface SignUpComponent {

    val model: Value<ModelSignUp>

    fun changePersonalInfoText(personalInfo: PersonalInfo)

    fun changePhoto(isPhotoLoaded: Boolean)

    fun onConsentBoxClick(consent: Consent)

    fun singUp()

    fun onBack()
}
