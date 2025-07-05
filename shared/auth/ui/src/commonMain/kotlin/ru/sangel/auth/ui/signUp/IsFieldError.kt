package ru.sangel.auth.ui.signUp

import androidx.compose.runtime.Composable
import ru.sangel.auth.ui.signUp.component.entities.PersonalInfo

@Composable
fun PersonalInfo.isFieldError(): Boolean = when (this.infoType) {
    PersonalInfo.InfoType.MIDDLE_NAME -> false
    else -> this.validity == PersonalInfo.Validity.INVALID
}
