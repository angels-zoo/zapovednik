package ru.sangel.zaya.ui.login

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsBottomHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.arkivanov.decompose.router.slot.ChildSlot
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.zaya.R
import ru.sangel.zaya.presentation.components.login.signUp.SignUpComponent
import ru.sangel.zaya.presentation.components.login.signUp.consents.ConsentTextComponent
import ru.sangel.zaya.presentation.components.login.signUp.entities.Consent
import ru.sangel.zaya.presentation.components.login.signUp.entities.ModelSignUp
import ru.sangel.zaya.presentation.components.login.signUp.entities.PersonalInfo
import ru.sangel.zaya.ui.components.ConsentCheckBox
import ru.sangel.zaya.ui.components.PhotoPlaceholder
import ru.sangel.zaya.ui.components.SangelButtonWideGreen
import ru.sangel.zaya.ui.components.SangelTextField
import ru.sangel.zaya.ui.components.sign_up.consentAnnotatedText
import ru.sangel.zaya.ui.components.sign_up.errorText
import ru.sangel.zaya.ui.components.sign_up.isFieldError
import ru.sangel.zaya.ui.components.sign_up.keyboardOptionForPersonalField
import ru.sangel.zaya.ui.components.sign_up.placeholder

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
                onPhotoSaved = component::onPhotoLoaded,
                setUserImage = component::setUserImage,
                getUserImageFilePath = component::getUserImageFilePath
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
                PersonalInfo.InfoType.EMAIL -> KeyboardActions(
                    onDone = {
                        if (model.canRegister) component.signUp()
                        else focusManager.clearFocus()
                    }
                )

                else -> KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) })
            }
            SangelTextField(
                text = field.text,
                onTextChange = { component.changePersonalInfoText(field.copy(text = it)) },
                placeholderText = field.placeholder(),
                isError = field.isFieldError(),
                keyboardOptions = field.keyboardOptionForPersonalField(),
                keyboardActions = keyboardActions,
                errorText = field.errorText(),
                enabled = field.infoType != PersonalInfo.InfoType.PHONE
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
                    text = consent.consentAnnotatedText(
                        onClick = {
                            component.onConsentLinkClick(consent)
                        }
                    ),
                    style = SangelTheme.textStyles.forComments,
                    color = Color.Black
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
                Modifier.windowInsetsBottomHeight(WindowInsets.navigationBars)
            )
        }
    }
    val dialogSlot by component.consentTextWindowSlot.subscribeAsState()
    dialogSlot.child?.instance?.also {
        ConsentScreen(it)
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
            component = PreviewSignUpComponent()
        )
    }
}

private class PreviewSignUpComponent : SignUpComponent {
    override val model = MutableValue(ModelSignUp.init("+719238392312"))
    override val consentTextWindowSlot
            : Value<ChildSlot<Unit, ConsentTextComponent>> = MutableValue(ChildSlot())

    override fun changePersonalInfoText(personalInfo: PersonalInfo) {}
    override fun onPhotoLoaded() {}

    override fun signUp() {}
    override fun onBack() {}
    override fun setUserImage(uri: Uri): Boolean {
        TODO("Not yet implemented")
    }

    override suspend fun getUserImageFilePath(): String? {
        TODO("Not yet implemented")
    }

    override fun onConsentBoxClick(consent: Consent) {}
    override fun onConsentLinkClick(consent: Consent) {}
}
