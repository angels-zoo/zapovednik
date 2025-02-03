package ru.sangel.zaya.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.sangel.common.ui.theme.SangelTheme

@Composable
fun SangelTextField(
    text: String,
    onTextChange: (String) -> Unit,
    placeholderText: String = "",
    isError: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    errorText: String? = null,
    enabled: Boolean = true
) {
    Column {
        OutlinedTextField(
            value = text,
            onValueChange = onTextChange,
            shape = MaterialTheme.shapes.medium,
            singleLine = true,
            placeholder = {
                Text(
                    text = placeholderText,
                    style = SangelTheme.textStyles.minorTxt
                )
            },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            visualTransformation = visualTransformation,
            isError = isError,
            enabled = enabled,
            readOnly = !enabled
        )
        AnimatedVisibility(visible = errorText != null) {
            Text(
                text = errorText ?: "",
                style = SangelTheme.textStyles.forComments
            )
        }
    }
}

@Preview
@Composable
private fun SangelTextFieldPreview() {
    SangelTheme {
        Surface(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(
                    space = 16.dp,
                    alignment = Alignment.CenterVertically
                ),
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp)
            ) {
                SangelTextField(
                    text = "",
                    onTextChange = {},
                    placeholderText = "Введите имя",
                )
                SangelTextField(
                    text = "123 Имя",
                    onTextChange = {},
                    placeholderText = "Введите имя",
                    isError = true,
                    errorText = "Некорректное имя")
            }
        }
    }
}