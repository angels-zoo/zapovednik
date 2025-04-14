package ru.sangel.zaya.presentation.components.login.signUp

import android.net.Uri
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.slot.ChildSlot
import com.arkivanov.decompose.router.slot.SlotNavigation
import com.arkivanov.decompose.router.slot.activate
import com.arkivanov.decompose.router.slot.childSlot
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import kotlinx.coroutines.Dispatchers
import kotlinx.serialization.Serializable
import ru.sangel.zaya.data.auth.AuthRepository
import ru.sangel.zaya.data.users.user_local.UserLocalRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import ru.sangel.zaya.presentation.components.login.signUp.consents.ConsentTextComponent
import ru.sangel.zaya.presentation.components.login.signUp.consents.DefaultConsentTextComponent
import ru.sangel.zaya.presentation.components.login.signUp.entities.Consent
import ru.sangel.zaya.presentation.components.login.signUp.entities.ModelSignUp
import ru.sangel.zaya.presentation.components.login.signUp.entities.PersonalInfo
import ru.sangel.zaya.presentation.entities.States
import ru.sangel.zaya.presentation.utils.Validator
import kotlin.coroutines.CoroutineContext

class DefaultSignUpComponent(
    private val authRepository: AuthRepository,
    private val onBack: () -> Unit,
    private val toMain: () -> Unit,
    private val userRepo: UserLocalRepository,
    private val registrationToken: String,
    phoneNumber: String,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO,
) : SignUpComponent, BaseComponent(componentContext, coroutineContext) {

    private val _model = MutableValue(ModelSignUp.init(phoneNumber))
    override val model: Value<ModelSignUp> = _model

    private val slotNavigation = SlotNavigation<SignUpConfig>()
    override val consentTextWindowSlot: Value<ChildSlot<*, ConsentTextComponent>> = childSlot(
        source = slotNavigation,
        serializer = SignUpConfig.serializer(), // Or null to disable navigation state saving
        handleBackButton = true, // Close the dialog on back button press
    ) { config, childComponentContext ->
        DefaultConsentTextComponent(
            consentType = config.consentType,
            componentContext = childComponentContext
        )
    }

    override fun changePersonalInfoText(personalInfo: PersonalInfo) {
        _model.update { model ->
            when (personalInfo.infoType) {
                PersonalInfo.InfoType.LAST_NAME -> model.copy(
                    lastName = model.lastName.copy(text = personalInfo.text)
                )

                PersonalInfo.InfoType.FIRST_NAME -> model.copy(
                    firstName = model.firstName.copy(text = personalInfo.text)
                )

                PersonalInfo.InfoType.MIDDLE_NAME -> model.copy(
                    middleName = model.middleName.copy(text = personalInfo.text)
                )

                PersonalInfo.InfoType.EMAIL -> model.copy(
                    email = model.email.copy(text = personalInfo.text)
                )

                PersonalInfo.InfoType.PHONE -> model.copy(
                    phone = model.phone.copy(text = personalInfo.text)
                )
            }
        }
    }

    override fun signUp() {
        coroutineScope.launchWithExceptionHandler {
            _model.update { it.copy(state = States.Loading) }

            if (Validator.isValidEmail(_model.value.email.text)) {
                try {
                    val patronymic = model.value.middleName.text.takeIf { it.isNotBlank() }

                    val result = authRepository.registration(
                        registrationToken = registrationToken,
                        email = model.value.email.text,
                        name = model.value.firstName.text,
                        surname = model.value.firstName.text,
                        patronymic = patronymic,
                        phone = model.value.phone.text
                    )
                    result.fold(
                        onSuccess = { registration ->
                            if (registration.accessToken != null && registration.refreshToken != null) {
                                userRepo.setUserName(model.value.firstName.text)
                                userRepo.setUserSurname(model.value.lastName.text)
                                toMain()
                            } else {
                                _model.update { it.copy(state = States.Error("Tokens are missing")) }
                            }
                        },
                        onFailure = { error ->
                            _model.update { it.copy(state = States.Error("Registration error: ${error.message}")) }
                        }
                    )
                } catch (e: Exception) {
                    _model.update { it.copy(state = States.Error("Registration error")) }
                }
            } else {
                _model.update { it.copy(state = States.Error("Email не соответсвует формату")) }
            }
        }
    }

    override fun onBack() {
        onBack.invoke()
    }

    override fun setUserImage(uri: Uri): Boolean {
        return userRepo.setUserImage(uri)
    }

    override suspend fun getUserImageFilePath(): String? {
        return userRepo.getMyUser().imageFilePath
    }

    override fun onConsentBoxClick(consent: Consent) {
        _model.update { model ->
            val newConsents = model.consents.toMutableList().also { list ->
                list.replaceAll {
                    if (it == consent) consent.copy(isChecked = !consent.isChecked) else it
                }
            }
            model.copy(
                consents = newConsents
            )
        }
    }

    override fun onConsentLinkClick(consent: Consent) {
        slotNavigation.activate(SignUpConfig(consent.consentType))
    }

    override fun onPhotoLoaded() {
        _model.update { it.copy(isPhotoLoaded = true) }
    }

    @Serializable
    data class SignUpConfig(
        val consentType: Consent.ConsentType
    )
}
