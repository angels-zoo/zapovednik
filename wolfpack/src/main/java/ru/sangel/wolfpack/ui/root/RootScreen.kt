package ru.sangel.wolfpack.ui.root

import androidx.compose.runtime.Composable
import com.arkivanov.decompose.extensions.compose.stack.Children
import presentation.components.root.RootComponent
import presentation.screens.main.MainContainer
import ru.sangel.auth.ui.LoginContainer

@Composable
fun RootScreen(component: RootComponent) {
    Children(stack = component.stack) {
        when (val config = it.instance) {
            is RootComponent.Child.LoginChild -> LoginContainer(config.component)
            is RootComponent.Child.MainChild -> MainContainer(config.component)
        }
    }
}