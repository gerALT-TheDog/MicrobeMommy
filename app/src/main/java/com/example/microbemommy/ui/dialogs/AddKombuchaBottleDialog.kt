package com.example.microbemommy.ui.dialogs

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.unit.dp
import com.example.microbemommy.model.KombuchaBottleData
import com.example.microbemommy.model.KombuchaData
import com.example.microbemommy.util.commonBottleSizes

@Composable
fun AddKombuchaBottleDialog(
    motherKombucha: KombuchaData,
    onDismiss: () -> Unit,
    onAdd: (KombuchaBottleData) -> Unit,
    defaultDate: String
) {
    var bottleName by remember { mutableStateOf("") }
    var selectedSizeIndex by remember { mutableStateOf(2) }  // Default to 500ml
    var customVolume by remember { mutableStateOf("") }
    var useCustomVolume by remember { mutableStateOf(false) }
    var flavors by remember { mutableStateOf("") }
    var sugarText by remember { mutableStateOf("0") }
    var notes by remember { mutableStateOf("") }

    val focusRequester = remember { FocusRequester() }

    val volumeMl = if (useCustomVolume) {
        customVolume.toIntOrNull() ?: 500
    } else {
        commonBottleSizes[selectedSizeIndex].first
    }
    val addedSugar = sugarText.toFloatOrNull() ?: 0f

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("New Bottle") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.verticalScroll(rememberScrollState())
            ) {
                // Mother batch info
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = MaterialTheme.shapes.small,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "From: ${motherKombucha.fermentName}",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = "${motherKombucha.teaType.displayName}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                OutlinedTextField(
                    value = bottleName,
                    onValueChange = { bottleName = it },
                    label = { Text("Bottle Name") },
                    placeholder = { Text("e.g., Ginger Lemon #1") },
                    modifier = Modifier.focusRequester(focusRequester)
                )

                // Bottle size selection
                Text(
                    text = "Bottle Size",
                    style = MaterialTheme.typography.titleSmall
                )

                // Preset sizes
                Column {
                    commonBottleSizes.forEachIndexed { index, (_, label) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = !useCustomVolume && selectedSizeIndex == index,
                                onClick = {
                                    useCustomVolume = false
                                    selectedSizeIndex = index
                                }
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = label)
                        }
                    }

                    // Custom size option
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = useCustomVolume,
                            onClick = { useCustomVolume = true }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        OutlinedTextField(
                            value = customVolume,
                            onValueChange = {
                                customVolume = it.filter { char -> char.isDigit() }
                                if (customVolume.isNotEmpty()) {
                                    useCustomVolume = true
                                }
                            },
                            label = { Text("Custom (ml)") },
                            modifier = Modifier.weight(1f),
                            enabled = useCustomVolume
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = flavors,
                    onValueChange = { flavors = it },
                    label = { Text("Flavors / Fruit") },
                    placeholder = { Text("e.g., Ginger, Mango, Berries") }
                )

                OutlinedTextField(
                    value = sugarText,
                    onValueChange = { sugarText = it.filter { char -> char.isDigit() || char == '.' } },
                    label = { Text("Added Sugar (grams)") },
                    supportingText = { Text("For carbonation (optional)") }
                )

                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Notes (optional)") },
                    minLines = 2
                )
            }
        },
        confirmButton = {
            TextButton(
                enabled = bottleName.isNotBlank() && volumeMl > 0,
                onClick = {
                    onAdd(
                        KombuchaBottleData(
                            motherKombuchaId = motherKombucha.id,
                            motherBatchName = motherKombucha.fermentName,
                            teaType = motherKombucha.teaType,
                            bottleName = bottleName,
                            volumeMl = volumeMl,
                            flavors = flavors,
                            addedSugarGrams = addedSugar,
                            bottledDate = defaultDate,
                            notes = notes,
                            active = true
                        )
                    )
                }
            ) {
                Text("Add Bottle")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}