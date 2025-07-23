package ru.sangel.zaya.presentation.components.main.settings.account.contacts_info

import com.arkivanov.decompose.ComponentContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultContactsInfoComponent(
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : ContactsInfoComponent, BaseComponent(componentContext, coroutineContext) {

}