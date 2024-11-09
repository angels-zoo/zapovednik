package ru.sangel.zaya.presentation.components.login.signUp

import android.graphics.Bitmap
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import kotlinx.coroutines.Dispatchers
import ru.sangel.zaya.data.auth.AuthRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import ru.sangel.zaya.presentation.entities.States
import ru.sangel.zaya.presentation.utils.Validator
import kotlin.coroutines.CoroutineContext

/**
 * @param toCheckCode navigate with phone number, on which the sms will be sent
 */
class DefaultSignUpComponent(
    private val authRepository: AuthRepository,
    private val phoneNumber: String,
    private val onBack: () -> Unit,
    private val toCheckCode: (String) -> Unit,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO,
) : SignUpComponent, BaseComponent(componentContext, coroutineContext) {

    private val _model = MutableValue(SignUpComponent.Model.init())
    override val model: Value<SignUpComponent.Model> = _model

    override fun onException(error: String?) {
        TODO("Not yet implemented")
    }

    override fun changeFirstName(name: String) = _model.update { it.copy(firstName = name) }

    override fun changePhone(phone: String) = _model.update { it.copy(phoneNumber = phone) }

    override fun changeMail(mail: String) = _model.update { it.copy(email = mail) }

    override fun changePassword(password: String) = _model.update { it.copy(password = password) }

    override fun singUp() {
        coroutineScope.launchWithExceptionHandler {
            with(model.value) {
                _model.update {
                    it.copy(state = States.Loading)
                }
                if (Validator.isValidEmail(email)) {
                    authRepository.signUp(
                        email = email,
                        password = password,
                        firstName = firstName,
                        secondName = secondName,
                        middleName = middleName,
                        phone = phoneNumber,
                    )
                    toCheckCode(TODO())
                } else {
                    _model.update {
                        it.copy(state = States.Error("Email не соответсвует формату"))
                    }
                }
            }
        }
    }

    override fun onBack() {
        onBack.invoke()
    }

    override fun onConsentBoxClick(consent: SignUpComponent.Consent) {
        _model.update { model ->
            val newConsents = model.consents.toMutableList().also { list -> list.replaceAll {
                if (it == consent) consent.copy(isChecked = !consent.isChecked) else it
            } }
            model.copy(
                consents = newConsents
            )
        }
    }

    override fun changePhoto(bitmap: Bitmap) {
        _model.update { it.copy(photo = bitmap) }
    }
}
