package ru.sangel.zaya.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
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
    enabled: Boolean = true,
    placeholderIcon: ImageVector? = null
) {
    Column {
        OutlinedTextField(
            value = text,
            onValueChange = onTextChange,
            shape = MaterialTheme.shapes.medium,
            singleLine = true,
            placeholder = {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    placeholderIcon?.let {
                        Icon(
                            imageVector = it,
                            contentDescription = null,
                        )
                    }
                    Text(
                        text = placeholderText,
                        style = SangelTheme.textStyles.minorTxt
                    )
                }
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SangelBasicTextField(
    value: String,
    onValueChange: (String) -> Unit,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    errorText: String? = null,
    cursorColor: Color = Color.Transparent,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    contentInsideDecorationBox: @Composable (frameworkTextField: @Composable () -> Unit) -> Unit
) {
    Column {
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            visualTransformation = visualTransformation,
            interactionSource = interactionSource,
            cursorBrush = SolidColor(cursorColor),
            decorationBox = { innerTextField ->
                OutlinedTextFieldDefaults.DecorationBox(
                    value = value,
                    visualTransformation = visualTransformation,
                    innerTextField = { contentInsideDecorationBox(innerTextField) },
                    interactionSource = interactionSource,
                    enabled = true,
                    singleLine = true,
                    container = {
                        OutlinedTextFieldDefaults.ContainerBox(
                            enabled = true,
                            isError = false,
                            interactionSource = interactionSource,
                            colors = OutlinedTextFieldDefaults.colors(),
                            shape = MaterialTheme.shapes.medium
                        )
                    }
                )
            },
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
                    placeholderIcon = Icons.Outlined.Search
                )
                SangelTextField(
                    text = "123 Имя",
                    onTextChange = {},
                    placeholderText = "Введите имя",
                    isError = true,
                    errorText = "Некорректное имя"
                )
            }
        }
    }
}