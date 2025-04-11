package ru.sangel.zaya.ui.settings

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.stack.animation.fade
import com.arkivanov.decompose.extensions.compose.stack.animation.plus
import com.arkivanov.decompose.extensions.compose.stack.animation.slide
import com.arkivanov.decompose.extensions.compose.stack.animation.stackAnimation
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.arkivanov.decompose.router.stack.ChildStack
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.zaya.R
import ru.sangel.zaya.presentation.components.main.settings.SettingsComponent

@Composable
fun SettingsContainer(component: SettingsComponent) {
    val stack by component.stack.subscribeAsState()
    Scaffold(
        topBar = {
            SettingsTopAppBar(stack, component)
        },
        containerColor = SangelTheme.colors.majorWhite,
    ) { paddingValues ->
        Children(
            stack = stack,
            animation = stackAnimation(slide() + fade()),
            modifier = Modifier.padding(top = paddingValues.calculateTopPadding()),
        ) {
            when (val config = it.instance) {
                is SettingsComponent.Child.Root -> SettingsRootScreen(config.component)
                is SettingsComponent.Child.Account -> AccountScreen(config.component)
                is SettingsComponent.Child.Contacts -> ContactsScreen(config.component)
                is SettingsComponent.Child.Privacy -> PrivacyScreen(config.component)
                is SettingsComponent.Child.Debug -> DebugScreen(config.component)
                is SettingsComponent.Child.About -> AboutAppScreen(config.component)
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
                    style = SangelTheme.textStyles.header,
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
                        contentDescription = stringResource(R.string.back),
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
        is SettingsComponent.Child.Root -> stringResource(R.string.settings)
        is SettingsComponent.Child.About -> stringResource(R.string.about_app)
        is SettingsComponent.Child.Account -> stringResource(R.string.account)
        is SettingsComponent.Child.Privacy -> stringResource(R.string.privacy)
        is SettingsComponent.Child.Contacts -> stringResource(R.string.contacts)
        is SettingsComponent.Child.Debug -> "Debug"
    }
