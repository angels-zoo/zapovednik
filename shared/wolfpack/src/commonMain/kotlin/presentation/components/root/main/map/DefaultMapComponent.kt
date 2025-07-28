package presentation.components.root.main.map

import com.arkivanov.decompose.ComponentContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultMapComponent(
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : MapComponent, BaseComponent(componentContext, coroutineContext) {
}