package ru.sangel.auth.ui.signUp

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.stringResource
import ru.sangel.auth.ui.signUp.component.entities.PersonalInfo
import sangel.shared.auth.ui.generated.resources.Res
import sangel.shared.auth.ui.generated.resources.e_mail
import sangel.shared.auth.ui.generated.resources.first_name
import sangel.shared.auth.ui.generated.resources.middle_name
import sangel.shared.auth.ui.generated.resources.organization_code
import sangel.shared.auth.ui.generated.resources.phone
import sangel.shared.auth.ui.generated.resources.second_name
import sangel.shared.auth.ui.generated.resources.type_code
import sangel.shared.auth.ui.generated.resources.your_middle_name
import sangel.shared.auth.ui.generated.resources.your_name
import sangel.shared.auth.ui.generated.resources.your_second_name

@Composable
fun PersonalInfo.placeholder() = when (infoType) {
    PersonalInfo.InfoType.LAST_NAME -> stringResource(Res.string.your_second_name)
    PersonalInfo.InfoType.FIRST_NAME -> stringResource(Res.string.your_name)
    PersonalInfo.InfoType.MIDDLE_NAME -> stringResource(Res.string.your_middle_name)
    PersonalInfo.InfoType.EMAIL -> stringResource(Res.string.e_mail)
    PersonalInfo.InfoType.PHONE -> stringResource(Res.string.phone)
    PersonalInfo.InfoType.ORGANIZATION_CODE -> stringResource(Res.string.type_code)
}

@Composable
fun PersonalInfo.hint() = when (infoType) {
    PersonalInfo.InfoType.LAST_NAME -> stringResource(Res.string.second_name)
    PersonalInfo.InfoType.FIRST_NAME -> stringResource(Res.string.first_name)
    PersonalInfo.InfoType.MIDDLE_NAME -> stringResource(Res.string.middle_name)
    PersonalInfo.InfoType.EMAIL -> stringResource(Res.string.e_mail)
    PersonalInfo.InfoType.PHONE -> stringResource(Res.string.phone)
    PersonalInfo.InfoType.ORGANIZATION_CODE -> stringResource(Res.string.organization_code)
}
