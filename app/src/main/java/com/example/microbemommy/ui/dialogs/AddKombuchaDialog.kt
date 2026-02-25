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
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.microbemommy.model.KombuchaData
import com.example.microbemommy.model.TeaType
import com.example.microbemommy.model.calculateSugarForLiters
import com.example.microbemommy.model.calculateTeaForLiters
import com.example.microbemommy.util.calculateKombuchaPrimaryEndDate

@Composable
fun AddKombuchaDialog(
    onDismiss: () -> Unit,
    onAdd: (KombuchaData) -> Unit,
    defaultDate: String
) {
    var name by remember { mutableStateOf("") }
    var litersText by remember { mutableStateOf("3.78") }  // ~1 gallon
    var teaType by remember { mutableStateOf(TeaType.BLACK) }
    var sugarText by remember { mutableStateOf("227") }
    var teaText by remember { mutableStateOf("17") }
    var scobyText by remember { mutableStateOf("0.5") }
    var primaryDays by remember { mutableStateOf(10f) }
    var endDate by remember { mutableStateOf(calculateKombuchaPrimaryEndDate(defaultDate, 10)) }
    var notes by remember { mutableStateOf("") }

    val focusRequester = remember { FocusRequester() }

    val liters = litersText.toFloatOrNull() ?: 3.78f
    val sugar = sugarText.toFloatOrNull() ?: 227f
    val tea = teaText.toFloatOrNull() ?: 17f
    val scoby = scobyText.toFloatOrNull() ?: 0.5f

    // Update sugar and tea when liters change
    LaunchedEffect(litersText) {
        val lit = litersText.toFloatOrNull() ?: 3.78f
        sugarText = calculateSugarForLiters(lit).toInt().toString()
        teaText = calculateTeaForLiters(lit).toInt().toString()
    }

    // Update end date when days change
    LaunchedEffect(primaryDays) {
        endDate = calculateKombuchaPrimaryEndDate(defaultDate, primaryDays.toInt())
    }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("New Kombucha") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.verticalScroll(rememberScrollState())
            ) {

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Batch Name") },
                    modifier = Modifier.focusRequester(focusRequester)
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
                    label = { Text("Batch Size (liters)") },
                    supportingText = { Text("~3.78L = 1 gallon. Sugar and tea will auto-adjust.") }
                )

                OutlinedTextField(
                    value = sugarText,
                    onValueChange = { sugarText = it.filter { char -> char.isDigit() || char == '.' } },
                    label = { Text("Sugar (grams)") },
                    supportingText = { Text("Default: ~60g per liter") }
                )

                OutlinedTextField(
                    value = teaText,
                    onValueChange = { teaText = it.filter { char -> char.isDigit() || char == '.' } },
                    label = { Text("Tea (grams)") },
                    supportingText = { Text("Default: 4-5g per liter") }
                )

                OutlinedTextField(
                    value = scobyText,
                    onValueChange = { scobyText = it.filter { char -> char.isDigit() || char == '.' } },
                    label = { Text("SCOBY Starter (liters)") },
                    supportingText = { Text("Default: 0.5L") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Primary fermentation days slider
                Text(text = "Primary Fermentation: ${primaryDays.toInt()} days")
                Slider(
                    value = primaryDays,
                    onValueChange = { primaryDays = it },
                    valueRange = 7f..14f,
                    steps = 6,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "7 days", style = MaterialTheme.typography.bodySmall)
                    Text(text = "14 days", style = MaterialTheme.typography.bodySmall)
                }

                OutlinedTextField(
                    value = endDate,
                    onValueChange = { endDate = it },
                    label = { Text("Primary End Date (MM/DD/YY)") }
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
                enabled = name.isNotBlank() && liters > 0,
                onClick = {
                    onAdd(
                        KombuchaData(
                            fermentName = name,
                            liters = liters,
                            teaType = teaType,
                            sugarGrams = sugar,
                            teaGrams = tea,
                            scobyLiters = scoby,
                            primaryStartDate = defaultDate,
                            primaryEndDate = endDate,
                            inSecondary = false,
                            notes = notes,
                            active = true
                        )
                    )
                }
            ) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}