package ru.sangel.zaya.ui.components.sign_up

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import ru.sangel.zaya.R
import ru.sangel.zaya.presentation.components.login.signUp.entities.Consent

@Composable
fun Consent.consentText() : String = when (this.consentType) {
    Consent.ConsentType.USER_AGREEMENT -> stringResource(id = R.string.user_agreement)
    Consent.ConsentType.PERSONAL_DATA -> stringResource(id = R.string.personal_data)
    Consent.ConsentType.RULES_OF_DEVICE_USE -> stringResource(id = R.string.rules_of_device)
}