package ru.sangel.zaya.ui.login

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.zaya.R
import ru.sangel.zaya.presentation.components.login.checkCode.ConfirmCodeComponent
import ru.sangel.zaya.presentation.entities.States
import ru.sangel.zaya.ui.components.CodeField
import ru.sangel.zaya.ui.components.SangelButtonWideGreen

private const val TAG = "ConfirmCodeScreen"

@Composable
fun ConfirmCodeScreen(component: ConfirmCodeComponent) {

    val model by component.model.subscribeAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.spacedBy(
            space = 18.dp,
            alignment = Alignment.CenterVertically
        )
    ) {
        Text(
            text = stringResource(R.string.enter_sangel),
            style = SangelTheme.textStyles.header,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.CenterStart
        ) {
            Icon(
                painter = painterResource(id = R.drawable.back_icon),
                contentDescription = "back",
                tint = SangelTheme.colors.sGreen,
                modifier = Modifier
                    .size(30.dp)
                    .clip(CircleShape)
                    .clickable(
                        onClick = { component.backToSignIn() }
                    )
            )
            Text(
                text = stringResource(id = R.string.enter_code),
                style = SangelTheme.textStyles.bodyTxt,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            CodeField(
                value = model.code,
                length = ConfirmCodeComponent.Model.CODE_LENGTH,
                onValueChange = component::onCodeChanges,
                state = model.state
            )
            Text(
                text = buildAnnotatedString {
                    append(
                        text = stringResource(
                            id = R.string.code_has_been_sent_to_number,
                            component.phoneNumber
                        )
                    )
                    append("\n\n")

                    val underlineSpanStyle = SpanStyle(textDecoration = TextDecoration.Underline)
                    if (model.secondsLeft > 0) {
                        append(
                            text = stringResource(id = R.string.get_new_code_in) + " "
                        )
                        withStyle(style = underlineSpanStyle) {
                            append(model.secondsLeftFormatted)
                        }
                    } else {
                        withLink(
                            link = LinkAnnotation.Clickable(
                                tag = TAG,
                                styles = TextLinkStyles(style = underlineSpanStyle),
                                linkInteractionListener = {
                                    component.resendCode()
                                }
                            )
                        ) {
                            append(stringResource(id = R.string.get_new_code))
                        }
                    }
                },
                style = SangelTheme.textStyles.minorTxt
            )
        }
        SangelButtonWideGreen(
            enabled = model.isCodeValid && model.state !is States.Loading,
            onClick = component::enter,
            content = {
                Text(
                    text = stringResource(id = R.string.enter),
                    style = SangelTheme.textStyles.bodyTxt,
                    color = SangelTheme.colors.majorWhite
                )
            }
        )
    }
}

@Preview(device = "id:pixel_3a")
@Preview(device = "id:Nexus One")
@Preview(device = "id:Galaxy Nexus")
@Preview(device = "id:Nexus 4")
@Preview(device = "id:pixel_fold")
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
