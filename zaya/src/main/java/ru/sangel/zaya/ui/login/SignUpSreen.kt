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
        item {
            val field = model.lastName
            SangelTextField(
                text = field.text,
                onTextChange = { component.changePersonalInfoText(field.copy(text = it)) },
                placeholderText = field.placeholder(),
                isError = field.validity == PersonalInfo.Validity.INVALID,
                keyboardOptions = KeyboardOptions(
                    imeAction = when (field.validity) {
                        PersonalInfo.Validity.EMPTY -> ImeAction.Default
                        PersonalInfo.Validity.VALID -> ImeAction.Next
                        PersonalInfo.Validity.INVALID -> ImeAction.None
                    }
                ),
                keyboardActions = KeyboardActions(
                    onNext = {
                        focusManager.moveFocus(FocusDirection.Down)
                    }
                )
            )
        }
        item {
            val field = model.firstName
            SangelTextField(
                text = field.text,
                onTextChange = { component.changePersonalInfoText(field.copy(text = it)) },
                placeholderText = field.placeholder(),
                isError = field.validity == PersonalInfo.Validity.INVALID,
                keyboardOptions = KeyboardOptions(
                    imeAction = when (field.validity) {
                        PersonalInfo.Validity.EMPTY -> ImeAction.Default
                        PersonalInfo.Validity.VALID -> ImeAction.Next
                        PersonalInfo.Validity.INVALID -> ImeAction.None
                    }
                ),
                keyboardActions = KeyboardActions(
                    onNext = {
                        focusManager.moveFocus(FocusDirection.Down)
                    }
                )
            )
        }
        item {
            val field = model.middleName
            SangelTextField(
                text = field.text,
                onTextChange = { component.changePersonalInfoText(field.copy(text = it)) },
                placeholderText = field.placeholder(),
                keyboardOptions = KeyboardOptions(
                    imeAction = when (field.validity) {
                        PersonalInfo.Validity.EMPTY -> ImeAction.Next
                        PersonalInfo.Validity.VALID -> ImeAction.Next
                        PersonalInfo.Validity.INVALID -> ImeAction.None
                    }
                ),
                keyboardActions = KeyboardActions(
                    onNext = {
                        focusManager.moveFocus(FocusDirection.Down)
                    }
                )
            )
        }
        item {
            val field = model.phone
            SangelTextField(
                text = field.text,
                onTextChange = { component.changePersonalInfoText(field.copy(text = it)) },
                placeholderText = field.placeholder(),
                isError = field.validity == PersonalInfo.Validity.INVALID,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Phone,
                    imeAction = when (field.validity) {
                        PersonalInfo.Validity.EMPTY -> ImeAction.Default
                        PersonalInfo.Validity.VALID -> ImeAction.Next
                        PersonalInfo.Validity.INVALID -> ImeAction.None
                    }
                ),
                keyboardActions = KeyboardActions(
                    onNext = {
                        focusManager.moveFocus(FocusDirection.Down)
                    }
                )
            )
        }
        item {
            val field = model.email
            SangelTextField(
                text = field.text,
                onTextChange = { component.changePersonalInfoText(field.copy(text = it)) },
                placeholderText = field.placeholder(),
                isError = field.validity == PersonalInfo.Validity.INVALID,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = when (field.validity) {
                        PersonalInfo.Validity.EMPTY -> ImeAction.None
                        PersonalInfo.Validity.VALID -> if (model.canRegister) ImeAction.Done else ImeAction.Default
                        PersonalInfo.Validity.INVALID -> ImeAction.None
                    }
                ),
                keyboardActions = KeyboardActions(
                    onDone = {
                        component.signUp()
                    }
                )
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
                val text = when (consent.consentType) {
                    Consent.ConsentType.USER_AGREEMENT -> stringResource(id = R.string.user_agreement)
                    Consent.ConsentType.PERSONAL_DATA -> stringResource(id = R.string.personal_data)
                    Consent.ConsentType.RULES_OF_DEVICE_USE -> stringResource(id = R.string.rules_of_device)
                }
                ConsentCheckBox(
                    isChecked = consent.isChecked,
                    onClick = {
                        component.onConsentBoxClick(consent)
                    }
                )
                Text(
                    text = text,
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
private fun PersonalInfo.placeholder() = when (infoType) {
    PersonalInfo.InfoType.LAST_NAME -> stringResource(id = R.string.second_name)
    PersonalInfo.InfoType.FIRST_NAME -> stringResource(id = R.string.first_name)
    PersonalInfo.InfoType.MIDDLE_NAME -> stringResource(id = R.string.middle_name)
    PersonalInfo.InfoType.EMAIL -> stringResource(id = R.string.e_mail)
    PersonalInfo.InfoType.PHONE -> stringResource(id = R.string.phone)
}

@Composable
fun ConsentCheckBox(
    isChecked: Boolean,
    onClick: () -> Unit
) {
    val shape = MaterialTheme.shapes.medium
    Box(
        modifier = Modifier
            .size(42.dp)
            .clip(shape)
            .border(2.dp, SangelTheme.colors.minorGrey, shape)
            .clickable(onClick = onClick)
    ) {
        if (isChecked) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .background(SangelTheme.colors.majorGreen)
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Consent"
                )
            }
        }
    }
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

@Preview
@Composable
private fun CheckBoxPreview() {
    SangelTheme {
        Surface {
            ConsentCheckBox(isChecked = false, onClick = {})
            ConsentCheckBox(isChecked = true, onClick = {})
        }
    }
}
