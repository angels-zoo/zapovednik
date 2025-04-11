package ru.sangel.zaya.presentation.components.login.checkCode

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import com.arkivanov.essenty.lifecycle.doOnCreate
import kotlinx.coroutines.Dispatchers
import ru.sangel.zaya.data.auth.AuthRepository
import ru.sangel.zaya.data.auth.entities.CheckCodeResponseEntity
import ru.sangel.zaya.presentation.components.BaseComponent
import ru.sangel.zaya.presentation.components.login.checkCode.ConfirmCodeComponent.Model
import ru.sangel.zaya.presentation.entities.States
import kotlin.concurrent.fixedRateTimer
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

    private val _model = MutableValue(Model())
    override val model: Value<Model> = _model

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

    private suspend fun isAuthorized(): Result<CheckCodeResponseEntity> {
        val code = _model.value.code
        return authRepository.checkCode(phoneNumber, code)
    }

    private fun startTimer() {
        fixedRateTimer(period = 1.seconds.inWholeMilliseconds) {
            _model.update {
                val newSeconds = (it.secondsLeft - 1)
                    .coerceIn(0..Model.TIME_BETWEEN_CODES_SECONDS)
                if (newSeconds == 0) this.cancel()
                it.copy(
                    secondsLeft = newSeconds
                )
            }
        }
    }
}
