package ru.sangel.zaya.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.sangel.common.ui.theme.SangelTheme

@Composable
fun ConsentCheckBox(
    isChecked: Boolean,
    onClick: () -> Unit
) {
    val shape = MaterialTheme.shapes.medium
    Box(
        modifier = Modifier
            .size(42.dp)
            .clip(shape)
            .border(2.dp, SangelTheme.colors.minorGrey, shape)
            .clickable(onClick = onClick)
    ) {
        if (isChecked) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .background(SangelTheme.colors.majorGreen)
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Consent"
                )
            }
        }
    }
}

@Preview
@Composable
private fun CheckBoxPreview() {
    SangelTheme {
        Surface {
            ConsentCheckBox(isChecked = false, onClick = {})
            ConsentCheckBox(isChecked = true, onClick = {})
        }
    }
}