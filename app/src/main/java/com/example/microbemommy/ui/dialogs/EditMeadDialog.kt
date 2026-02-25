package com.example.microbemommy.ui.dialogs

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.microbemommy.model.FermentData
import com.example.microbemommy.model.MeadStage
import com.example.microbemommy.ui.components.HoneyDropdown
import com.example.microbemommy.ui.components.SpecificGravitySlider
import com.example.microbemommy.ui.components.StageDropdown
import com.example.microbemommy.ui.components.YeastDropdown

@Composable
fun EditMeadDialog(
    ferment: FermentData,
    onDismiss: () -> Unit,
    onSave: (FermentData) -> Unit
) {
    var name by remember { mutableStateOf(ferment.fermentName) }
    var honey by remember { mutableStateOf(ferment.honeyType) }
    var yeast by remember { mutableStateOf(ferment.yeast) }
    var gravity by remember { mutableStateOf(ferment.originalGravity) }
    var stage by remember { mutableStateOf(ferment.stage) }
    var startDate by remember { mutableStateOf(ferment.startDate) }
    var endDate by remember { mutableStateOf(ferment.endDate) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Mead") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.verticalScroll(rememberScrollState())
            ) {

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Ferment Name") },
                    modifier = Modifier.fillMaxWidth()
                )

                HoneyDropdown(
                    selectedHoney = honey,
                    onHoneySelected = { honey = it }
                )

                YeastDropdown(
                    selectedYeast = yeast,
                    onYeastSelected = { yeast = it }
                )

                Spacer(modifier = Modifier.height(8.dp))

                SpecificGravitySlider(
                    gravity = gravity,
                    onGravityChange = { gravity = it }
                )

                Spacer(modifier = Modifier.height(8.dp))

                StageDropdown(
                    selectedStage = stage,
                    onStageSelected = { stage = it }
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = startDate,
                    onValueChange = { startDate = it },
                    label = { Text("Start Date (MM/DD/YY)") },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = endDate,
                    onValueChange = { endDate = it },
                    label = { Text("End Date (MM/DD/YY)") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(
                enabled = name.isNotBlank(),
                onClick = {
                    onSave(
                        ferment.copy(
                            fermentName = name,
                            honeyType = honey,
                            yeast = yeast,
                            originalGravity = gravity,
                            stage = stage,
                            startDate = startDate,
                            endDate = endDate
                        )
                    )
                }
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}