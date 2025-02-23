package ru.sangel.zaya.presentation.components.main.settings.account

import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.value.Value
import ru.sangel.zaya.presentation.components.main.settings.account.contacts_info.ContactsInfoComponent
import ru.sangel.zaya.presentation.components.main.settings.account.passport_data.PassportDataComponent
import ru.sangel.zaya.presentation.components.main.settings.account.payment_data.PaymentDataComponent
import ru.sangel.zaya.presentation.components.main.settings.account.root.AccountRootComponent

interface AccountComponent {

    val stack: Value<ChildStack<*, Child>>
    val model: Value<Model>

    fun changeAvatar()
    fun navigateToPassportData()
    fun navigateToPaymentData()
    fun navigateToContacts()


    data class Model(
        val imageFilePath: String? = null
    )

    sealed interface Child {
        data class Root(val component: AccountRootComponent) : Child
        data class ContactsInfo(val component: ContactsInfoComponent) : Child
        data class PassportData(val component: PassportDataComponent) : Child
        data class PaymentData(val component: PaymentDataComponent) : Child
    }
}