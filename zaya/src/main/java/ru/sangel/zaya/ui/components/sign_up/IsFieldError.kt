package ru.sangel.zaya.ui.components.sign_up

import androidx.compose.runtime.Composable
import ru.sangel.zaya.presentation.components.login.signUp.entities.PersonalInfo

@Composable
fun PersonalInfo.isFieldError(): Boolean = when (this.infoType) {
    PersonalInfo.InfoType.MIDDLE_NAME -> false
    else -> this.validity == PersonalInfo.Validity.INVALID
}