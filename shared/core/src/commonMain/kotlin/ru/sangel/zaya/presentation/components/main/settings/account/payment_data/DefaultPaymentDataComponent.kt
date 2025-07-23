package ru.sangel.zaya.presentation.components.main.settings.account.payment_data

import com.arkivanov.decompose.ComponentContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultPaymentDataComponent(
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : PaymentDataComponent, BaseComponent(componentContext, coroutineContext) {

}