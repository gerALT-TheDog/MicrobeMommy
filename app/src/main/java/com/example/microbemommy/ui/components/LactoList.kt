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
import com.example.microbemommy.data.LactoDao
import com.example.microbemommy.data.LactoEntity
import com.example.microbemommy.model.LactoData
import com.example.microbemommy.model.toLactoData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun LactoList(
    lactoFerments: List<LactoEntity>,
    lactoDao: LactoDao,
    scope: CoroutineScope,
    emptyMessage: String,
    onEditLacto: (LactoData) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (lactoFerments.isEmpty()) {
            Text(
                text = emptyMessage,
                modifier = Modifier.padding(top = 32.dp),
                color = Color.Gray,
                fontSize = 16.sp
            )
        } else {
            lactoFerments.forEach { lactoEntity ->
                val lactoData = lactoEntity.toLactoData()
                LactoCard(
                    data = lactoData,
                    onDelete = {
                        scope.launch {
                            lactoDao.deleteLacto(lactoEntity)
                        }
                    },
                    onEdit = {
                        onEditLacto(lactoData)
                    },
                    onToggleActive = {
                        scope.launch {
                            lactoDao.updateLacto(
                                lactoEntity.copy(active = !lactoEntity.active)
                            )
                        }
                    }
                )
            }
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}