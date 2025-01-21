package ru.sangel.zaya.presentation.components.login.signIn

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import kotlinx.coroutines.Dispatchers
import ru.sangel.zaya.data.auth.AuthRepository
import ru.sangel.zaya.data.firebase.FirebaseRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import ru.sangel.zaya.presentation.components.login.signIn.SignInComponent.PhoneValidity
import ru.sangel.zaya.presentation.entities.States
import ru.sangel.zaya.presentation.utils.Validator
import kotlin.coroutines.CoroutineContext

class DefaultSignInComponent(
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO,
    private val authRepository: AuthRepository,
    private val firebaseRepository: FirebaseRepository,
    private val toCheckCode: (phoneNumber: String) -> Unit,
) : SignInComponent, BaseComponent(componentContext, coroutineContext) {

    private val _model = MutableValue(SignInComponent.Model())
    override val model: Value<SignInComponent.Model> = _model

    override fun onPhoneFieldChange(phone: String) {
        val stripped = phone.strippedPhone()
        val isValidPhoneNumber = Validator.isValidRussianPhoneNumber("+7$stripped")
        val phoneValidity = when (stripped.length) {
            NUMBERS_AFTER_COUNTRY_CODE -> if (isValidPhoneNumber) PhoneValidity.Valid else PhoneValidity.Invalid
            else -> PhoneValidity.None
        }
        _model.update {
            it.copy(
                phoneTextField = stripped,
                phoneValidity = phoneValidity,
                canNavigateToNextScreen = isValidPhoneNumber
            )
        }
    }

    override fun toCheckCode() {
        val phoneNumberFormatted = "+7${_model.value.phoneTextField}"
        coroutineScope.launchWithExceptionHandler {
            authRepository.authPhone(phoneNumberFormatted)
        }
        toCheckCode(phoneNumberFormatted)
    }

    override fun onException(error: String?) {
        super.onException(error)
        if (error == null) return
        _model.update {
            it.copy(
                state = States.Error(error),
            )
        }
    }

    private fun String.strippedPhone() = Regex(NOT_NUMBERS_PATTERN)
        .replace(this, "").trim().take(NUMBERS_AFTER_COUNTRY_CODE)

    companion object {
        private const val NOT_NUMBERS_PATTERN = "[^0-9]"
        const val NUMBERS_AFTER_COUNTRY_CODE = 10
    }
}
