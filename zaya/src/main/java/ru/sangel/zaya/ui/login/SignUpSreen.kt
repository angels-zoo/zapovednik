package ru.sangel.zaya.ui.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsBottomHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.zaya.R
import ru.sangel.zaya.presentation.components.login.signUp.SignUpComponent
import ru.sangel.zaya.presentation.components.login.signUp.entities.Consent
import ru.sangel.zaya.presentation.components.login.signUp.entities.ModelSignUp
import ru.sangel.zaya.presentation.components.login.signUp.entities.PersonalInfo
import ru.sangel.zaya.ui.components.ConsentCheckBox
import ru.sangel.zaya.ui.components.PhotoPlaceholder
import ru.sangel.zaya.ui.components.SangelButtonWideGreen
import ru.sangel.zaya.ui.components.SangelTextField

@Composable
fun SignUpScreen(
    component: SignUpComponent,
    paddingValues: PaddingValues = PaddingValues(0.dp)
) {
    val model by component.model.subscribeAsState()

    val focusManager = LocalFocusManager.current

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(26.dp),
        contentPadding = paddingValues,
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 46.dp)
            .imePadding()
    ) {
        item {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start
                ) {
                    IconButton(onClick = component::onBack) {
                        Image(
                            painter = painterResource(id = R.drawable.back_icon),
                            contentDescription = stringResource(id = R.string.back),
                        )
                    }
                }
                Text(
                    text = stringResource(R.string.sign_up),
                    style = SangelTheme.textStyles.header
                )
            }
        }
        item {
            PhotoPlaceholder(
                onSaveBitmap = { component.changePhoto(isPhotoLoaded = true) }
            )
        }
        items(
            items = listOf(
                model.lastName,
                model.firstName,
                model.middleName,
                model.phone,
                model.email
            )
        ) { field ->
            val keyboardActions = when (field.infoType) {
                PersonalInfo.InfoType.EMAIL -> KeyboardActions(onDone = { component.signUp() })
                else -> KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) })
            }
            SangelTextField(
                text = field.text,
                onTextChange = { component.changePersonalInfoText(field.copy(text = it)) },
                placeholderText = field.placeholder(),
                isError = field.isFieldError(),
                keyboardOptions = field.keyboardOptionForPersonalField(),
                keyboardActions = keyboardActions
            )
        }
        items(
            items = model.consents
        ) { consent ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(
                    space = 12.dp,
                    alignment = Alignment.Start
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ConsentCheckBox(
                    isChecked = consent.isChecked,
                    onClick = {
                        component.onConsentBoxClick(consent)
                    }
                )
                Text(
                    text = consent.consentText(),
                    style = SangelTheme.textStyles.forComments,
                    color = SangelTheme.colors.majorBlack
                )
            }
        }
        item {
            SangelButtonWideGreen(
                onClick = component::signUp,
                modifier = Modifier.navigationBarsPadding(),
                enabled = model.canRegister
            ) {
                Text(stringResource(R.string.register))
            }
        }
        item {
            Spacer(
                Modifier.windowInsetsBottomHeight(
                    WindowInsets.systemBars
                )
            )
        }
    }
}

@Composable
private fun PersonalInfo.isFieldError(): Boolean = when (this.infoType) {
    PersonalInfo.InfoType.MIDDLE_NAME -> false
    else -> this.validity == PersonalInfo.Validity.INVALID
}

@Composable
private fun PersonalInfo.keyboardOptionForPersonalField(
    canRegister: Boolean = true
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

        PersonalInfo.InfoType.EMAIL -> when (this.validity) {
            PersonalInfo.Validity.EMPTY -> ImeAction.None
            PersonalInfo.Validity.VALID -> if (canRegister) ImeAction.Done else ImeAction.Default
            PersonalInfo.Validity.INVALID -> ImeAction.None
        }
    }
)

@Composable
private fun Consent.consentText() : String = when (this.consentType) {
    Consent.ConsentType.USER_AGREEMENT -> stringResource(id = R.string.user_agreement)
    Consent.ConsentType.PERSONAL_DATA -> stringResource(id = R.string.personal_data)
    Consent.ConsentType.RULES_OF_DEVICE_USE -> stringResource(id = R.string.rules_of_device)
}

@Composable
private fun PersonalInfo.placeholder() = when (infoType) {
    PersonalInfo.InfoType.LAST_NAME -> stringResource(id = R.string.second_name)
    PersonalInfo.InfoType.FIRST_NAME -> stringResource(id = R.string.first_name)
    PersonalInfo.InfoType.MIDDLE_NAME -> stringResource(id = R.string.middle_name)
    PersonalInfo.InfoType.EMAIL -> stringResource(id = R.string.e_mail)
    PersonalInfo.InfoType.PHONE -> stringResource(id = R.string.phone)
}

@Preview(device = "id:pixel_8")
@Preview(device = "id:Nexus One", showSystemUi = true)
@Preview(device = "id:Galaxy Nexus")
@Preview(device = "id:Nexus 4")
@Preview(device = "id:pixel_3a")
@Preview(device = "id:pixel_fold")
@Composable
private fun PreviewSignUpScreen() {
    SangelTheme {
        SignUpScreen(
            object : SignUpComponent {
                override val model: Value<ModelSignUp>
                    get() = MutableValue(ModelSignUp.init())

                override fun changePersonalInfoText(personalInfo: PersonalInfo) {
                    TODO("Not yet implemented")
                }

                override fun changePhoto(isPhotoLoaded: Boolean) {
                    TODO("Not yet implemented")
                }

                override fun signUp() {
                    TODO("Not yet implemented")
                }

                override fun onBack() {
                    TODO("Not yet implemented")
                }

                override fun onConsentBoxClick(consent: Consent) {}
            },
        )
    }
}
