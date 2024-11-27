package ru.sangel.zaya.ui.components.sign_up

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import ru.sangel.zaya.presentation.components.login.signUp.entities.PersonalInfo
import ru.sangel.zaya.R
import ru.sangel.zaya.presentation.components.login.signUp.entities.PersonalInfo.InfoType.*

@Composable
fun PersonalInfo.errorText() : String? = if (validity == PersonalInfo.Validity.INVALID) {
    when (this.infoType) {
        FIRST_NAME, LAST_NAME, MIDDLE_NAME -> stringResource(id = R.string.name_error_text)
        EMAIL -> stringResource(id = R.string.email_error_text)
        PHONE -> null
    }
} else null