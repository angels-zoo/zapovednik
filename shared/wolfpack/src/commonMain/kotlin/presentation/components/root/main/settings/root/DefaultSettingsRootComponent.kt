package presentation.components.root.main.settings.root

import com.arkivanov.decompose.ComponentContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultSettingsRootComponent(
    private val toAccount: () -> Unit,
    private val toAbout: () -> Unit,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO,
) : SettingsRootComponent, BaseComponent(componentContext, coroutineContext) {

    override fun navigateToAccount() = toAccount()
    override fun navigateToAbout() = toAbout()
}