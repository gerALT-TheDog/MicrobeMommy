package com.example.microbemommy.model

import com.example.microbemommy.data.KombuchaBottleEntity
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

data class KombuchaBottleData(
    val id: Int = 0,

    // Link to mother kombucha
    val motherKombuchaId: Int = 0,
    val motherBatchName: String = "",
    val teaType: TeaType = TeaType.BLACK,

    // Bottle info
    val bottleName: String = "",
    val volumeMl: Int = 500,         // Default 500ml bottle

    // Flavoring
    val flavors: String = "",
    val addedSugarGrams: Float = 0f,

    // Dates
    val bottledDate: String = "",

    val notes: String = "",
    val active: Boolean = true
)

// Calculate days since bottled
fun KombuchaBottleData.daysSinceBottled(): Long {
    if (bottledDate.isEmpty()) return 0

    return try {
        val formatter = DateTimeFormatter.ofPattern("MM/dd/yy")
        val start = LocalDate.parse(bottledDate, formatter)
        val today = LocalDate.now()
        ChronoUnit.DAYS.between(start, today)
    } catch (e: Exception) {
        0
    }
}

// Extension functions to convert between Entity and UI model
fun KombuchaBottleEntity.toKombuchaBottleData() = KombuchaBottleData(
    id = id,
    motherKombuchaId = motherKombuchaId,
    motherBatchName = motherBatchName,
    teaType = try { TeaType.valueOf(teaType) } catch (e: Exception) { TeaType.BLACK },
    bottleName = bottleName,
    volumeMl = volumeMl,
    flavors = flavors,
    addedSugarGrams = addedSugarGrams,
    bottledDate = bottledDate,
    notes = notes,
    active = active
)

fun KombuchaBottleData.toEntity() = KombuchaBottleEntity(
    id = id,
    motherKombuchaId = motherKombuchaId,
    motherBatchName = motherBatchName,
    teaType = teaType.name,
    bottleName = bottleName,
    volumeMl = volumeMl,
    flavors = flavors,
    addedSugarGrams = addedSugarGrams,
    bottledDate = bottledDate,
    notes = notes,
    active = active
)