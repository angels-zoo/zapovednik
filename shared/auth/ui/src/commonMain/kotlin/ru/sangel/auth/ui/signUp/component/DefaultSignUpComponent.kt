package ru.sangel.auth.ui.signUp.component

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import io.github.vinceglb.filekit.FileKit
import io.github.vinceglb.filekit.PlatformFile
import io.github.vinceglb.filekit.dialogs.FileKitType
import io.github.vinceglb.filekit.dialogs.openFilePicker
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import ru.sangel.auth.contract.AuthRepository
import ru.sangel.auth.ui.signUp.component.entities.ModelSignUp
import ru.sangel.auth.ui.signUp.component.entities.PersonalInfo
import ru.sangel.zaya.data.users.user_local.UserLocalRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import ru.sangel.zaya.presentation.entities.States
import ru.sangel.zaya.presentation.utils.Validator
import sangel.shared.auth.ui.generated.resources.Res
import sangel.shared.auth.ui.generated.resources.load_photo
import kotlin.coroutines.CoroutineContext

class DefaultSignUpComponent(
    personalInfoTypes: List<PersonalInfo.InfoType>,
    private val authRepository: AuthRepository,
    private val onBack: () -> Unit,
    private val toMain: () -> Unit,
    private val userRepo: UserLocalRepository,
    private val registrationToken: String,
    phoneNumber: String,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO,
) : SignUpComponent, BaseComponent(componentContext, coroutineContext) {

    private val _model = MutableValue(ModelSignUp.Companion.init(phoneNumber, personalInfoTypes))
    override val model: Value<ModelSignUp> = _model

    override fun changePersonalInfoText(personalInfo: PersonalInfo) {
        _model.update { model ->
            model.copy(
                personalInfos = model.personalInfos.map { if (it.infoType == personalInfo.infoType) personalInfo else it }
            )
        }
    }

    override fun signUp() {
        coroutineScope.launchWithExceptionHandler {
            _model.update { it.copy(state = States.Loading) }

            val foundedCode =
                model.value.personalInfos.firstOrNull { it.infoType == PersonalInfo.InfoType.ORGANIZATION_CODE }
            val foundedEmail = model.value.personalInfos.firstOrNull { it.infoType == PersonalInfo.InfoType.EMAIL }

            val login = foundedCode ?: foundedEmail

            if (login == null) {
                return@launchWithExceptionHandler
            }

            val isLoginValid = when (login.infoType) {
                PersonalInfo.InfoType.EMAIL -> Validator.isValidEmail(login.text)
                PersonalInfo.InfoType.ORGANIZATION_CODE -> Validator.isValidOrganizationCode(login.text)
                else -> false
            }
            if (!isLoginValid) {
                _model.update { it.copy(state = States.Error("Email не соответсвует формату")) }
                return@launchWithExceptionHandler
            }
            val firstName = getPersonalInfo(PersonalInfo.InfoType.FIRST_NAME)?.text ?: return@launchWithExceptionHandler
            val surname = getPersonalInfo(PersonalInfo.InfoType.LAST_NAME)?.text ?: return@launchWithExceptionHandler
            val patronymic =
                getPersonalInfo(PersonalInfo.InfoType.MIDDLE_NAME)?.text.takeIf { it?.isNotBlank() == true }
            val phone = getPersonalInfo(PersonalInfo.InfoType.PHONE)?.text ?: return@launchWithExceptionHandler

            try {
                val result = authRepository.registration(
                    registrationToken = registrationToken,
                    name = firstName,
                    surname = surname,
                    patronymic = patronymic,
                    phone = phone,
                    login = login.text
                )
                result.fold(
                    onSuccess = { registration ->
                        if (registration.accessToken != null && registration.refreshToken != null) {
                            userRepo.setUserName(firstName)
                            userRepo.setUserSurname(surname)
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
        }
    }

    private fun getPersonalInfo(type: PersonalInfo.InfoType): PersonalInfo? =
        model.value.personalInfos.firstOrNull { it.infoType == type }

    override fun onBack() {
        onBack.invoke()
    }

    override suspend fun requestUserImage(): PlatformFile? {
        return FileKit.openFilePicker(type = FileKitType.Image, Res.string.load_photo.toString())
    }
}
