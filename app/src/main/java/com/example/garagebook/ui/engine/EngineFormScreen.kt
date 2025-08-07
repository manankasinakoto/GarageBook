package com.example.garagebook.ui.engine

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Environment
import androidx.compose.foundation.layout.*
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
//import androidx.compose.ui.text.input.KeyboardOptions
import androidx.compose.ui.Alignment
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.PermissionStatus
import com.google.accompanist.permissions.isGranted
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

import com.google.accompanist.permissions.rememberPermissionState

@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
@Composable
fun EngineFormScreen() {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    var engineName by remember { mutableStateOf("") }
    var displacement by remember { mutableStateOf("") }
    var cylinders by remember { mutableStateOf("") }
    var cylinderConfig by remember { mutableStateOf("") }
    var fuelType by remember { mutableStateOf("") }
    var induction by remember { mutableStateOf("") }
    var bore by remember { mutableStateOf("") }
    var stroke by remember { mutableStateOf("") }
    var productionYear by remember { mutableStateOf("") }
    var imagePath by remember { mutableStateOf("") }
    var compressionRatio by remember { mutableStateOf("") }

    // Image handling state
    var imageBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var imageUri by remember { mutableStateOf<Uri?>(null) }

    // Camera permission state
    val cameraPermissionState = rememberPermissionState(android.Manifest.permission.CAMERA)

    // Create temporary file for camera capture
    val photoFile = remember {
        createImageFile(context)
    }
    val photoUri = remember(photoFile) {
        FileProvider.getUriForFile(
            context,
            "${context.packageName}.provider",
            photoFile
        )
    }

    // Gallery launcher
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent(),
        onResult = { uri ->
            uri?.let {
                val inputStream = context.contentResolver.openInputStream(uri)
                val bitmap = BitmapFactory.decodeStream(inputStream)
                imageBitmap = bitmap
                imageUri = uri
            }
        }
    )

    // Camera launcher
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture(),
        onResult = { success ->
            if (success) {
                val bitmap = BitmapFactory.decodeFile(photoFile.absolutePath)
                imageBitmap = bitmap
                imageUri = photoUri
            }
        }
    )

    var showRationaleDialog by remember { mutableStateOf(false) }

    if (showRationaleDialog) {
        AlertDialog(
            onDismissRequest = { showRationaleDialog = false },
            title = { Text("Camera Permission Needed") },
            text = { Text("This app needs camera access to take photos of engines") },
            confirmButton = {
                Button(onClick = {
                    cameraPermissionState.launchPermissionRequest()
                    showRationaleDialog = false
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showRationaleDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Add Engine", style = MaterialTheme.typography.headlineSmall)

        Spacer(Modifier.height(16.dp))


        // Image selection section
        imageBitmap?.let { bitmap ->
            Image(
                bitmap = bitmap.asImageBitmap(),
                contentDescription = "Selected image",
                modifier = Modifier.size(150.dp)
            )
            Spacer(Modifier.height(8.dp))
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { galleryLauncher.launch("image/*") }) {
                Text("Gallery")
            }

            Button(onClick = {
                when (cameraPermissionState.status) {
                    is PermissionStatus.Granted -> {
                        cameraLauncher.launch(photoUri)
                    }
                    is PermissionStatus.Denied -> {
                        if ((cameraPermissionState.status as PermissionStatus.Denied).shouldShowRationale) {
                            // Explain why you need the permission
                            showRationaleDialog = true
                        } else {
                            // First time request or permanently denied
                            cameraPermissionState.launchPermissionRequest()
                        }
                    }
                }
            }) {
                Text("Camera")
            }
        }

        Spacer(Modifier.height(16.dp))



        OutlinedTextField(
            value = engineName,
            onValueChange = { engineName = it },
            label = { Text("Engine Name") }
        )

        OutlinedTextField(
            value = displacement,
            onValueChange = { displacement = it },
            label = { Text("Displacement (cc)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        OutlinedTextField(
            value = cylinders,
            onValueChange = { cylinders = it },
            label = { Text("Cylinders") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        OutlinedTextField(
            value = cylinderConfig,
            onValueChange = { cylinderConfig = it },
            label = { Text("Cylinder Config") }
        )

        OutlinedTextField(
            value = fuelType,
            onValueChange = { fuelType = it },
            label = { Text("Fuel Type") }
        )

        OutlinedTextField(
            value = induction,
            onValueChange = { induction = it },
            label = { Text("Induction") }
        )

        OutlinedTextField(
            value = bore,
            onValueChange = { bore = it },
            label = { Text("Bore (mm)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        OutlinedTextField(
            value = stroke,
            onValueChange = { stroke = it },
            label = { Text("Stroke (mm)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        OutlinedTextField(
            value = productionYear,
            onValueChange = { productionYear = it },
            label = { Text("Production Year") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        OutlinedTextField(
            value = imagePath,
            onValueChange = { imagePath = it },
            label = { Text("Image Path") }
        )

        OutlinedTextField(
            value = compressionRatio,
            onValueChange = { compressionRatio = it },
            label = { Text("Compression Ratio") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(Modifier.height(24.dp))

        Button(onClick = {
            // Simulate saving or printing values
            Toast.makeText(context, "Engine Added: $engineName", Toast.LENGTH_SHORT).show()
        }) {
            Text("Submit")
        }
    }
}

private fun createImageFile(context: android.content.Context): File {
    val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
    val storageDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)
    return File.createTempFile(
        "JPEG_${timeStamp}_",
        ".jpg",
        storageDir
    )
}
