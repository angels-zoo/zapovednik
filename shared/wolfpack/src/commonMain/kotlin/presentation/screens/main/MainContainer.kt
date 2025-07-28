package presentation.screens.main

import androidx.compose.runtime.Composable
import com.arkivanov.decompose.extensions.compose.stack.Children
import presentation.components.root.main.MainComponent
import presentation.screens.map.MapContainer
import presentation.screens.settings.SettingsContainer

@Composable
fun MainContainer(
    component: MainComponent
) {
    Children(stack = component.stack) {
        when (val config = it.instance) {
            is MainComponent.Child.Map -> MapContainer()
            is MainComponent.Child.Settings -> SettingsContainer(config.component)
        }
    }
}