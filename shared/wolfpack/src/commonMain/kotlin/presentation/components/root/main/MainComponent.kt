package presentation.components.root.main

import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.value.Value
import presentation.components.root.main.map.MapComponent
import presentation.components.root.main.settings.SettingsComponent
import ru.sangel.zaya.presentation.components.main.MainComponent
import ru.sangel.zaya.presentation.components.main.MainComponent.Child
import ru.sangel.zaya.presentation.components.main.device.DeviceComponent

interface MainComponent {

    fun onBack()

    val stack: Value<ChildStack<*, Child>>

    sealed class Child {
        class Map(val component: MapComponent) : Child()
        class Settings(val component: SettingsComponent) : Child()
    }
}