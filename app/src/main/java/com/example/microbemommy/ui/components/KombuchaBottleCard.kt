package com.example.microbemommy.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.microbemommy.model.KombuchaBottleData
import com.example.microbemommy.model.daysSinceBottled
import com.example.microbemommy.util.formatGrams
import com.example.microbemommy.util.formatMl

@Composable
fun KombuchaBottleCard(
    data: KombuchaBottleData,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
    onToggleActive: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val daysSinceBottled = data.daysSinceBottled()

    ElevatedCard(
        elevation = CardDefaults.cardElevation(12.dp),
        modifier = Modifier
            .padding(top = 10.dp)
            .fillMaxWidth(0.9f)
            .border(0.25.dp, Color.Gray, RoundedCornerShape(12.dp))
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {

            // Header Row
            Box(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(start = 8.dp, top = 6.dp, bottom = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = data.bottleName,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    // Volume badge
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text = formatMl(data.volumeMl),
                            fontSize = 10.sp,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    // Tea type badge
                    Surface(
                        color = if (data.teaType.name == "BLACK")
                            MaterialTheme.colorScheme.surfaceVariant
                        else
                            MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text = data.teaType.displayName,
                            fontSize = 10.sp,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }

                IconButton(
                    onClick = { expanded = true },
                    modifier = Modifier.align(Alignment.CenterEnd)
                ) {
                    Icon(Icons.Default.MoreVert, contentDescription = "More options")
                }

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text(if (data.active) "Mark as Consumed" else "Mark as Active") },
                        onClick = {
                            expanded = false
                            onToggleActive()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Edit") },
                        onClick = {
                            expanded = false
                            onEdit()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Delete") },
                        onClick = {
                            expanded = false
                            onDelete()
                        }
                    )
                }
            }

            HorizontalDivider(thickness = 2.dp)

            // Mother batch tag
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier
                    .padding(start = 8.dp, top = 8.dp)
                    .wrapContentWidth(),
                shape = RoundedCornerShape(4.dp)
            ) {
                Text(
                    text = "From: ${data.motherBatchName}",
                    fontSize = 11.sp,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Info Rows
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    if (data.flavors.isNotEmpty()) {
                        Text("Flavors: ${data.flavors}")
                    }
                    if (data.addedSugarGrams > 0) {
                        Text("Added Sugar: ${formatGrams(data.addedSugarGrams)}")
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text("Bottled: ${data.bottledDate}")
                    Text(
                        text = "Age: $daysSinceBottled days",
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // Notes (if any)
            if (data.notes.isNotEmpty()) {
                Text(
                    text = "Notes: ${data.notes}",
                    modifier = Modifier.padding(start = 8.dp, end = 8.dp, bottom = 8.dp),
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }
    }
}