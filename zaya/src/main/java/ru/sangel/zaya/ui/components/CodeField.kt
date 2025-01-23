package ru.sangel.zaya.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imeAnimationTarget
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.zaya.presentation.components.login.checkCode.ConfirmCodeComponent
import ru.sangel.zaya.presentation.entities.States

private const val CLOSING_KEYBOARD_TARGET_HEIGHT = 0

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CodeField(
    value: String,
    length: Int,
    modifier: Modifier = Modifier,
    state: States,
    keyboardOptions: KeyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
    keyboardActions: KeyboardActions = KeyboardActions(),
    highlightColorAlpha: Float = 0.2f,
    onValueChange: (String) -> Unit
) {
    val density = LocalDensity.current
    var componentWidth by remember { mutableStateOf(0.dp) }
    val size = (componentWidth.value.dp / length.dp).dp - 8.dp
    val fontSize = with(density) { (size - 15.dp).toSp() }

    var isFocused by remember { mutableStateOf(false) }

    BasicTextField(
        modifier = modifier
            .fillMaxWidth()
            .onFocusChanged { focusState ->
                isFocused = focusState.isFocused
            }
            .onGloballyPositioned {
                with(density) {
                    componentWidth = it.size.width.toDp()
                }
            },
        value = value,
        singleLine = true,
        onValueChange = {
            if (it.length <= length) onValueChange(it)
        },
        enabled = state !is States.Loading,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        decorationBox = { innerTextField ->
            Box {
                // hide the inner text field as we are dwelling the text field ourselves
                CompositionLocalProvider(
                    LocalTextSelectionColors provides TextSelectionColors(
                        handleColor = Color.Transparent,
                        backgroundColor = Color.Transparent,
                    )
                ) {
                    Box(modifier = Modifier.drawWithContent { }) {
                        innerTextField()
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    val digitBoxShape = MaterialTheme.shapes.small
                    val borderColor = if (state is States.Error) SangelTheme.colors.sRed else SangelTheme.colors.minorGrey
                    repeat(length) { index ->
                        // if char is not null, show it, otherwise show empty box
                        val currentChar = value.getOrNull(index)
                        Box(
                            modifier = modifier
                                .size(size)
                                .background(
                                    color = Color.Transparent,
                                    shape = MaterialTheme.shapes.medium,
                                )
                                .border(
                                    width = 1.dp,
                                    shape = digitBoxShape,
                                    color = borderColor
                                )
                        ) {
                            val isNextDigit = index == value.length
                            val keyboardOpenOrOpening =
                                WindowInsets.imeAnimationTarget.getBottom(LocalDensity.current) != CLOSING_KEYBOARD_TARGET_HEIGHT
                            val needHighlight =
                                isNextDigit && keyboardOpenOrOpening && isFocused
                            val highlightColor by animateColorAsState(
                                targetValue = if (needHighlight)
                                    SangelTheme.colors.sGreen.copy(highlightColorAlpha) else Color.Transparent,
                                label = ""
                            )
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        color = highlightColor,
                                        shape = digitBoxShape
                                    )
                            ) {
                                Text(
                                    text = currentChar?.toString() ?: "_",
                                    style = SangelTheme.textStyles.minorTxt.copy(
                                        fontSize = fontSize,
                                        color = SangelTheme.colors.majorBlack,
                                        fontWeight = FontWeight.Light
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    )
}

@Preview(device = "id:Nexus One")
@Preview(device = "id:Galaxy Nexus")
@Preview(device = "id:Nexus 4")
@Preview(device = "id:pixel_3a")
@Preview(device = "id:pixel_fold")
@Composable
private fun PreviewCodeField() {
    SangelTheme {
        Surface(
            modifier = Modifier.fillMaxSize()
        ) {
            Column(modifier = Modifier.padding(32.dp)) {
                CodeField(
                    value = "123",
                    length = ConfirmCodeComponent.Model.CODE_LENGTH,
                    onValueChange = {},
                    state = States.Loaded
                )
            }
        }
    }
}
