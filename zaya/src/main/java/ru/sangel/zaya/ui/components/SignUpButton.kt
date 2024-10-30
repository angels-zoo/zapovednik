package ru.sangel.zaya.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.common.ui.theme.s_green
import ru.sangel.zaya.R

@Composable
fun SignUpButton(
    onClick: () -> Unit,
    text : String
) {
    Button(
        modifier = Modifier
            .fillMaxWidth(),
        onClick = onClick,
        contentPadding = PaddingValues(vertical = 16.dp),
        shape = MaterialTheme.shapes.medium,
        content = {
            Text(
                text = text,
                color = s_green,
                style = MaterialTheme.typography.titleSmall
            )
        },
        colors = ButtonDefaults.buttonColors().copy(
            containerColor = Color.Transparent
        ),
        border = BorderStroke(
            width = 2.dp,
            color = s_green
        )
    )
}

@Preview
@Composable
private fun PreviewSignUpButton() {
    SangelTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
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
                SignUpButton(
                    onClick = {},
                    text = stringResource(id = R.string.sign_up)
                )
            }
        }
    }
}