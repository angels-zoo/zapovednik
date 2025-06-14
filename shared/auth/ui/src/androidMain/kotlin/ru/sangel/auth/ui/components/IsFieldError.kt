package ru.sangel.auth.ui.components

import androidx.compose.runtime.Composable
import ru.sangel.auth.ui.signUp.entities.PersonalInfo

@Composable
fun PersonalInfo.isFieldError(): Boolean = when (this.infoType) {
    PersonalInfo.InfoType.MIDDLE_NAME -> false
    else -> this.validity == PersonalInfo.Validity.INVALID
}
