package ru.sangel.zaya.presentation.components.login.checkCode

import android.util.Log
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import com.arkivanov.essenty.backhandler.BackHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.sangel.zaya.data.auth.AuthRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import ru.sangel.zaya.presentation.entities.States
import ru.sangel.zaya.presentation.utils.coroutineExceptionHandler
import kotlin.coroutines.CoroutineContext

class DefaultConfirmCodeComponent(
    private val authRepository: AuthRepository,
    private val componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO,
) : ConfirmCodeComponent, BaseComponent(componentContext, coroutineContext) {

    private val _model = MutableValue(ConfirmCodeComponent.Model())
    override val model: Value<ConfirmCodeComponent.Model> = _model

    override fun onCodeChanges(code: String) {
        _model.update {
            ConfirmCodeComponent.Model(code, it.timer, it.state)
        }
    }

    override fun backToSignIn() {
        TODO()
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
