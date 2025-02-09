package ru.sangel.zaya.ui.components.sign_up

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import ru.sangel.zaya.R
import ru.sangel.zaya.presentation.components.login.signUp.entities.Consent

private const val TAG = "ConsentText"

@Composable
fun Consent.consentAnnotatedText(
    onClick: () -> Unit = {}
): AnnotatedString = when (this.consentType) {
    Consent.ConsentType.USER_AGREEMENT -> buildAnnotatedString {
        append("Принимаю ")
        withLink(
            link = LinkAnnotation.Clickable(
                tag = TAG,
                styles = TextLinkStyles(style = SpanStyle(textDecoration = TextDecoration.Underline)),
                linkInteractionListener = {
                    onClick()
                }
            )
        ) {
            append("пользовательское соглашение")
        }
    }

    Consent.ConsentType.PERSONAL_DATA -> buildAnnotatedString {
        append(stringResource(id = R.string.personal_data))
    }

    Consent.ConsentType.RULES_OF_DEVICE_USE -> buildAnnotatedString {
        append("Ознакомлен с ")
        withLink(
            link = LinkAnnotation.Clickable(
                tag = TAG,
                styles = TextLinkStyles(style = SpanStyle(textDecoration = TextDecoration.Underline)),
                linkInteractionListener = {
                    onClick()
                }
            )
        ) {
            append("правилами пользования устройством")
        }
    }
}