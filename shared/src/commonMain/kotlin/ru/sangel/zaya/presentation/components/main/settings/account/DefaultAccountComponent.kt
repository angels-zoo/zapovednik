package ru.sangel.zaya.presentation.components.main.settings.account

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import kotlinx.coroutines.Dispatchers
import kotlinx.serialization.Serializable
import ru.sangel.zaya.ACCOUNT_STACK
import ru.sangel.zaya.data.users.UsersRemoteRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import ru.sangel.zaya.presentation.components.main.settings.account.contacts_info.DefaultContactsInfoComponent
import ru.sangel.zaya.presentation.components.main.settings.account.passport_data.DefaultPassportDataComponent
import ru.sangel.zaya.presentation.components.main.settings.account.payment_data.DefaultPaymentDataComponent
import ru.sangel.zaya.presentation.components.main.settings.account.root.DefaultAccountRootComponent
import kotlin.coroutines.CoroutineContext

class DefaultAccountComponent(
    private val usersRepository: UsersRemoteRepository,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : AccountComponent, BaseComponent(componentContext, coroutineContext) {

    private val navigation = StackNavigation<Config>()
    override val stack: Value<ChildStack<*, AccountComponent.Child>> = childStack(
        source = navigation,
        serializer = Config.serializer(),
        key = ACCOUNT_STACK,
        initialConfiguration = Config.Root,
        handleBackButton = true,
        childFactory = ::child,
    )

    private val _model = MutableValue(AccountComponent.Model())
    override val model: Value<AccountComponent.Model> = _model

    override fun changeAvatar() {}
    override fun navigateToPassportData() = navigation.push(Config.PassportData)
    override fun navigateToPaymentData() = navigation.push(Config.PaymentData)
    override fun navigateToContacts() = navigation.push(Config.Contacts)

    private fun child(
        config: Config,
        context: ComponentContext
    ): AccountComponent.Child = when (config) {
        Config.Contacts -> AccountComponent.Child.ContactsInfo(contactsComponent(context))
        Config.PassportData -> AccountComponent.Child.PassportData(passportDataComponent(context))
        Config.PaymentData -> AccountComponent.Child.PaymentData(paymentDataComponent(context))
        Config.Root -> AccountComponent.Child.Root(rootComponent(context))
    }

    private fun contactsComponent(context: ComponentContext) = DefaultContactsInfoComponent(
        componentContext = context
    )

    private fun passportDataComponent(context: ComponentContext) = DefaultPassportDataComponent(
        componentContext = context
    )

    private fun paymentDataComponent(context: ComponentContext) = DefaultPaymentDataComponent(
        componentContext = context
    )

    private fun rootComponent(context: ComponentContext) = DefaultAccountRootComponent(
        componentContext = context
    )

    @Serializable
    private sealed interface Config {
        @Serializable
        data object Root : Config
        @Serializable
        data object PassportData : Config
        @Serializable
        data object PaymentData : Config
        @Serializable
        data object Contacts : Config
    }
}
