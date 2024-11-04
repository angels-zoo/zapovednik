package ru.sangel.zaya.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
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
import ru.sangel.zaya.presentation.entities.States
import ru.sangel.zaya.ui.components.ErrorState
import ru.sangel.zaya.ui.components.LoginButton
import ru.sangel.zaya.ui.components.SignUpButton

@Composable
fun SignInScreen(component: SignInComponent) {
    val model by component.model.subscribeAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    Column(
        verticalArrangement = Arrangement.spacedBy(space = 30.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(
                horizontal = 32.dp,
                vertical = 28.dp,
            )
    ) {
        Text(
            text = stringResource(R.string.login),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = model.phoneTextField,
            onValueChange = component::onPhoneFieldChange,
            shape = MaterialTheme.shapes.medium,
            singleLine = true,
            placeholder = {
                Text(
                    text = stringResource(id = R.string.phone_number_placeholder),
                    style = SangelTheme.textStyles.minorTxtInter
                )
            },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
        )
        Column(
            verticalArrangement = Arrangement.spacedBy(
                space = 10.dp,
                alignment = Alignment.CenterVertically
            )
        ) {
            LoginButton(
                onClick = component::signIn,
                enabled = model.canNavigateToNextScreen,
                content = {
                    Text(
                        text = stringResource(R.string.sign_in_button_text),
                        style = SangelTheme.textStyles.bodyTxtInter
                    )
                }
            )
            SignUpButton(
                onClick = component::toSignUp,
                text = stringResource(id = R.string.sign_up)
            )
        }
    }
    ErrorState(model.state, snackbarHostState)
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
                        get() =
                            MutableValue(
                                SignInComponent.Model(
                                    phoneTextField = "",
                                    state = States.Loaded
                                ),
                            )

                    override fun onPhoneFieldChange(phone: String) {
                        TODO("Not yet implemented")
                    }

                    override fun signIn() {
                        TODO("Not yet implemented")
                    }

                    override fun toSignUp() {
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