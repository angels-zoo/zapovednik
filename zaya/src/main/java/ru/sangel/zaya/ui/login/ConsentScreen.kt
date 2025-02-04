package ru.sangel.zaya.ui.login

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.zaya.R
import ru.sangel.zaya.presentation.components.login.signUp.consents.ConsentTextComponent
import ru.sangel.zaya.presentation.components.login.signUp.entities.Consent

@Composable
fun ConsentScreen(component: ConsentTextComponent) {
    Column(
        verticalArrangement = Arrangement.spacedBy(
            space = 16.dp,
            alignment = Alignment.Top
        ),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .safeDrawingPadding()
            .padding(horizontal = 32.dp)
    ) {
        val (title, text) = when (component.consentType) {
            Consent.ConsentType.USER_AGREEMENT -> {
                stringResource(R.string.user_agreement_title) to stringResource(R.string.user_agreement)
            }
            Consent.ConsentType.PERSONAL_DATA -> {
                error("Нет экрана для этого соглашения")
            }
            Consent.ConsentType.RULES_OF_DEVICE_USE -> {
                stringResource(R.string.rules_of_device_title) to stringResource(R.string.rules_of_device)
            }
        }
        // Title
        Text(
            text = title,
            style = MaterialTheme.typography.headlineLarge,
            textAlign = TextAlign.Center
        )
        Text(
            text = text
        )
    }
}

@Preview
@Composable
private fun ConsentScreenPreview() {
    SangelTheme {
        ConsentScreen(
            component = object : ConsentTextComponent {
                override val consentType: Consent.ConsentType = Consent.ConsentType.USER_AGREEMENT
            }
        )
    }
}