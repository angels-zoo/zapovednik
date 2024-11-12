package ru.sangel.zaya.ui.components

import android.app.Activity
import android.content.Context
import android.content.SharedPreferences
import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Base64
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.core.content.edit
import ru.sangel.common.ui.theme.SangelTheme
import java.io.ByteArrayOutputStream
import ru.sangel.zaya.R

private const val USER_PHOTO_SP_KEY = "profile"
private val defaultBitmap: Bitmap = BitmapFactory.decodeResource(
    Resources.getSystem(),
    android.R.drawable.ic_menu_camera
)

private fun SharedPreferences.saveBitmap(bitmap: Bitmap) = ByteArrayOutputStream().also { stream ->
    bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)
    val imgAsString = Base64.encodeToString(stream.toByteArray(), Base64.DEFAULT)
    this.edit { putString(USER_PHOTO_SP_KEY, imgAsString) }
}

@Composable
fun PhotoPlaceholder(
    onSaveBitmap: () -> Unit
) {
    var isPhotoLoaded by remember { mutableStateOf(false) }
    val activity = LocalContext.current as Activity
    val prefs = activity.getSharedPreferences(USER_PHOTO_SP_KEY, Context.MODE_PRIVATE)
    val bitmap = remember { mutableStateOf(defaultBitmap) }
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent(),
        onResult = { uri ->
            if (uri == null) return@rememberLauncherForActivityResult

            val stream = activity.contentResolver.openInputStream(uri)
            val byteArray = stream?.readBytes()
            stream?.close()

            if (byteArray != null) {
                val newBitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.size)
                bitmap.value = newBitmap
                prefs.saveBitmap(newBitmap)
                onSaveBitmap()
                isPhotoLoaded = true
            }
        }
    )
    LaunchedEffect(bitmap.value) {
        val encodedBitmap = prefs.getString(USER_PHOTO_SP_KEY, null)
        if (encodedBitmap != null) {
            onSaveBitmap()
            isPhotoLoaded = true
            val byteArray = Base64.decode(encodedBitmap, Base64.DEFAULT)
            val bitmapFromPrefs = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.size)
            bitmap.value = bitmapFromPrefs
        }
    }

    PhotoPlaceholderBox(
        isPhotoLoaded = isPhotoLoaded,
        onClick = { galleryLauncher.launch("image/*") },
        imageBitmap = bitmap.value.asImageBitmap()
    )
}

@Composable
private fun PhotoPlaceholderBox(
    isPhotoLoaded: Boolean,
    onClick: () -> Unit,
    imageBitmap: ImageBitmap
) {
    val aspectRatio = (268.0 / 240).toFloat()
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
        if (isPhotoLoaded) {
            Image(
                bitmap = imageBitmap,
                contentDescription = "User Profile Picture",
                contentScale = ContentScale.Crop,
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