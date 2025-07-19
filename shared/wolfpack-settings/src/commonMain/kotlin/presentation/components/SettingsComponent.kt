package presentation.components

import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.value.Value
import presentation.components.about.SettingsAboutComponent
import presentation.components.account.SettingsAccountComponent
import presentation.components.root.SettingsRootComponent

interface SettingsComponent {

    fun onBack()

    val stack: Value<ChildStack<*, Child>>

    sealed class Child {
        class Root(val component: SettingsRootComponent) : Child()
        class About(val component: SettingsAboutComponent) : Child()
        class Account(val component: SettingsAccountComponent) : Child()
    }
}