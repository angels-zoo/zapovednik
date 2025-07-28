package presentation.components.root.main.settings.account

import com.arkivanov.decompose.ComponentContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultSettingsAccountComponent(
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : SettingsAccountComponent, BaseComponent(componentContext, coroutineContext) {
}