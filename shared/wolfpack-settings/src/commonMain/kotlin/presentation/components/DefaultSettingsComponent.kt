package presentation.components

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.value.Value
import kotlinx.serialization.Serializable
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import presentation.components.SettingsComponent.Child
import presentation.components.root.DefaultSettingsRootComponent
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultSettingsComponent(
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : SettingsComponent, BaseComponent(componentContext, coroutineContext) {

    private val navigation = StackNavigation<Config>()
    override val stack: Value<ChildStack<*, Child>> = childStack(
        source = navigation,
        serializer = Config.serializer(),
        initialConfiguration = Config.Root,
        handleBackButton = true,
        childFactory = ::child,
    )

    override fun onBack() = navigation.pop()

    private fun child(
        config: Config,
        componentContext: ComponentContext,
    ): Child = when (config) {
        Config.Root -> Child.Root(rootComponent(componentContext))
        Config.About -> Child.Root(aboutComponent(componentContext))
        Config.Account -> Child.Root(accountComponent(componentContext))
    }

    private fun rootComponent(componentContext: ComponentContext) = DefaultSettingsRootComponent(
        componentContext = componentContext,
        toAbout = { navigation.push(Config.About) },
        toAccount = { navigation.push(Config.Account) },
    )

    private fun aboutComponent(componentContext: ComponentContext) = DefaultSettingsRootComponent(
        componentContext = componentContext,
        toAbout = { navigation.push(Config.About) },
        toAccount = { navigation.push(Config.Account) },
    )

    private fun accountComponent(componentContext: ComponentContext) = DefaultSettingsRootComponent(
        componentContext = componentContext,
        toAbout = { navigation.push(Config.About) },
        toAccount = { navigation.push(Config.Account) },
    )

    @Serializable
    private sealed interface Config {
        @Serializable
        data object Root : Config
        @Serializable
        data object About : Config
        @Serializable
        data object Account : Config
    }
}