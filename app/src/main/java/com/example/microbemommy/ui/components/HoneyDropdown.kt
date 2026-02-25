package com.example.microbemommy.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

enum class HoneyType(val displayName: String) {
    CLOVER("Clover"),
    ORANGE_BLOSSOM("Orange Blossom"),
    WILDFLOWER("Wildflower"),
    EUCALYPTUS("Eucalyptus"),
    LEMON_BLOSSOM("Lemon Blossom")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HoneyDropdown(
    selectedHoney: String,
    onHoneySelected: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Honey Type"
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = modifier
    ) {
        OutlinedTextField(
            value = selectedHoney,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            HoneyType.values().forEach { honey ->
                DropdownMenuItem(
                    text = { Text(honey.displayName) },
                    onClick = {
                        onHoneySelected(honey.displayName)
                        expanded = false
                    },
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                )
            }
        }
    }
}