package ru.sangel.zaya.ui.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import ru.sangel.common.ui.theme.SangelTheme

@Composable
fun SangelTextField(
    text : String,
    onTextChange: (String) -> Unit,
    placeholderText: String = "",
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default
) {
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
        keyboardOptions = keyboardOptions
    )
}

@Preview
@Composable
private fun SangelTextFieldPreview() {
    SangelTheme {
        Surface(
            modifier = Modifier
                .fillMaxSize()
        ) {
            SangelTextField(
                text = "",
                onTextChange = {},
                placeholderText = "Введите имя"
            )
        }
    }
}