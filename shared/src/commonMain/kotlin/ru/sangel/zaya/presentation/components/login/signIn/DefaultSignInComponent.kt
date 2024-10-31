package ru.sangel.zaya.presentation.components.login.signIn

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import kotlinx.coroutines.Dispatchers
import ru.sangel.zaya.data.auth.AuthRepository
import ru.sangel.zaya.data.firebase.FirebaseRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import ru.sangel.zaya.presentation.entities.States
import kotlin.coroutines.CoroutineContext

class DefaultSignInComponent(
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO,
    private val authRepository: AuthRepository,
    private val firebaseRepository: FirebaseRepository,
    private val toCheckCode: () -> Unit,
    private val toSignUp: (email: String) -> Unit,
) : SignInComponent, BaseComponent(componentContext, coroutineContext) {

    private val _model = MutableValue(SignInComponent.Model())
    override val model: Value<SignInComponent.Model> = _model

    override fun onPhoneFieldChange(phone: String) {
        _model.update {
            it.copy(
                phoneTextField = phone,
                canNavigateToNextScreen = phone.isValidRussianPhoneNumber()
            )
        }
    }

    override fun signIn() {
        _model.update { it.copy(state = States.Loading) }
        val messagingToken = firebaseRepository.getMessagingToken()
        messagingToken.addOnSuccessListener { token ->
            coroutineScope.launchWithExceptionHandler {
                // TODO(#476115)
            }
        }
        messagingToken.addOnFailureListener { exception ->
            _model.update { it.copy(state = States.Error(exception.localizedMessage ?: "")) }
        }
    }

    override fun toSignUp() = toSignUp(model.value.phoneTextField)

    override fun toCheckCode() {
        toCheckCode.invoke()
    }

    override fun onException(error: String?) {
        if (error == null) return
        _model.update {
            it.copy(
                state = States.Error(error),
            )
        }
    }

    companion object {
        private const val PHONE_PATTERN = """^(8|\+7)[\- ]?\(?\d{3}\)?[\- ]?\d{3}[\- ]?\d{2}[\- ]?\d{2}${'$'}"""
        private fun String.isValidRussianPhoneNumber() = Regex(PHONE_PATTERN).matches(this)
    }
}
