package ru.sangel.zaya.presentation.components.login.checkCode

import android.util.Log
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import com.arkivanov.essenty.lifecycle.doOnCreate
import kotlinx.coroutines.Dispatchers
import ru.sangel.zaya.data.auth.AuthRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext
import ru.sangel.zaya.presentation.components.login.checkCode.ConfirmCodeComponent.Model
import kotlin.concurrent.fixedRateTimer
import kotlin.time.Duration.Companion.seconds

class DefaultConfirmCodeComponent(
    private val authRepository: AuthRepository,
    override val phoneNumber: String,
    private val backToSignIn: () -> Unit,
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
        TODO("Not yet implemented")
    }

    override fun resendCode() {
        startTimer()
    }

    override fun onException(error: String?) {
        // TODO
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
