package com.example.garagebook.ui.engine.models

import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.MediaStore
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.garagebook.utils.ImageUtils
import java.io.File
import kotlin.math.PI

class EngineFormViewModel : ViewModel() {
    // Form state
    var engineName by mutableStateOf("")
    var bore by mutableStateOf("")
    var stroke by mutableStateOf("")
    var cylinders by mutableStateOf("")
    var cylinderConfig by mutableStateOf("")
    var fuelType by mutableStateOf("")
    var induction by mutableStateOf("")
    var productionYear by mutableStateOf("")
    var compressionRatio by mutableStateOf("")
    var imageBitmap by mutableStateOf<Bitmap?>(null)
    var imageUri by mutableStateOf<Uri?>(null)

    // Permission dialog
    var showRationaleDialog by mutableStateOf(false)

    // Photo temp storage for camera capture
    lateinit var tempCameraFile: File
    lateinit var tempCameraUri: Uri

    val displacement: Double
        get() = calculateDisplacement()

    private fun calculateDisplacement(): Double {
        return try {
            val boreValue = bore.toDoubleOrNull() ?: 0.0
            val strokeValue = stroke.toDoubleOrNull() ?: 0.0
            val cylindersValue = cylinders.toIntOrNull() ?: 0

            if (boreValue > 0 && strokeValue > 0 && cylindersValue > 0) {
                (PI / 4) * boreValue * boreValue * strokeValue * cylindersValue / 1000
            } else {
                0.0
            }
        } catch (e: Exception) {
            0.0
        }
    }

    fun prepareCameraTempFile(context: Context) {
        tempCameraFile = ImageUtils.createImageFile(context.cacheDir)
        tempCameraUri = ImageUtils.getImageUri(context, tempCameraFile)
    }

    /** Handles gallery-picked image */
    fun onGalleryImageSelected(context: Context, sourceUri: Uri?) {
        sourceUri ?: return
        val savedFile = ImageUtils.copyToAppPrivateStorage(context, sourceUri)
        imageUri = Uri.fromFile(savedFile)
        imageBitmap = BitmapFactory.decodeFile(savedFile.absolutePath)
    }

    /** Handles camera-captured image */
    fun onCameraImageCaptured(context: Context) {
        val bitmap = BitmapFactory.decodeFile(tempCameraFile.absolutePath) ?: return

        // Save to public gallery
        saveToGallery(context, bitmap)

        // Save private copy for app
        val privateFile = ImageUtils.saveBitmapToPrivateStorage(context, bitmap)
        imageUri = Uri.fromFile(privateFile)
        imageBitmap = bitmap
    }

    private fun saveToGallery(context: Context, bitmap: Bitmap) {
        val contentValues = ContentValues().apply {
            put(MediaStore.Images.Media.DISPLAY_NAME, "engine_${System.currentTimeMillis()}.jpg")
            put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
            put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/GarageBook")
        }

        val uri = context.contentResolver.insert(
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
            contentValues
        )

        uri?.let {
            context.contentResolver.openOutputStream(it)?.use { out ->
                bitmap.compress(Bitmap.CompressFormat.JPEG, 90, out)
            }
        }
    }
}