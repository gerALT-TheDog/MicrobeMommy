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
import com.example.microbemommy.model.LactoData
import com.example.microbemommy.model.LactoMethod
import com.example.microbemommy.util.calculateSaltWeight
import com.example.microbemommy.util.formatSaltPercentage
import com.example.microbemommy.util.formatWeight

@Composable
fun LactoCard(
    data: LactoData,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
    onToggleActive: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val saltWeight = calculateSaltWeight(data.weight, data.saltPercentage)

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
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer,
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text = data.lactoMethod.displayName,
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
                    Text("Substance: ${data.substance}")
                    Text(
                        when (data.lactoMethod) {
                            LactoMethod.DRY -> "Veg Weight: ${formatWeight(data.weight)}"
                            LactoMethod.WET -> "Water Weight: ${formatWeight(data.weight)}"
                        }
                    )
                    Text("Start: ${data.startDate}")
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text("Salt: ${formatSaltPercentage(data.saltPercentage)}")
                    Text("Stage: ${data.stage}")
                    Text("End: ${data.endDate}")
                }
            }

            // Salt weight row
            Text(
                text = "Salt needed: ${formatWeight(saltWeight)}",
                modifier = Modifier.padding(start = 8.dp, bottom = 8.dp),
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}