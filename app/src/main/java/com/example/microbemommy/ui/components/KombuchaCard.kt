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
import com.example.microbemommy.model.KombuchaData
import com.example.microbemommy.model.daysInSecondary
import com.example.microbemommy.util.formatGrams
import com.example.microbemommy.util.formatLiters

@Composable
fun KombuchaCard(
    data: KombuchaData,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
    onToggleActive: () -> Unit,
    onMoveToSecondary: () -> Unit,
    onBottle: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val daysIn2F = data.daysInSecondary()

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
                        text = data.fermentName,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    // Stage badge
                    Surface(
                        color = if (data.inSecondary)
                            MaterialTheme.colorScheme.tertiaryContainer
                        else
                            MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text = if (data.inSecondary) "2F" else "1F",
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
                    // Show "Move to 2F" if still in primary
                    if (!data.inSecondary) {
                        DropdownMenuItem(
                            text = { Text("Move to Secondary (2F)") },
                            onClick = {
                                expanded = false
                                onMoveToSecondary()
                            }
                        )
                    }
                    // Show "Bottle" if in secondary
                    if (data.inSecondary) {
                        DropdownMenuItem(
                            text = { Text("Bottle from this batch") },
                            onClick = {
                                expanded = false
                                onBottle()
                            }
                        )
                    }
                    DropdownMenuItem(
                        text = { Text(if (data.active) "Mark as Finished" else "Mark as Active") },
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

            // Info Rows
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Batch: ${formatLiters(data.liters)}")
                    Text("Sugar: ${formatGrams(data.sugarGrams)}")
                    Text("Tea: ${formatGrams(data.teaGrams)}")
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text("SCOBY: ${formatLiters(data.scobyLiters)}")
                    Text("Start: ${data.primaryStartDate}")
                    if (data.inSecondary) {
                        Text("2F Start: ${data.secondaryStartDate}")
                    } else {
                        Text("1F End: ${data.primaryEndDate}")
                    }
                }
            }

            // Secondary fermentation info (if in 2F)
            if (data.inSecondary) {
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 8.dp),
                    thickness = 1.dp,
                    color = Color.LightGray
                )

                Text(
                    text = "Days in 2F: $daysIn2F",
                    modifier = Modifier.padding(8.dp),
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.primary
                )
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