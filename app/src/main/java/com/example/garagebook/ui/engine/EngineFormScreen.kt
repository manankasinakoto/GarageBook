package com.example.garagebook.ui.engine

import androidx.compose.foundation.layout.*
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.Alignment
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.PermissionStatus
import com.google.accompanist.permissions.rememberPermissionState
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.garagebook.ui.engine.components.EngineFormHeader
import com.example.garagebook.ui.engine.components.EngineImageSection
import com.example.garagebook.ui.engine.components.EngineSpecsForm
import com.example.garagebook.ui.engine.models.EngineFormViewModel
import com.example.garagebook.ui.theme.AutomotiveColors

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun EngineFormScreen(
    viewModel: EngineFormViewModel = viewModel()
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    // Camera permission state
    val cameraPermissionState = rememberPermissionState(android.Manifest.permission.CAMERA)

    // Initialize image files
    LaunchedEffect(Unit) {
        viewModel.prepareCameraTempFile(context)
    }

    // Gallery launcher
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent(),
        onResult = { uri ->
            viewModel.onGalleryImageSelected(context, uri)
        }
    )

    // Camera launcher
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture(),
        onResult = { success ->
            if (success) {
                viewModel.onCameraImageCaptured(context)
            }
        }
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        AutomotiveColors.DarkGray,
                        AutomotiveColors.MediumGray
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            EngineFormHeader()
            Spacer(modifier = Modifier.height(24.dp))

            EngineImageSection(
                imageBitmap = viewModel.imageBitmap,
                onGalleryClick = { galleryLauncher.launch("image/*") },
                onCameraClick = {
                    when (cameraPermissionState.status) {
                        PermissionStatus.Granted -> {
                            cameraLauncher.launch(viewModel.tempCameraUri)
                        }
                        is PermissionStatus.Denied -> {
                            if ((cameraPermissionState.status as PermissionStatus.Denied).shouldShowRationale) {
                                viewModel.showRationaleDialog = true
                            } else {
                                cameraPermissionState.launchPermissionRequest()
                            }
                        }
                    }
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            EngineSpecsForm(viewModel = viewModel)

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { /* Handle form submission */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .shadow(8.dp, shape = RoundedCornerShape(12.dp)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AutomotiveColors.AccentRed
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Save,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Save Engine Specifications",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = AutomotiveColors.White
                    )
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }

    if (viewModel.showRationaleDialog) {
        AlertDialog(
            onDismissRequest = { viewModel.showRationaleDialog = false },
            title = {
                Text(
                    text = "Camera Permission Needed",
                    color = AutomotiveColors.White
                )
            },
            text = {
                Text(
                    text = "This app needs camera access to take photos of engines",
                    color = AutomotiveColors.TextSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        cameraPermissionState.launchPermissionRequest()
                        viewModel.showRationaleDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AutomotiveColors.AccentRed
                    )
                ) {
                    Text(
                        text = "OK",
                        color = AutomotiveColors.White
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { viewModel.showRationaleDialog = false }
                ) {
                    Text(
                        text = "Cancel",
                        color = AutomotiveColors.TextSecondary
                    )
                }
            },
            containerColor = AutomotiveColors.MediumGray
        )
    }
}
