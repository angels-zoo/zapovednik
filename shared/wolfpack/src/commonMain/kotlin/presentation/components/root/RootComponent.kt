package presentation.components.root

import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.value.Value
import presentation.components.root.main.MainComponent
import ru.sangel.auth.ui.LoginComponent

interface RootComponent {

    fun onBack()

    val stack: Value<ChildStack<*, Child>>

    sealed class Child {
        class LoginChild(val component: LoginComponent) : Child()
        class MainChild(val component: MainComponent) : Child()
    }
}