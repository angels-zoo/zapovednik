package ru.sangel.auth.ui.checkCode.component

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import com.arkivanov.essenty.lifecycle.doOnCreate
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import ru.sangel.auth.contract.AuthRepository
import ru.sangel.auth.ui.timer
import ru.sangel.zaya.presentation.components.BaseComponent
import ru.sangel.zaya.presentation.entities.States
import kotlin.coroutines.CoroutineContext
import kotlin.time.Duration.Companion.seconds

class DefaultConfirmCodeComponent(
    private val authRepository: AuthRepository,
    override val phoneNumber: String,
    private val backToSignIn: () -> Unit,
    private val onCodeCorrectAndUserSignedUp: () -> Unit,
    private val onCodeCorrectAndUserNotSignedUp: (phone: String, registrationToken: String) -> Unit,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : ConfirmCodeComponent, BaseComponent(componentContext, coroutineContext) {

    private val _model = MutableValue(ConfirmCodeComponent.Model())
    override val model: Value<ConfirmCodeComponent.Model> = _model

    init {
        lifecycle.doOnCreate {
            startTimer()
        }
    }

    override fun onCodeChanges(code: String) {
        _model.update {
            it.copy(code = code)
        }
    }

    override fun backToSignIn() {
        backToSignIn.invoke()
    }

    override fun enter() {
        if (_model.value.isCodeValid) {
            _model.update { it.copy(state = States.Loading) }
            coroutineScope.launchWithExceptionHandler {
                val result = isAuthorized()
                result.fold(
                    onSuccess = { responseEntity ->
                        if (responseEntity.is_authorized) onCodeCorrectAndUserSignedUp()
                        else responseEntity.registrationToken?.let {
                            onCodeCorrectAndUserNotSignedUp(phoneNumber, it)
                        }
                    },
                    onFailure = { error ->
                        _model.update {
                            it.copy(state = States.Error(error.message ?: "Auth error"))
                        }
                    }
                )
            }
        }
    }

    override fun resendCode() {
        startTimer()
    }

    override fun onException(error: String?) {
        _model.update {
            it.copy(
                state = States.Error(error.toString())
            )
        }
    }

    private suspend fun isAuthorized(): Result<ru.sangel.auth.contract.CheckCodeResponseEntity> {
        val code = _model.value.code
        return authRepository.checkCode(phoneNumber, code)
    }

    private fun startTimer() {
        timer(period = 1.seconds.inWholeMilliseconds) {
            _model.update {
                val newSeconds = (it.secondsLeft - 1)
                    .coerceIn(0..ConfirmCodeComponent.Model.Companion.TIME_BETWEEN_CODES_SECONDS)
                it.copy(
                    secondsLeft = newSeconds
                )
            }
            return@timer _model.value.secondsLeft == 0
        }
    }
}
