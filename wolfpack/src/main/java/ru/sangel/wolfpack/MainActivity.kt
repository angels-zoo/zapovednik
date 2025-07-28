package ru.sangel.wolfpack

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.fragment.app.FragmentActivity
import com.arkivanov.decompose.defaultComponentContext
import io.github.vinceglb.filekit.FileKit
import io.github.vinceglb.filekit.dialogs.init
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.koin.android.ext.android.get
import org.koin.android.ext.android.getKoin
import org.koin.core.parameter.parametersOf
import presentation.components.root.DefaultRootComponent
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.wolfpack.ui.root.RootScreen

class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        CoroutineScope(Dispatchers.Main).launch {
            val startScreen = (get() as Deferred<DefaultRootComponent.Config>).await()

            val rootComponent = getKoin().inject<DefaultRootComponent> {
                parametersOf(
                    defaultComponentContext(),
                    startScreen,
                )
            }

            enableEdgeToEdge()
            setContent {
                FileKit.init(this@MainActivity)
                SangelTheme {
                    RootScreen(component = rootComponent.value)
                }
            }
        }
    }
}