package com.example.microbemommy.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.microbemommy.data.FermentDao
import com.example.microbemommy.data.FermentEntity
import com.example.microbemommy.model.FermentData
import com.example.microbemommy.model.toFermentData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun FermentList(
    ferments: List<FermentEntity>,
    fermentDao: FermentDao,
    scope: CoroutineScope,
    emptyMessage: String,
    onEditFerment: (FermentData) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (ferments.isEmpty()) {
            Text(
                text = emptyMessage,
                modifier = Modifier.padding(top = 32.dp),
                color = Color.Gray,
                fontSize = 16.sp
            )
        } else {
            ferments.forEach { fermentEntity ->
                val fermentData = fermentEntity.toFermentData()
                FermentCard(
                    data = fermentData,
                    onDelete = {
                        scope.launch {
                            fermentDao.deleteFerment(fermentEntity)
                        }
                    },
                    onEdit = {
                        onEditFerment(fermentData)
                    },
                    onToggleActive = {
                        scope.launch {
                            fermentDao.updateFerment(
                                fermentEntity.copy(active = !fermentEntity.active)
                            )
                        }
                    }
                )
            }
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}