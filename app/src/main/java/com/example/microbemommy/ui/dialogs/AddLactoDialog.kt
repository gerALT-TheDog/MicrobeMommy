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
import com.example.microbemommy.model.LactoData
import com.example.microbemommy.model.LactoMethod
import com.example.microbemommy.ui.components.SaltPercentageSlider
import com.example.microbemommy.util.calculateLactoEndDate

@Composable
fun AddLactoDialog(
    onDismiss: () -> Unit,
    onAdd: (LactoData) -> Unit,
    defaultDate: String
) {
    var name by remember { mutableStateOf("") }
    var substance by remember { mutableStateOf("") }
    var lactoMethod by remember { mutableStateOf(LactoMethod.DRY) }
    var weightText by remember { mutableStateOf("") }
    var saltPercentage by remember { mutableStateOf(0.02f) }
    var endDate by remember { mutableStateOf(calculateLactoEndDate(defaultDate)) }

    val focusRequester = remember { FocusRequester() }
    val weight = weightText.toFloatOrNull() ?: 0f

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("New Lacto Ferment") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.verticalScroll(rememberScrollState())
            ) {

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Ferment Name") },
                    modifier = Modifier.focusRequester(focusRequester)
                )

                OutlinedTextField(
                    value = substance,
                    onValueChange = { substance = it },
                    label = { Text("Substance (e.g., Cabbage, Carrots)") }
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
                            Column {
                                Text(text = method.displayName)
                                Text(
                                    text = when (method) {
                                        LactoMethod.DRY -> "Salt based on vegetable weight"
                                        LactoMethod.WET -> "Salt based on water/brine weight"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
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
                    },
                    supportingText = {
                        Text(
                            when (lactoMethod) {
                                LactoMethod.DRY -> "Weight of vegetables to ferment"
                                LactoMethod.WET -> "Weight of water for brine"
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
                    value = endDate,
                    onValueChange = { endDate = it },
                    label = { Text("End Date (MM/DD/YY)") },
                    supportingText = { Text("Auto-set to 7 days from start") }
                )
            }
        },
        confirmButton = {
            TextButton(
                enabled = name.isNotBlank() && weight > 0,
                onClick = {
                    onAdd(
                        LactoData(
                            fermentName = name,
                            lactoMethod = lactoMethod,
                            substance = substance,
                            weight = weight,
                            saltPercentage = saltPercentage,
                            stage = "Fermenting",
                            startDate = defaultDate,
                            endDate = endDate,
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