package ru.sangel.auth.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import ru.sangel.auth.ui.R
import ru.sangel.auth.ui.signUp.entities.PersonalInfo
import ru.sangel.auth.ui.signUp.entities.PersonalInfo.InfoType.*

@Composable
fun PersonalInfo.errorText() : String? = if (validity == PersonalInfo.Validity.INVALID) {
    when (this.infoType) {
        FIRST_NAME, LAST_NAME, MIDDLE_NAME -> stringResource(id = R.string.name_error_text)
        EMAIL -> stringResource(id = R.string.email_error_text)
        PHONE -> null
    }
} else null
