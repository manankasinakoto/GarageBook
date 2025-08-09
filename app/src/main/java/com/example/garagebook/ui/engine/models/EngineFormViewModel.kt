package com.example.garagebook.ui.engine.models

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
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

    // File handling
    lateinit var photoFile: File
    lateinit var photoUri: Uri

    // Calculated displacement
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

    fun initializeImageFiles(context: Context) {
        photoFile = ImageUtils.createImageFile(context)
        photoUri = ImageUtils.getImageUri(context, photoFile)
    }

    fun onGalleryImageSelected(context: Context, uri: Uri?) {
        uri?.let {
            imageUri = uri
            imageBitmap = ImageUtils.uriToBitmap(context, uri)
        }
    }

    fun onCameraImageCaptured() {
        imageUri = photoUri
        imageBitmap = BitmapFactory.decodeFile(photoFile.absolutePath)
    }
}