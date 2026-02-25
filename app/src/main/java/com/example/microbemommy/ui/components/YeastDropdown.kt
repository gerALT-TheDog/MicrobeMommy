package com.example.microbemommy.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

enum class YeastType(val displayName: String) {
    PREMIER_BLANC("Red Star Premier Blanc"),
    PREMIER_ROUGE("Red Star Premier Rouge"),
    COTE_DES_BLANCS("Red Star Côte des Blancs"),
    PASTEUR_CHAMPAGNE("Red Star Pasteur Champagne"),
    MONTRACHET("Red Star Montrachet")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun YeastDropdown(
    selectedYeast: String,
    onYeastSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Yeast"
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = modifier
    ) {
        OutlinedTextField(
            value = selectedYeast,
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
            YeastType.values().forEach { yeast ->
                DropdownMenuItem(
                    text = { Text(yeast.displayName) },
                    onClick = {
                        onYeastSelected(yeast.displayName)
                        expanded = false
                    },
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                )
            }
        }
    }
}