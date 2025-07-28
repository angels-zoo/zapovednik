package presentation.components.root.main

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.value.Value
import kotlinx.serialization.Serializable
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import presentation.components.root.main.MainComponent.Child
import presentation.components.root.main.map.DefaultMapComponent
import presentation.components.root.main.settings.DefaultSettingsComponent
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultMainComponent(
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : MainComponent, BaseComponent(componentContext, coroutineContext) {

    private val navigation = StackNavigation<Config>()
    override val stack: Value<ChildStack<*, Child>> = childStack(
        source = navigation,
        serializer = Config.serializer(),
        initialConfiguration = Config.Settings,
        handleBackButton = true,
        childFactory = ::child,
    )

    override fun onBack() = navigation.pop()

    private fun child(
        config: Config,
        componentContext: ComponentContext,
    ): Child = when (config) {
        Config.Map -> Child.Map(mapComponent(componentContext))
        Config.Settings -> Child.Settings(settingsComponent(componentContext))
    }

    private fun settingsComponent(componentContext: ComponentContext) = DefaultSettingsComponent(
        componentContext = componentContext
    )

    private fun mapComponent(componentContext: ComponentContext) = DefaultMapComponent(
        componentContext = componentContext
    )

    @Serializable
    private sealed interface Config {
        @Serializable
        data object Settings : Config
        @Serializable
        data object Map : Config
    }
}