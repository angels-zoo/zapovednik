package presentation.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.stack.animation.fade
import com.arkivanov.decompose.extensions.compose.stack.animation.plus
import com.arkivanov.decompose.extensions.compose.stack.animation.slide
import com.arkivanov.decompose.extensions.compose.stack.animation.stackAnimation
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.arkivanov.decompose.router.stack.ChildStack
import org.jetbrains.compose.resources.stringResource
import presentation.components.SettingsComponent
import ru.sangel.common.ui.theme.SangelTheme
import sangel.shared.wolfpack_settings.generated.resources.Res
import sangel.shared.wolfpack_settings.generated.resources.about_app
import sangel.shared.wolfpack_settings.generated.resources.account
import sangel.shared.wolfpack_settings.generated.resources.back
import sangel.shared.wolfpack_settings.generated.resources.settings

@Composable
fun SettingsContainer(component: SettingsComponent) {
    val stack by component.stack.subscribeAsState()
    Scaffold(
        topBar = {
            SettingsTopAppBar(stack, component)
        }
    ) { paddingValues ->
        Children(
            stack = stack,
            animation = stackAnimation(slide() + fade()),
            modifier = Modifier.padding(top = paddingValues.calculateTopPadding()),
        ) {
            when (val config = it.instance) {
                is SettingsComponent.Child.About -> SettingsAboutScreen(
                    component = config.component
                )
                is SettingsComponent.Child.Account -> SettingsAccountScreen(
                    component = config.component
                )
                is SettingsComponent.Child.Root -> SettingsRootScreen(
                    component = config.component
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SettingsTopAppBar(
    stack: ChildStack<*, SettingsComponent.Child>,
    component: SettingsComponent
) {
    TopAppBar(
        title = {
            AnimatedContent(targetState = stack) {
                Text(
                    text = it.getTopBarTitle(),
                    modifier = Modifier.padding(start = 28.dp)
                )
            }
        },
        navigationIcon = {
            AnimatedVisibility(
                visible = stack.active.instance !is SettingsComponent.Child.Root,
                enter = fadeIn(),
                exit = fadeOut(),
            ) {
                IconButton(
                    onClick = component::onBack,
                    modifier = Modifier.padding(start = 16.dp),
                ) {
                    Image(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(Res.string.back),
                    )
                }
            }
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = SangelTheme.colors.majorWhite,
        )
    )
}

@Composable
private fun ChildStack<*, SettingsComponent.Child>.getTopBarTitle() =
    when (active.instance) {
        is SettingsComponent.Child.Root -> stringResource(Res.string.settings)
        is SettingsComponent.Child.About -> stringResource(Res.string.about_app)
        is SettingsComponent.Child.Account -> stringResource(Res.string.account)
    }