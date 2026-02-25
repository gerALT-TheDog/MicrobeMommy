package com.example.microbemommy.ui.dialogs

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.microbemommy.model.KombuchaData
import com.example.microbemommy.model.TeaType

@Composable
fun EditKombuchaDialog(
    kombucha: KombuchaData,
    onDismiss: () -> Unit,
    onSave: (KombuchaData) -> Unit
) {
    var name by remember { mutableStateOf(kombucha.fermentName) }
    var litersText by remember { mutableStateOf(kombucha.liters.toString()) }
    var teaType by remember { mutableStateOf(kombucha.teaType) }
    var sugarText by remember { mutableStateOf(kombucha.sugarGrams.toString()) }
    var teaText by remember { mutableStateOf(kombucha.teaGrams.toString()) }
    var scobyText by remember { mutableStateOf(kombucha.scobyLiters.toString()) }
    var primaryStartDate by remember { mutableStateOf(kombucha.primaryStartDate) }
    var primaryEndDate by remember { mutableStateOf(kombucha.primaryEndDate) }
    var inSecondary by remember { mutableStateOf(kombucha.inSecondary) }
    var secondaryStartDate by remember { mutableStateOf(kombucha.secondaryStartDate) }
    var notes by remember { mutableStateOf(kombucha.notes) }

    val liters = litersText.toFloatOrNull() ?: 3.78f
    val sugar = sugarText.toFloatOrNull() ?: 227f
    val tea = teaText.toFloatOrNull() ?: 17f
    val scoby = scobyText.toFloatOrNull() ?: 0.5f

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Kombucha") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.verticalScroll(rememberScrollState())
            ) {

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Batch Name") }
                )

                // Tea Type Selection
                Text(
                    text = "Tea Type",
                    style = MaterialTheme.typography.titleSmall
                )

                Column(Modifier.selectableGroup()) {
                    TeaType.values().forEach { type ->
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .selectable(
                                    selected = (teaType == type),
                                    onClick = { teaType = type },
                                    role = Role.RadioButton
                                )
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = (teaType == type),
                                onClick = null
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = type.displayName)
                        }
                    }
                }

                OutlinedTextField(
                    value = litersText,
                    onValueChange = { litersText = it.filter { char -> char.isDigit() || char == '.' } },
                    label = { Text("Batch Size (liters)") }
                )

                OutlinedTextField(
                    value = sugarText,
                    onValueChange = { sugarText = it.filter { char -> char.isDigit() || char == '.' } },
                    label = { Text("Sugar (grams)") }
                )

                OutlinedTextField(
                    value = teaText,
                    onValueChange = { teaText = it.filter { char -> char.isDigit() || char == '.' } },
                    label = { Text("Tea (grams)") }
                )

                OutlinedTextField(
                    value = scobyText,
                    onValueChange = { scobyText = it.filter { char -> char.isDigit() || char == '.' } },
                    label = { Text("SCOBY Starter (liters)") }
                )

                OutlinedTextField(
                    value = primaryStartDate,
                    onValueChange = { primaryStartDate = it },
                    label = { Text("Primary Start Date") }
                )

                OutlinedTextField(
                    value = primaryEndDate,
                    onValueChange = { primaryEndDate = it },
                    label = { Text("Primary End Date") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Secondary fermentation section
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "In Secondary (2F)",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Switch(
                        checked = inSecondary,
                        onCheckedChange = { inSecondary = it }
                    )
                }

                if (inSecondary) {
                    OutlinedTextField(
                        value = secondaryStartDate,
                        onValueChange = { secondaryStartDate = it },
                        label = { Text("2F Start Date") }
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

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
                enabled = name.isNotBlank() && liters > 0,
                onClick = {
                    onSave(
                        kombucha.copy(
                            fermentName = name,
                            liters = liters,
                            teaType = teaType,
                            sugarGrams = sugar,
                            teaGrams = tea,
                            scobyLiters = scoby,
                            primaryStartDate = primaryStartDate,
                            primaryEndDate = primaryEndDate,
                            inSecondary = inSecondary,
                            secondaryStartDate = secondaryStartDate,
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