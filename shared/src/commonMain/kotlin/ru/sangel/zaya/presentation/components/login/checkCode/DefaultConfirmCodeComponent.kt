package ru.sangel.zaya.presentation.components.login.checkCode

import android.util.Log
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import kotlinx.coroutines.Dispatchers
import ru.sangel.zaya.data.auth.AuthRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultConfirmCodeComponent(
    private val authRepository: AuthRepository,
    override val phoneNumber: String,
    private val backToSignIn: () -> Unit,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : ConfirmCodeComponent, BaseComponent(componentContext, coroutineContext) {

    private val _model = MutableValue(ConfirmCodeComponent.Model())
    override val model: Value<ConfirmCodeComponent.Model> = _model

    override fun onCodeChanges(code: String) {
        _model.update {
            ConfirmCodeComponent.Model(code, it.secondsLeft, it.state,)
        }
    }

    override fun backToSignIn() {
        backToSignIn.invoke()
    }

    override fun enter() {
        TODO("Not yet implemented")
    }

    override fun resendCode() {
        TODO("Not yet implemented")
    }

    override fun onException(error: String?) {
        Log.d("TAG", error.toString())
    }

}
