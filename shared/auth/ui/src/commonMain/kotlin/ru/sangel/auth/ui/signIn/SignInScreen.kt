package ru.sangel.auth.ui.signIn

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import org.jetbrains.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.common.ui.theme.buttons.SangelButtonWideGreen
import org.jetbrains.compose.resources.stringResource
import ru.sangel.auth.ui.signIn.component.SignInComponent
import sangel.shared.auth.ui.generated.resources.Res
import sangel.shared.auth.ui.generated.resources.sign_in
import sangel.shared.auth.ui.generated.resources.agreement_prefix
import sangel.shared.auth.ui.generated.resources.privacy_policy
import sangel.shared.auth.ui.generated.resources.terms_of_use
import sangel.shared.auth.ui.generated.resources.enter
import sangel.shared.auth.ui.generated.resources.enter_your_phone_number

private const val TAG = "SignInScreen"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignInScreen(component: SignInComponent) {
    val model by component.model.subscribeAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        text = stringResource(Res.string.sign_in),
                        style = SangelTheme.textStyles.bodyTxt,
                        fontWeight = FontWeight.Bold,
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = SangelTheme.colors.majorWhite,
                ))
        },
        bottomBar = {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp, vertical = 16.dp)
                    .windowInsetsPadding(WindowInsets.safeDrawing),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(

                    text = buildAnnotatedString {
                        val underlineSpanStyle = SpanStyle(textDecoration = TextDecoration.Underline)

                        append(text = stringResource(Res.string.agreement_prefix))

                        withLink(
                            link = LinkAnnotation.Clickable(
                                tag = TAG,
                                styles = TextLinkStyles(style = underlineSpanStyle),
                                linkInteractionListener = {
                                    TODO()
                                }
                            )
                        ) {
                            append(stringResource(Res.string.privacy_policy))
                        }

                        append(" и ")

                        withLink(
                            link = LinkAnnotation.Clickable(
                                tag = TAG,
                                styles = TextLinkStyles(style = underlineSpanStyle),
                                linkInteractionListener = {
                                    TODO()
                                }
                            )
                        ) {
                            append(stringResource(Res.string.terms_of_use))
                        }
                    },
                    style = SangelTheme.textStyles.minorTxt,
                    fontSize = 9.sp
                )

                SangelButtonWideGreen(
                    onClick = { component.toCheckCode() },
                    enabled = model.canNavigateToNextScreen,
                    content = {
                        Text(
                            text = stringResource(Res.string.enter),
                            style = SangelTheme.textStyles.bodyTxt,
                            color = SangelTheme.colors.majorWhite
                        )
                    }
                )
            }
        }
    ){ padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 32.dp),
            verticalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            Text(
                text = stringResource(Res.string.enter_your_phone_number),
                style = SangelTheme.textStyles.minorTxt,
                fontSize = 13.sp,
                modifier = Modifier.fillMaxWidth()
            )
            SangelPhoneTextField(
                value = model.phoneTextField,
                onValueChange = component::onPhoneFieldChange,
                phoneValidity = model.phoneValidity,
                keyboardActions = KeyboardActions(
                    onDone = {
                        component.toCheckCode()
                    }
                )
            )
        }
    }
}

@Preview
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
