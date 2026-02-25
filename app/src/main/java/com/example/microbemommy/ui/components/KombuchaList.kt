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
import com.example.microbemommy.data.KombuchaDao
import com.example.microbemommy.data.KombuchaEntity
import com.example.microbemommy.model.KombuchaData
import com.example.microbemommy.model.toKombuchaData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Composable
fun KombuchaList(
    kombuchaFerments: List<KombuchaEntity>,
    kombuchaDao: KombuchaDao,
    scope: CoroutineScope,
    emptyMessage: String,
    onEditKombucha: (KombuchaData) -> Unit,
    onBottleKombucha: (KombuchaData) -> Unit
) {
    val dateFormat = DateTimeFormatter.ofPattern("MM/dd/yy")
    val today = LocalDateTime.now().format(dateFormat)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (kombuchaFerments.isEmpty()) {
            Text(
                text = emptyMessage,
                modifier = Modifier.padding(top = 32.dp),
                color = Color.Gray,
                fontSize = 16.sp
            )
        } else {
            kombuchaFerments.forEach { kombuchaEntity ->
                val kombuchaData = kombuchaEntity.toKombuchaData()
                KombuchaCard(
                    data = kombuchaData,
                    onDelete = {
                        scope.launch {
                            kombuchaDao.deleteKombucha(kombuchaEntity)
                        }
                    },
                    onEdit = {
                        onEditKombucha(kombuchaData)
                    },
                    onToggleActive = {
                        scope.launch {
                            kombuchaDao.updateKombucha(
                                kombuchaEntity.copy(active = !kombuchaEntity.active)
                            )
                        }
                    },
                    onMoveToSecondary = {
                        scope.launch {
                            kombuchaDao.updateKombucha(
                                kombuchaEntity.copy(
                                    inSecondary = true,
                                    secondaryStartDate = today
                                )
                            )
                        }
                    },
                    onBottle = {
                        onBottleKombucha(kombuchaData)
                    }
                )
            }
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}