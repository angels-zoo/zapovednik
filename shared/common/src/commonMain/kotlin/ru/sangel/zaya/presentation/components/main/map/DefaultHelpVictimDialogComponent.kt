package ru.sangel.zaya.presentation.components.main.map

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultHelpVictimDialogComponent(
    private val victimId: String,
    private val closeDialog: () -> Unit,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : BaseComponent(componentContext, coroutineContext), HelpVictimDialogComponent {

    private val _model = MutableValue(HelpVictimDialogComponent.Model.Loading)
    override val model: Value<HelpVictimDialogComponent.Model> = _model

    init {
        coroutineScope.launchWithExceptionHandler {
            // TODO("Запрос инфы по ивенту, обновление стейта экрана")
        }
    }

    override fun helpVictim() {
        // TODO("Not yet implemented")
    }

    override fun closeDialog() {
        closeDialog.invoke()
    }

}