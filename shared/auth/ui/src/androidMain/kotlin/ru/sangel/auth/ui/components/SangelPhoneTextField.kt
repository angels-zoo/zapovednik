package ru.sangel.auth.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import ru.sangel.auth.ui.signIn.SignInComponent
import ru.sangel.common.ui.theme.keyboardOpenOrOpening
import ru.sangel.common.ui.theme.text.SangelBasicTextField

@Composable
fun SangelPhoneTextField(
    value: String,
    onValueChange: (String) -> Unit,
    phoneValidity: SignInComponent.PhoneValidity,
    keyboardActions: KeyboardActions
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()
    val hasPrefixText = !isFocused || (!keyboardOpenOrOpening() && value.isEmpty())
    SangelBasicTextField(
        value = value,
        onValueChange = onValueChange,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Phone,
            imeAction = if (phoneValidity == SignInComponent.PhoneValidity.Valid) ImeAction.Done else ImeAction.Default
        ),
        keyboardActions = keyboardActions,
        visualTransformation = RuPhoneVisualTransformation(),
        interactionSource = interactionSource,
        contentInsideDecorationBox = { innerTextField ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                AnimatedVisibility(hasPrefixText) {
                    Text(text = "Номер телефона | ")
                }
                Text(text = "+7 ")
                AnimatedVisibility(
                    visible = !hasPrefixText,
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    innerTextField()
                }
            }
        }
    )
}
