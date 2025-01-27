package ru.sangel.zaya.ui.components

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import coil3.ImageLoader
import coil3.compose.AsyncImage
import coil3.compose.SubcomposeAsyncImage
import coil3.request.crossfade
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.zaya.R
import ru.sangel.zaya.utils.getImageFilePath
import ru.sangel.zaya.utils.saveImageFromUri

@Composable
fun PhotoPlaceholder(
    onSaveBitmap: () -> Unit
) {
    val context = LocalContext.current
    var imageFilePath by remember { mutableStateOf<String?>(null) }
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent(),
        onResult = { uri ->
            if (uri == null) return@rememberLauncherForActivityResult

            val isSaveSuccessful = saveImageFromUri(
                context = context,
                imageUri = uri
            )

            if (isSaveSuccessful) {
                imageFilePath = getImageFilePath(context)
                onSaveBitmap()
            }
        }
    )
    LaunchedEffect(imageFilePath) {
        imageFilePath = getImageFilePath(context)
    }

    PhotoPlaceholderBox(
        onClick = { galleryLauncher.launch("image/*") },
        imageFilePath = imageFilePath
    )
}

@Composable
private fun PhotoPlaceholderBox(
    onClick: () -> Unit,
    imageFilePath: String?
) {
    val figmaPlaceholderHeight = 268.0f
    val figmaPlaceholderWidth = 240.0f
    val aspectRatio = figmaPlaceholderHeight / figmaPlaceholderWidth
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(aspectRatio)
            .clip(MaterialTheme.shapes.medium)
            .border(
                width = 1.dp,
                color = SangelTheme.colors.minorGrey,
                shape = MaterialTheme.shapes.medium
            )
            .clickable(onClick = onClick)
    ) {
        if (imageFilePath != null) {
            SubcomposeAsyncImage(
                model = imageFilePath,
                contentDescription = "User Profile Picture",
                contentScale = ContentScale.Crop,
                imageLoader = ImageLoader.Builder(context = LocalContext.current)
                    .crossfade(true)
                    .build(),
                loading = { CircularProgressIndicator() },
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Column(
                verticalArrangement = Arrangement.spacedBy(
                    space = 16.dp,
                    alignment = Alignment.Bottom
                ),
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 26.dp, horizontal = 12.dp)
            ) {
                Text(
                    text = stringResource(id = R.string.load_photo),
                    textDecoration = TextDecoration.Underline,
                    style = SangelTheme.textStyles.bodyTxt,
                    color = SangelTheme.colors.minorGrey
                )
                Text(
                    text = stringResource(id = R.string.explain_photo_request),
                    style = SangelTheme.textStyles.minorTxt
                )
            }
        }
    }
}