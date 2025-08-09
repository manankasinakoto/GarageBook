package com.example.garagebook.ui.engine.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.garagebook.ui.engine.models.EngineFormViewModel
import com.example.garagebook.ui.theme.AutomotiveColors
import kotlin.math.roundToInt
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EngineSpecsForm(
    viewModel: EngineFormViewModel,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(6.dp, shape = RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(
            containerColor = AutomotiveColors.LightGray
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(20.dp)
//                .verticalScroll(rememberScrollState())
        ) {
            // Section Title
            Text(
                text = "Technical Specifications",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = AutomotiveColors.White
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Engine Name with Displacement
            EngineNameWithDisplacement(
                engineName = viewModel.engineName,
                onEngineNameChange = { viewModel.engineName = it },
                displacement = viewModel.displacement
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Engine Configuration Section
            Text(
                text = "Engine Configuration",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Medium,
                    color = AutomotiveColors.Gold
                )
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Production Year and Cylinder Config
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StyledTextField(
                    value = viewModel.productionYear,
                    onValueChange = { viewModel.productionYear = it },
                    label = "Production Year",
                    keyboardType = KeyboardType.Number,
                    modifier = Modifier.weight(1f)
                )

                DropdownTextField(
                    value = viewModel.cylinderConfig,
                    onValueChange = { viewModel.cylinderConfig = it },
                    label = "Cylinder Config",
                    items = listOf("Inline", "V", "Boxer", "W", "Radial", "Rotary"),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Fuel and Induction Type
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                DropdownTextField(
                    value = viewModel.fuelType,
                    onValueChange = { viewModel.fuelType = it },
                    label = "Fuel Type",
                    items = listOf("Gasoline", "Diesel", "Ethanol", "Hybrid", "Electric", "Other"),
                    modifier = Modifier.weight(1f)
                )

                DropdownTextField(
                    value = viewModel.induction,
                    onValueChange = { viewModel.induction = it },
                    label = "Induction Type",
                    items = listOf(
                        "Naturally Aspirated",
                        "Turbocharged",
                        "Twin-Turbo",
                        "Supercharged",
                        "Twin-Charged"
                    ),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Engine Measurements Section
            Text(
                text = "Engine Measurements",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Medium,
                    color = AutomotiveColors.Gold
                )
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Bore and Stroke
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StyledTextField(
                    value = viewModel.bore,
                    onValueChange = { viewModel.bore = it },
                    label = "Bore (mm)",
                    keyboardType = KeyboardType.Number,
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Straighten,
                            contentDescription = null
                        )
                    },
                    modifier = Modifier.weight(1f)
                )

                StyledTextField(
                    value = viewModel.stroke,
                    onValueChange = { viewModel.stroke = it },
                    label = "Stroke (mm)",
                    keyboardType = KeyboardType.Number,
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Straighten,
                            contentDescription = null
                        )
                    },
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Compression Ratio and Cylinders
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StyledTextField(
                    value = viewModel.compressionRatio,
                    onValueChange = { viewModel.compressionRatio = it },
                    label = "Compression Ratio",
                    keyboardType = KeyboardType.Number,
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Tune,
                            contentDescription = null
                        )
                    },
                    modifier = Modifier.weight(1f)
                )

                StyledTextField(
                    value = viewModel.cylinders,
                    onValueChange = { viewModel.cylinders = it },
                    label = "Cylinders",
                    keyboardType = KeyboardType.Number,
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Numbers,
                            contentDescription = null
                        )
                    },
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun EngineNameWithDisplacement(
    engineName: String,
    onEngineNameChange: (String) -> Unit,
    displacement: Double,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        StyledTextField(
            value = engineName,
            onValueChange = onEngineNameChange,
            label = "Engine Name",
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Build,
                    contentDescription = null
                )
            },
            modifier = Modifier.weight(1f)
        )

        Text(
            text = if (displacement > 0) "Displacement: ${displacement.roundToInt()} cc" else "",
            style = MaterialTheme.typography.bodyMedium.copy(
                color = AutomotiveColors.Gold
            )
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun StyledTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text,
    leadingIcon: @Composable (() -> Unit)? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, color = AutomotiveColors.TextSecondary) },
        leadingIcon = leadingIcon,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        modifier = modifier.fillMaxWidth(),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = AutomotiveColors.White,
            unfocusedTextColor = AutomotiveColors.Chrome,
            focusedBorderColor = AutomotiveColors.AccentRed,
            unfocusedBorderColor = AutomotiveColors.Chrome.copy(alpha = 0.5f),
            cursorColor = AutomotiveColors.AccentRed,
            focusedLabelColor = AutomotiveColors.AccentRed,
            unfocusedLabelColor = AutomotiveColors.TextSecondary
        ),
        shape = RoundedCornerShape(8.dp)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DropdownTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    items: List<String>,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = {},
            label = { Text(label, color = AutomotiveColors.TextSecondary) },
            readOnly = true,
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = AutomotiveColors.White,
                unfocusedTextColor = AutomotiveColors.Chrome,
                focusedBorderColor = AutomotiveColors.AccentRed,
                unfocusedBorderColor = AutomotiveColors.Chrome.copy(alpha = 0.5f),
                cursorColor = AutomotiveColors.AccentRed,
                focusedLabelColor = AutomotiveColors.AccentRed,
                unfocusedLabelColor = AutomotiveColors.TextSecondary
            ),
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(),
            shape = RoundedCornerShape(8.dp)
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.background(AutomotiveColors.MediumGray)
        ) {
            items.forEach { item ->
                DropdownMenuItem(
                    text = {
                        Text(
                            item,
                            color = AutomotiveColors.White
                        )
                    },
                    onClick = {
                        onValueChange(item)
                        expanded = false
                    }
                )
            }
        }
    }
}