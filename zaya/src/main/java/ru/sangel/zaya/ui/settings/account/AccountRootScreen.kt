package ru.sangel.zaya.ui.settings.account

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import ru.sangel.zaya.presentation.components.main.settings.account.root.AccountRootComponent
import ru.sangel.zaya.R
import ru.sangel.zaya.ui.components.settings.ProfileImage
import ru.sangel.zaya.ui.components.settings.SettingsButton

@Composable
fun AccountRootScreen(component: AccountRootComponent) {

    val model by component.model.subscribeAsState()

    Column(
        verticalArrangement = Arrangement.spacedBy(
            space = 16.dp,
            alignment = Alignment.CenterVertically
        ),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize().padding(horizontal = 22.dp)
    ) {
        ProfileImage(
            setUserImage = component::setUserImageUri,
            userImageFilePath = model.imageFilePath
        )
        Text(text = stringResource(R.string.change_photo))
        SettingsButton(
            text = stringResource(id = R.string.passport_data),
            iconPainter = painterResource(id = R.drawable.ic_passport_data),
            onClick = component::navigateToPassportData
        )
        SettingsButton(
            text = stringResource(id = R.string.payment_data),
            iconPainter = painterResource(id = R.drawable.ic_payment_data),
            onClick = component::navigateToPassportData
        )
        SettingsButton(
            text = stringResource(id = R.string.contact_data),
            iconPainter = painterResource(id = R.drawable.ic_contact_data),
            onClick = component::navigateToPassportData
        )
    }
}