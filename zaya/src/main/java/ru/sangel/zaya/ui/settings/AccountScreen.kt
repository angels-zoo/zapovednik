package ru.sangel.zaya.ui.settings

import androidx.compose.runtime.Composable
import com.arkivanov.decompose.extensions.compose.stack.Children
import ru.sangel.zaya.presentation.components.main.settings.account.AccountComponent
import ru.sangel.zaya.ui.settings.account.AccountContactsInfoScreen
import ru.sangel.zaya.ui.settings.account.AccountPassportDataScreen
import ru.sangel.zaya.ui.settings.account.AccountPaymentDataScreen
import ru.sangel.zaya.ui.settings.account.AccountRootScreen

@Composable
fun AccountScreen(
    component: AccountComponent
) {
    Children(
        stack = component.stack
    ) {
        when (val config = it.instance) {
            is AccountComponent.Child.Root -> AccountRootScreen(config.component)
            is AccountComponent.Child.ContactsInfo -> AccountContactsInfoScreen(config.component)
            is AccountComponent.Child.PassportData -> AccountPassportDataScreen(config.component)
            is AccountComponent.Child.PaymentData -> AccountPaymentDataScreen(config.component)
        }
    }
}