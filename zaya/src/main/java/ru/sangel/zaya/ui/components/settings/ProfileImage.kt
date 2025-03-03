package ru.sangel.zaya.ui.components.settings

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil3.ImageLoader
import coil3.compose.AsyncImage
import ru.sangel.common.ui.theme.SangelTheme

@Composable
fun ProfileImage(
    setUserImage: (Uri) -> Unit,
    userImageFilePath: String?
) {
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent(),
        onResult = { uri ->
            if (uri == null) return@rememberLauncherForActivityResult
            setUserImage(uri)
        }
    )
    if (userImageFilePath != null) {
        val context = LocalContext.current
        val imageLoader = remember(context) { ImageLoader.Builder(context).build() }
        AsyncImage(
            model = userImageFilePath,
            contentDescription = "User Profile Picture",
            contentScale = ContentScale.Crop,
            imageLoader = imageLoader,
            modifier = Modifier
                .size(108.dp)
                .clip(CircleShape)
                .clickable { galleryLauncher.launch("image/*") }
                .border(
                    width = 2.dp,
                    color = SangelTheme.colors.sGreen,
                    shape = CircleShape
                )
        )
    }
}