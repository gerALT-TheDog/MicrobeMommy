package com.example.microbemommy.ui.dialogs

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.microbemommy.model.KombuchaBottleData
import com.example.microbemommy.util.commonBottleSizes

@Composable
fun EditKombuchaBottleDialog(
    bottle: KombuchaBottleData,
    onDismiss: () -> Unit,
    onSave: (KombuchaBottleData) -> Unit
) {
    var bottleName by remember { mutableStateOf(bottle.bottleName) }
    var volumeText by remember { mutableStateOf(bottle.volumeMl.toString()) }
    var flavors by remember { mutableStateOf(bottle.flavors) }
    var sugarText by remember { mutableStateOf(bottle.addedSugarGrams.toString()) }
    var bottledDate by remember { mutableStateOf(bottle.bottledDate) }
    var notes by remember { mutableStateOf(bottle.notes) }

    val volumeMl = volumeText.toIntOrNull() ?: 500
    val addedSugar = sugarText.toFloatOrNull() ?: 0f

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Bottle") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.verticalScroll(rememberScrollState())
            ) {
                // Mother batch info (read-only)
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = MaterialTheme.shapes.small,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "From: ${bottle.motherBatchName}",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = bottle.teaType.displayName,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                OutlinedTextField(
                    value = bottleName,
                    onValueChange = { bottleName = it },
                    label = { Text("Bottle Name") }
                )

                OutlinedTextField(
                    value = volumeText,
                    onValueChange = { volumeText = it.filter { char -> char.isDigit() } },
                    label = { Text("Volume (ml)") },
                    supportingText = {
                        Text("Common sizes: ${commonBottleSizes.joinToString { "${it.first}ml" }}")
                    }
                )

                OutlinedTextField(
                    value = flavors,
                    onValueChange = { flavors = it },
                    label = { Text("Flavors / Fruit") }
                )

                OutlinedTextField(
                    value = sugarText,
                    onValueChange = { sugarText = it.filter { char -> char.isDigit() || char == '.' } },
                    label = { Text("Added Sugar (grams)") }
                )

                OutlinedTextField(
                    value = bottledDate,
                    onValueChange = { bottledDate = it },
                    label = { Text("Bottled Date") }
                )

                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Notes") },
                    minLines = 2
                )
            }
        },
        confirmButton = {
            TextButton(
                enabled = bottleName.isNotBlank() && volumeMl > 0,
                onClick = {
                    onSave(
                        bottle.copy(
                            bottleName = bottleName,
                            volumeMl = volumeMl,
                            flavors = flavors,
                            addedSugarGrams = addedSugar,
                            bottledDate = bottledDate,
                            notes = notes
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