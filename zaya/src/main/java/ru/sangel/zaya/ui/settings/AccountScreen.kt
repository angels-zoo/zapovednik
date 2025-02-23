package ru.sangel.zaya.ui.settings

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import ru.sangel.zaya.presentation.components.main.settings.account.AccountComponent

@Composable
fun AccountScreen(
    component: AccountComponent
) {
    val model by component.model.subscribeAsState()

    Children(
        stack = component.stack
    ) {
        when (val config = it.instance) {
            is AccountComponent.Child.Root -> AccountRootScreen(config.component)
            is AccountComponent.Child.ContactsInfo -> TODO()
            is AccountComponent.Child.PassportData -> TODO()
            is AccountComponent.Child.PaymentData -> TODO()
        }
    }
}