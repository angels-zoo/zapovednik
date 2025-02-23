package ru.sangel.zaya.presentation.components.main.settings.account.passport_data

import com.arkivanov.decompose.ComponentContext
import kotlinx.coroutines.Dispatchers
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultPassportDataComponent(
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : PassportDataComponent, BaseComponent(componentContext, coroutineContext) {

}