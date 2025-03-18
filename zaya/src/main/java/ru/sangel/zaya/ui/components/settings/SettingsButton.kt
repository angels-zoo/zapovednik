package ru.sangel.zaya.ui.components.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.zaya.R

@Composable
fun SettingsButton(
    text: String,
    iconPainter: Painter,
    onClick: () -> Unit
) {
    val shape = MaterialTheme.shapes.medium
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(color = SangelTheme.colors.greyLight, shape = shape)
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(space = 16.dp)
        ) {
            Icon(
                painter = iconPainter,
                contentDescription = stringResource(id = R.string.settings),
                modifier = Modifier.size(28.dp),
                tint = SangelTheme.colors.sGreen
            )
            Text(
                text = text,
                style = SangelTheme.textStyles.minorTxt.copy(color = SangelTheme.colors.majorBlack)
            )
        }
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = SangelTheme.colors.greySymbols
        )
    }
}

@Preview
@Composable
private fun SettingsButtonPreview() {
    SangelTheme {
        SettingsButton(
            text = "Контакты",
            iconPainter = painterResource(id = R.drawable.ic_contacts),
            onClick = {}
        )
    }
}