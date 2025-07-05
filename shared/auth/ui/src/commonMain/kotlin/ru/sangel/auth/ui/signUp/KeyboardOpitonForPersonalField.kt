package ru.sangel.auth.ui.signUp

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import ru.sangel.auth.ui.signUp.component.entities.PersonalInfo

@Composable
fun PersonalInfo.keyboardOptionForPersonalField(
    canRegister: Boolean = true,
): KeyboardOptions = KeyboardOptions(
    keyboardType = when (this.infoType) {
        PersonalInfo.InfoType.EMAIL -> KeyboardType.Email
        PersonalInfo.InfoType.PHONE -> KeyboardType.Phone
        else -> KeyboardType.Unspecified
    },
    imeAction = when (this.infoType) {
        PersonalInfo.InfoType.LAST_NAME, PersonalInfo.InfoType.FIRST_NAME, PersonalInfo.InfoType.PHONE -> when (this.validity) {
            PersonalInfo.Validity.EMPTY -> ImeAction.Default
            PersonalInfo.Validity.VALID -> ImeAction.Next
            PersonalInfo.Validity.INVALID -> ImeAction.None
        }

        PersonalInfo.InfoType.MIDDLE_NAME -> when (this.validity) {
            PersonalInfo.Validity.EMPTY, PersonalInfo.Validity.VALID -> ImeAction.Next
            PersonalInfo.Validity.INVALID -> ImeAction.None
        }

        PersonalInfo.InfoType.EMAIL, PersonalInfo.InfoType.ORGANIZATION_CODE -> when (this.validity) {
            PersonalInfo.Validity.EMPTY -> ImeAction.None
            PersonalInfo.Validity.VALID -> if (canRegister) ImeAction.Done else ImeAction.Default
            PersonalInfo.Validity.INVALID -> ImeAction.None
        }
    }
)
