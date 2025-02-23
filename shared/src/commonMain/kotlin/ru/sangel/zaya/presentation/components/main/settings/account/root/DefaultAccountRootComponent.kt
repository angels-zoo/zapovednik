package ru.sangel.zaya.presentation.components.main.settings.account.root

import com.arkivanov.decompose.ComponentContext
import kotlinx.coroutines.Dispatchers
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultAccountRootComponent(
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : AccountRootComponent, BaseComponent(componentContext, coroutineContext) {

}