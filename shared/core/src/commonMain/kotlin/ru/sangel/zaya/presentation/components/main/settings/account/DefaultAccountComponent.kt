package ru.sangel.zaya.presentation.components.main.settings.account

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.value.Value
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.serialization.Serializable
import ru.sangel.zaya.ACCOUNT_STACK
import ru.sangel.zaya.data.users.UsersRemoteRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import ru.sangel.zaya.presentation.components.main.settings.account.AccountComponent.Child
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
    override val stack: Value<ChildStack<*, Child>> = childStack(
        source = navigation,
        serializer = Config.serializer(),
        key = ACCOUNT_STACK,
        initialConfiguration = Config.Root,
        childFactory = ::child
    )

    private fun child(
        config: Config,
        context: ComponentContext
    ): Child = when (config) {
        Config.Contacts -> Child.ContactsInfo(DefaultContactsInfoComponent(componentContext = context))
        Config.PaymentData -> Child.PaymentData(DefaultPaymentDataComponent(componentContext = context))
        Config.PassportData -> Child.PassportData(
            DefaultPassportDataComponent(
                componentContext = context,
                onExit = { navigation.pop() },
                usersRepository = usersRepository
            ),
        )

        Config.Root -> Child.Root(
            DefaultAccountRootComponent(
                componentContext = context,
                navigateToPaymentData = { navigation.push(Config.PaymentData) },
                navigateToContacts = { navigation.push(Config.Contacts) },
                navigateToPassportData = { navigation.push(Config.PassportData) },
            )
        )
    }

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
