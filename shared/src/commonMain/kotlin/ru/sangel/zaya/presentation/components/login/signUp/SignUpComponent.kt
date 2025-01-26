package ru.sangel.zaya.presentation.components.login.signUp

import com.arkivanov.decompose.router.slot.ChildSlot
import com.arkivanov.decompose.value.Value
import ru.sangel.zaya.presentation.components.login.signUp.consents.ConsentTextComponent
import ru.sangel.zaya.presentation.components.login.signUp.entities.Consent
import ru.sangel.zaya.presentation.components.login.signUp.entities.ModelSignUp
import ru.sangel.zaya.presentation.components.login.signUp.entities.PersonalInfo

interface SignUpComponent {

    val model: Value<ModelSignUp>

    val consentTextWindowSlot: Value<ChildSlot<*, ConsentTextComponent>>

    fun changePersonalInfoText(personalInfo: PersonalInfo)

    fun changePhoto(isPhotoLoaded: Boolean)

    fun onConsentBoxClick(consent: Consent)

    fun onConsentLinkClick(consent: Consent)

    fun signUp()

    fun onBack()
}
