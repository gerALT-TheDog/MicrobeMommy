package com.example.microbemommy.ui.dialogs

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.unit.dp
import com.example.microbemommy.model.FermentData
import com.example.microbemommy.model.MeadStage
import com.example.microbemommy.ui.components.HoneyDropdown
import com.example.microbemommy.ui.components.HoneyType
import com.example.microbemommy.ui.components.SpecificGravitySlider
import com.example.microbemommy.ui.components.StageDropdown
import com.example.microbemommy.ui.components.YeastDropdown
import com.example.microbemommy.ui.components.YeastType
import com.example.microbemommy.util.calculateMeadEndDate

@Composable
fun AddMeadDialog(
    onDismiss: () -> Unit,
    onAdd: (FermentData) -> Unit,
    defaultDate: String
) {
    var name by remember { mutableStateOf("") }
    var honey by remember { mutableStateOf(HoneyType.CLOVER.displayName) }
    var yeast by remember { mutableStateOf(YeastType.PREMIER_BLANC.displayName) }
    var gravity by remember { mutableStateOf(1.000f) }
    var stage by remember { mutableStateOf(MeadStage.PRIMARY) }
    var endDate by remember { mutableStateOf(calculateMeadEndDate(defaultDate)) }

    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("New Mead") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.verticalScroll(rememberScrollState())
            ) {

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Ferment Name") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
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
                    value = endDate,
                    onValueChange = { endDate = it },
                    label = { Text("Stage End Date (MM/DD/YY)") },
                    supportingText = { Text("Auto-set to 60 days from start") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(
                enabled = name.isNotBlank(),
                onClick = {
                    onAdd(
                        FermentData(
                            fermentName = name,
                            honeyType = honey,
                            yeast = yeast,
                            originalGravity = gravity,
                            stage = stage,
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