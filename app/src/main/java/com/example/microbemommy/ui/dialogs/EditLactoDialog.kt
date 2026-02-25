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
import com.example.microbemommy.model.LactoData
import com.example.microbemommy.model.LactoMethod
import com.example.microbemommy.ui.components.SaltPercentageSlider

@Composable
fun EditLactoDialog(
    lacto: LactoData,
    onDismiss: () -> Unit,
    onSave: (LactoData) -> Unit
) {
    var name by remember { mutableStateOf(lacto.fermentName) }
    var substance by remember { mutableStateOf(lacto.substance) }
    var lactoMethod by remember { mutableStateOf(lacto.lactoMethod) }
    var weightText by remember { mutableStateOf(lacto.weight.toString()) }
    var saltPercentage by remember { mutableStateOf(lacto.saltPercentage) }
    var stage by remember { mutableStateOf(lacto.stage) }
    var startDate by remember { mutableStateOf(lacto.startDate) }
    var endDate by remember { mutableStateOf(lacto.endDate) }

    val weight = weightText.toFloatOrNull() ?: 0f

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Lacto Ferment") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.verticalScroll(rememberScrollState())
            ) {

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Ferment Name") }
                )

                OutlinedTextField(
                    value = substance,
                    onValueChange = { substance = it },
                    label = { Text("Substance") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Lacto Method Selection
                Text(
                    text = "Fermentation Method",
                    style = MaterialTheme.typography.titleSmall
                )

                Column(Modifier.selectableGroup()) {
                    LactoMethod.values().forEach { method ->
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .selectable(
                                    selected = (lactoMethod == method),
                                    onClick = { lactoMethod = method },
                                    role = Role.RadioButton
                                )
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = (lactoMethod == method),
                                onClick = null
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = method.displayName)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = weightText,
                    onValueChange = { weightText = it.filter { char -> char.isDigit() || char == '.' } },
                    label = {
                        Text(
                            when (lactoMethod) {
                                LactoMethod.DRY -> "Vegetable Weight (grams)"
                                LactoMethod.WET -> "Water Weight (grams)"
                            }
                        )
                    }
                )

                Spacer(modifier = Modifier.height(8.dp))

                SaltPercentageSlider(
                    saltPercentage = saltPercentage,
                    weight = weight,
                    onSaltPercentageChange = { saltPercentage = it }
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = stage,
                    onValueChange = { stage = it },
                    label = { Text("Stage") }
                )

                OutlinedTextField(
                    value = startDate,
                    onValueChange = { startDate = it },
                    label = { Text("Start Date (MM/DD/YY)") }
                )

                OutlinedTextField(
                    value = endDate,
                    onValueChange = { endDate = it },
                    label = { Text("End Date (MM/DD/YY)") }
                )
            }
        },
        confirmButton = {
            TextButton(
                enabled = name.isNotBlank() && weight > 0,
                onClick = {
                    onSave(
                        lacto.copy(
                            fermentName = name,
                            substance = substance,
                            lactoMethod = lactoMethod,
                            weight = weight,
                            saltPercentage = saltPercentage,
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