package ru.sangel.zaya.ui.components.settings

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil3.ImageLoader
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import ru.sangel.common.ui.theme.SangelTheme

@Composable
fun ProfileImage(
    setUserImage: (Uri) -> Unit,
    userImageFilePath: String?
) {
    var trigger by remember { mutableIntStateOf(1) }
    val context = LocalContext.current
    val imageLoader = remember(context) { ImageLoader.Builder(context).build() }
    val request = ImageRequest.Builder(context)
        .data(userImageFilePath)
        .memoryCacheKey(trigger.toString())
        .crossfade(true)
        .build()
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent(),
        onResult = { uri ->
            if (uri == null) return@rememberLauncherForActivityResult
            setUserImage(uri)
            trigger = (Int.MIN_VALUE..Int.MAX_VALUE).random()
        }
    )
    if (userImageFilePath != null) {
        AsyncImage(
            model = request,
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