package presentation.components.root.main.settings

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
import presentation.components.root.main.settings.about.DefaultSettingsAboutComponent
import presentation.components.root.main.settings.account.DefaultSettingsAccountComponent
import presentation.components.root.main.settings.root.DefaultSettingsRootComponent
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultSettingsComponent(
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : SettingsComponent, BaseComponent(componentContext, coroutineContext) {

    private val navigation = StackNavigation<Config>()
    override val stack: Value<ChildStack<*, SettingsComponent.Child>> = childStack(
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
    ): SettingsComponent.Child = when (config) {
        Config.Root -> SettingsComponent.Child.Root(rootComponent(componentContext))
        Config.About -> SettingsComponent.Child.About(aboutComponent(componentContext))
        Config.Account -> SettingsComponent.Child.Account(accountComponent(componentContext))
    }

    private fun rootComponent(componentContext: ComponentContext) = DefaultSettingsRootComponent(
        componentContext = componentContext,
        toAbout = { navigation.push(Config.About) },
        toAccount = { navigation.push(Config.Account) },
    )

    private fun aboutComponent(componentContext: ComponentContext) = DefaultSettingsAboutComponent(
        componentContext = componentContext,
    )

    private fun accountComponent(componentContext: ComponentContext) = DefaultSettingsAccountComponent(
        componentContext = componentContext,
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