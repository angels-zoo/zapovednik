package ru.sangel.auth.ui.signUp

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.stringResource
import ru.sangel.auth.ui.signUp.component.entities.PersonalInfo
import ru.sangel.auth.ui.signUp.component.entities.PersonalInfo.InfoType.*
import sangel.shared.auth.ui.generated.resources.Res
import sangel.shared.auth.ui.generated.resources.email_error_text
import sangel.shared.auth.ui.generated.resources.name_error_text

@Composable
fun PersonalInfo.errorText(): String? = if (validity == PersonalInfo.Validity.INVALID) {
    when (this.infoType) {
        FIRST_NAME, LAST_NAME, MIDDLE_NAME -> stringResource(Res.string.name_error_text)
        EMAIL -> stringResource(Res.string.email_error_text)
        PHONE, ORGANIZATION_CODE -> null
    }
} else null
