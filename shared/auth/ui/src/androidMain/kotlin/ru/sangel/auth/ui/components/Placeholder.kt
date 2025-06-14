package ru.sangel.auth.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import ru.sangel.auth.ui.R
import ru.sangel.auth.ui.signUp.entities.PersonalInfo

@Composable
fun PersonalInfo.placeholder() = when (infoType) {
    PersonalInfo.InfoType.LAST_NAME -> stringResource(id = R.string.second_name)
    PersonalInfo.InfoType.FIRST_NAME -> stringResource(id = R.string.first_name)
    PersonalInfo.InfoType.MIDDLE_NAME -> stringResource(id = R.string.middle_name)
    PersonalInfo.InfoType.EMAIL -> stringResource(id = R.string.e_mail)
    PersonalInfo.InfoType.PHONE -> stringResource(id = R.string.phone)
}
