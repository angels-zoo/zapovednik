package ru.sangel.common.ui.theme.buttons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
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
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview
import ru.sangel.common.ui.theme.SangelTheme

@Composable
fun SangelButtonWideGreen(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    onClick: () -> Unit,
    content: @Composable (RowScope) -> Unit,
) {
    Button(
        onClick = onClick,
        contentPadding = PaddingValues(vertical = 16.dp),
        content = content,
        modifier = modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = SangelTheme.colors.sGreen,
            disabledContainerColor = SangelTheme.colors.majorGreen,
            contentColor = SangelTheme.colors.majorWhite,
            disabledContentColor = SangelTheme.colors.majorWhite
        ),
        shape = MaterialTheme.shapes.medium,
        enabled = enabled
    )
}

@Preview
@Composable
private fun PreviewLoginButton() {
    SangelTheme {
        Surface {
            Column(
                verticalArrangement = Arrangement.spacedBy(
                    space = 16.dp,
                    alignment = Alignment.CenterVertically
                ),
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxSize().padding(16.dp)
            ) {
                SangelButtonWideGreen(
                    onClick = { /*TODO*/ },
                    content = {
                        Text("123")
                    }
                )
                SangelButtonWideGreen(
                    onClick = { /*TODO*/ },
                    content = {
                        Text("123")
                    },
                    enabled = false
                )
            }
        }
    }
}
