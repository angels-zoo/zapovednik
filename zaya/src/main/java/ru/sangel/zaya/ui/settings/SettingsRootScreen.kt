package ru.sangel.zaya.ui.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.ImageLoader
import coil3.compose.SubcomposeAsyncImage
import coil3.request.crossfade
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.zaya.R
import ru.sangel.zaya.data.users.user_local.UserLocal
import ru.sangel.zaya.presentation.components.main.settings.root.SettingsRootComponent
import ru.sangel.zaya.ui.components.settings.ProfileButton
import ru.sangel.zaya.ui.components.settings.SettingsButton

@Composable
fun SettingsRootScreen(component: SettingsRootComponent) {
    val state = component.screenState.collectAsState().value
    Column(
        verticalArrangement = Arrangement.spacedBy(
            space = 16.dp,
            alignment = Alignment.Top
        ),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        when (state) {
            SettingsRootComponent.Model.Loading -> {}
            is SettingsRootComponent.Model.Success -> {
                Column(
                    verticalArrangement = Arrangement.spacedBy(space = 16.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    ProfileButton(
                        imageFilePath = state.userLocal.imageFilePath,
                        name = state.userLocal.name ?: "Имя",
                        surname = state.userLocal.surname ?: "Фамилия",
                        onClick = component::navigateToAccount
                    )
                    SettingsButton(
                        text = stringResource(id = R.string.contacts),
                        iconPainter = painterResource(id = R.drawable.ic_contacts),
                        onClick = component::navigateToContacts
                    )
                    SettingsButton(
                        text = stringResource(id = R.string.privacy),
                        iconPainter = painterResource(id = R.drawable.ic_privacy),
                        onClick = component::navigateToPrivacy
                    )
                    SettingsButton(
                        text = stringResource(id = R.string.about_app),
                        iconPainter = painterResource(id = R.drawable.ic_about_app),
                        onClick = component::navigateToAbout
                    )
                }
            }
        }
    }
}

@Preview(device = "id:Nexus One")
@Preview(device = "id:Galaxy Nexus")
@Preview(device = "id:Nexus 4")
@Preview(device = "id:pixel_3a")
@Preview(device = "id:pixel_fold")
@Composable
private fun PrevSettingsScreen() {
    SangelTheme {
        Surface {
            SettingsRootScreen(
                object : SettingsRootComponent {
                    override val screenState = MutableStateFlow(
                        SettingsRootComponent.Model.Success(
                            UserLocal(name = "Имя", surname = "Фамилия")
                        )
                    )

                    override fun navigateToAccount() {
                        TODO("Not yet implemented")
                    }

                    override fun navigateToContacts() {
                        TODO("Not yet implemented")
                    }

                    override fun navigateToPrivacy() {
                        TODO("Not yet implemented")
                    }

                    override fun navigateToAbout() {
                        TODO("Not yet implemented")
                    }

                    override fun navigateToDebug() {
                        TODO("Not yet implemented")
                    }
                }
            )
        }
    }
}
