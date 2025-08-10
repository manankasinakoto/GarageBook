package com.example.garagebook.utils

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import androidx.core.content.FileProvider
import androidx.core.net.toUri
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream

object ImageUtils {

    fun createImageFile(directory: File): File {
        val fileName = "temp_${System.currentTimeMillis()}.jpg"
        return File(directory, fileName)
    }

    fun getImageUri(context: Context, file: File): Uri {
        return FileProvider.getUriForFile(
            context,
            "${context.packageName}.provider",
            file
        )
    }

    fun copyToAppPrivateStorage(context: Context, sourceUri: Uri): File {
        val inputStream: InputStream? = context.contentResolver.openInputStream(sourceUri)
        val destFile = File(context.filesDir, "engine_${System.currentTimeMillis()}.jpg")
        inputStream?.use { input ->
            FileOutputStream(destFile).use { output ->
                input.copyTo(output)
            }
        }
        return destFile
    }

    fun saveBitmapToPrivateStorage(context: Context, bitmap: Bitmap): File {
        val file = File(context.filesDir, "engine_${System.currentTimeMillis()}.jpg")
        FileOutputStream(file).use { output ->
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, output)
        }
        return file
    }
}
