package ru.sangel.auth.ui.signUp

import android.net.Uri
import com.arkivanov.decompose.router.slot.ChildSlot
import com.arkivanov.decompose.value.Value
import ru.sangel.auth.ui.signUp.consents.ConsentTextComponent
import ru.sangel.auth.ui.signUp.entities.Consent
import ru.sangel.auth.ui.signUp.entities.ModelSignUp
import ru.sangel.auth.ui.signUp.entities.PersonalInfo

interface SignUpComponent {

    val model: Value<ModelSignUp>

    val consentTextWindowSlot: Value<ChildSlot<*, ConsentTextComponent>>

    fun changePersonalInfoText(personalInfo: PersonalInfo)

    fun onPhotoLoaded()

    fun onConsentBoxClick(consent: Consent)

    fun onConsentLinkClick(consent: Consent)

    fun signUp()

    fun onBack()

    fun setUserImage(uri: Uri): Boolean

    suspend fun getUserImageFilePath(): String?
}
