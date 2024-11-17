package ru.sangel.zaya.utils

import android.content.SharedPreferences
import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Base64
import androidx.core.content.edit
import java.io.ByteArrayOutputStream

internal const val USER_PHOTO_SP_KEY = "profile"

internal val defaultBitmap: Bitmap = BitmapFactory.decodeResource(
    Resources.getSystem(),
    android.R.drawable.ic_menu_camera
)

internal fun SharedPreferences.saveBitmap(bitmap: Bitmap) = ByteArrayOutputStream().also { stream ->
    bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)
    val imgAsString = Base64.encodeToString(stream.toByteArray(), Base64.DEFAULT)
    this.edit { putString(USER_PHOTO_SP_KEY, imgAsString) }
}