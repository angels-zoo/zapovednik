package ru.sangel.auth.ui.checkCode

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import sangel.shared.auth.ui.generated.resources.Res
import org.jetbrains.compose.resources.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.common.ui.theme.buttons.SangelButtonWideGreen
import ru.sangel.common.ui.theme.text.CodeField
import ru.sangel.zaya.presentation.entities.States
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import org.jetbrains.compose.ui.tooling.preview.Preview
import ru.sangel.auth.ui.checkCode.component.ConfirmCodeComponent
import sangel.shared.auth.ui.generated.resources.code_has_been_sent_to_number
import sangel.shared.auth.ui.generated.resources.do_not_get_code
import sangel.shared.auth.ui.generated.resources.enter
import sangel.shared.auth.ui.generated.resources.enter_code
import sangel.shared.auth.ui.generated.resources.get_new_code_in
import sangel.shared.auth.ui.generated.resources.resend_code
import sangel.shared.auth.ui.generated.resources.verification

private const val TAG = "ConfirmCodeScreen"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfirmCodeScreen(component: ConfirmCodeComponent) {

    val model by component.model.subscribeAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                navigationIcon = {
                    IconButton(onClick = component::backToSignIn) {
                        Icon(Icons.AutoMirrored.Default.KeyboardArrowLeft, contentDescription = "back")
                    }
                },
                title = {
                    Text(
                        text = stringResource(Res.string.verification),
                        style = SangelTheme.textStyles.bodyTxt,
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors().copy(containerColor = Color.Transparent),
            )
        },
        bottomBar = {
            SangelButtonWideGreen(
                onClick = component::enter,
                enabled = model.isCodeValid && model.state !is States.Loading,
                modifier = Modifier.padding(horizontal = 28.dp, vertical = 16.dp)
                    .windowInsetsPadding(WindowInsets.safeDrawing)
            ) {
                Text(
                    text = stringResource(Res.string.enter)
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(modifier = Modifier.size(68.dp))
            Text(
                text = stringResource(Res.string.enter_code),
                style = SangelTheme.textStyles.title,
            )
            Spacer(modifier = Modifier.size(24.dp))
            Text(
                text = stringResource(Res.string.code_has_been_sent_to_number),
                style = SangelTheme.textStyles.caption1R,
            )
            Text(
                text = component.phoneNumber,
                style = SangelTheme.textStyles.caption1R.copy(
                    color = SangelTheme.colors.sGreen
                ),
            )
            Spacer(modifier = Modifier.size(24.dp))
            CodeField(
                value = model.code,
                length = ConfirmCodeComponent.Model.CODE_LENGTH,
                onValueChange = component::onCodeChanges,
                isLoading =  model.state == States.Loading,
                isError = model.state is States.Error,
            )
            Spacer(modifier = Modifier.size(24.dp))
            Text(
                text = buildAnnotatedString {
                    val underlineSpanStyle = SpanStyle(textDecoration = TextDecoration.Underline)
                    if (model.secondsLeft > 0) {
                        append(text = stringResource(Res.string.get_new_code_in))
                        append(" ${model.secondsLeftFormatted}")
                    } else {
                        append(stringResource(Res.string.do_not_get_code) + " ")
                        withLink(
                            link = LinkAnnotation.Clickable(
                                tag = TAG,
                                styles = TextLinkStyles(style = underlineSpanStyle),
                                linkInteractionListener = {
                                    component.resendCode()
                                }
                            )
                        ) {
                            append(stringResource(Res.string.resend_code))
                        }
                    }
                },
                style = SangelTheme.textStyles.caption1R,
                color = SangelTheme.colors.minorGrey
            )
        }
    }
}

@Preview
@Composable
private fun SignInPreview() {
    SangelTheme {
        Surface {
            ConfirmCodeScreen(
                object : ConfirmCodeComponent {
                    override val model: Value<ConfirmCodeComponent.Model>
                        get() = MutableValue(ConfirmCodeComponent.Model(secondsLeft = 0))
                    override val phoneNumber: String
                        get() = "+79932191514"

                    override fun onCodeChanges(code: String) {
                        TODO("Not yet implemented")
                    }

                    override fun backToSignIn() {
                        TODO("Not yet implemented")
                    }

                    override fun enter() {
                        TODO("Not yet implemented")
                    }

                    override fun resendCode() {
                        TODO("Not yet implemented")
                    }
                }
            )
        }
    }
}
