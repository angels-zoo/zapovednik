package ru.sangel.zaya.utils

import android.content.Context
import android.graphics.BitmapFactory
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import java.io.OutputStream
import java.io.IOException

private const val FILE_NAME = "profile_pic.jpg"
private const val DIR_NAME = "images"

/**
 * @return true if the operation is successful
 */
fun saveImageFromUri(context: Context, imageUri: Uri) : Boolean {
    var inputStream: InputStream? = null
    var outputStream: OutputStream? = null

    try {
        // Open an InputStream from the URI
        inputStream = context.contentResolver.openInputStream(imageUri)
            ?: throw IOException("Failed to open InputStream from URI")

        // Choose a directory to save the file
        val directory = File(context.filesDir, DIR_NAME)
        if (!directory.exists()) {
            directory.mkdirs()
        }

        // Create the file where the image will be saved
        val file = File(directory, FILE_NAME)

        // Open an OutputStream to the file
        outputStream = FileOutputStream(file)

        // Copy the content from InputStream to OutputStream
        val buffer = ByteArray(1024)  // 1 KB buffer size
        var bytesRead: Int
        while (inputStream.read(buffer).also { bytesRead = it } != -1) {
            outputStream.write(buffer, 0, bytesRead)
        }

        outputStream.flush()
        return true
    } catch (e: IOException) {
        e.printStackTrace()
        return false
    } finally {
        // Close streams in finally block to avoid resource leaks
        try {
            inputStream?.close()
            outputStream?.close()
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }
}

fun loadImageBitmapFromFile(context: Context): ImageBitmap? {
    return try {
        // Define the file path within the app's internal storage
        val directory = File(context.filesDir, DIR_NAME)
        val file = File(directory, FILE_NAME)

        if (!file.exists()) {
            throw IOException("File not found: ${file.absolutePath}")
        }

        // Load the image file into an ImageBitmap
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            // For Android 9 (Pie) and above
            val source = ImageDecoder.createSource(file)
            val bitmap = ImageDecoder.decodeBitmap(source)
            bitmap.asImageBitmap()
        } else {
            // For older versions of Android
            val bitmap = BitmapFactory.decodeFile(file.absolutePath)
            bitmap.asImageBitmap()
        }
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}