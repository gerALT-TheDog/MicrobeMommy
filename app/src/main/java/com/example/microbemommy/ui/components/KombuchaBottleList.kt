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
import com.example.microbemommy.data.KombuchaBottleDao
import com.example.microbemommy.data.KombuchaBottleEntity
import com.example.microbemommy.model.KombuchaBottleData
import com.example.microbemommy.model.toKombuchaBottleData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun KombuchaBottleList(
    bottles: List<KombuchaBottleEntity>,
    bottleDao: KombuchaBottleDao,
    scope: CoroutineScope,
    emptyMessage: String,
    onEditBottle: (KombuchaBottleData) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (bottles.isEmpty()) {
            Text(
                text = emptyMessage,
                modifier = Modifier.padding(top = 32.dp),
                color = Color.Gray,
                fontSize = 16.sp
            )
        } else {
            bottles.forEach { bottleEntity ->
                val bottleData = bottleEntity.toKombuchaBottleData()
                KombuchaBottleCard(
                    data = bottleData,
                    onDelete = {
                        scope.launch {
                            bottleDao.deleteBottle(bottleEntity)
                        }
                    },
                    onEdit = {
                        onEditBottle(bottleData)
                    },
                    onToggleActive = {
                        scope.launch {
                            bottleDao.updateBottle(
                                bottleEntity.copy(active = !bottleEntity.active)
                            )
                        }
                    }
                )
            }
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}