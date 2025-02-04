package ru.sangel.zaya.ui.login

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.zaya.R
import ru.sangel.zaya.presentation.components.login.signIn.SignInComponent
import ru.sangel.zaya.presentation.components.login.signIn.SignInComponent.PhoneValidity
import ru.sangel.zaya.ui.components.SangelBasicTextField
import ru.sangel.zaya.ui.components.SangelButtonWideGreen
import ru.sangel.zaya.ui.components.SangelTextField

@Composable
fun SignInScreen(component: SignInComponent) {
    val model by component.model.subscribeAsState()

    Column(
        verticalArrangement = Arrangement.spacedBy(
            alignment = Alignment.CenterVertically,
            space = 30.dp
        ),
        modifier = Modifier
            .fillMaxSize()
            .padding(
                horizontal = 32.dp,
                vertical = 28.dp,
            )
    ) {
        Text(
            text = stringResource(R.string.enter_sangel),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        val value = model.phoneTextField
        val interactionSource = remember { MutableInteractionSource() }
        val isFocused by interactionSource.collectIsFocusedAsState()
        SangelBasicTextField(
            value = value,
            onValueChange = component::onPhoneFieldChange,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Phone,
                imeAction = if (model.phoneValidity == PhoneValidity.Valid) ImeAction.Done else ImeAction.Default
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    component.toCheckCode()
                }
            ),
            visualTransformation = RuPhoneVisualTransformation(),
            interactionSource = interactionSource,
            contentInsideDecorationBox = { innerTextField ->
                if (!isFocused) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Text(text = "Номер телефона | ")
                        innerTextField()
                    }
                } else innerTextField()
            }
        )
        Column(
            verticalArrangement = Arrangement.spacedBy(
                space = 10.dp,
                alignment = Alignment.CenterVertically
            )
        ) {
            SangelButtonWideGreen(
                onClick = { component.toCheckCode() },
                enabled = model.canNavigateToNextScreen,
                content = {
                    Text(
                        text = stringResource(R.string.enter),
                        style = SangelTheme.textStyles.bodyTxt,
                        color = SangelTheme.colors.majorWhite
                    )
                }
            )
        }
    }
}

@Preview(device = "id:Nexus One")
@Preview(device = "id:Galaxy Nexus")
@Preview(device = "id:Nexus 4")
@Preview(device = "id:pixel_3a")
@Preview(device = "id:pixel_fold")
@Composable
private fun SignInPreview() {
    SangelTheme {
        Surface {
            SignInScreen(
                object : SignInComponent {
                    override val model: Value<SignInComponent.Model>
                        get() = MutableValue(SignInComponent.Model())

                    override fun onPhoneFieldChange(phone: String) {
                        TODO("Not yet implemented")
                    }

                    override fun toCheckCode() {
                        TODO("Not yet implemented")
                    }
                },
            )
        }
    }
}