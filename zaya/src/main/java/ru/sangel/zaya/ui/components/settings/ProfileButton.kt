package ru.sangel.zaya.ui.components.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.ImageLoader
import coil3.compose.SubcomposeAsyncImage
import coil3.request.crossfade
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.zaya.R

@Composable
fun ProfileButton(
    onClick: () -> Unit,
    imageFilePath: String? = null,
    name: String,
    surname: String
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
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SubcomposeAsyncImage(
                model = imageFilePath,
                contentDescription = "User Profile Picture",
                contentScale = ContentScale.Crop,
                imageLoader = ImageLoader.Builder(context = LocalContext.current)
                    .crossfade(true)
                    .build(),
                loading = { CircularProgressIndicator() },
                modifier = Modifier
                    .size(70.dp)
                    .clip(CircleShape)
                    .border(
                        width = 2.dp,
                        color = SangelTheme.colors.sGreen,
                        shape = CircleShape
                    )
            )
            Column {
                Text(
                    text = "$name $surname",
                    style = SangelTheme.textStyles.header
                )
                Text(
                    text = stringResource(id = R.string.account),
                    style = SangelTheme.textStyles.minorTxt
                )
            }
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
private fun ProfileButtonPreview() {
    SangelTheme {
        ProfileButton(
            imageFilePath = null,
            name = "Имя",
            surname = "Фамилия",
            onClick = {}
        )
    }
}