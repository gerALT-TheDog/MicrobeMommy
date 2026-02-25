package com.example.microbemommy.model

import com.example.microbemommy.data.KombuchaEntity
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

enum class TeaType(val displayName: String) {
    BLACK("Black Tea"),
    GREEN("Green Tea")
}

data class KombuchaData(
    val id: Int = 0,
    val fermentName: String = "",

    val liters: Float = 3.78f,

    val teaType: TeaType = TeaType.BLACK,

    val sugarGrams: Float = 225f,
    val teaGrams: Float = 17f,
    val scobyLiters: Float = 0.5f,
    val primaryStartDate: String = "",
    val primaryEndDate: String = "",

    val inSecondary: Boolean = false,
    val secondaryStartDate: String = "",

    val notes: String = "",
    val active: Boolean = true
)

fun KombuchaData.daysInSecondary(): Long {
    if (!inSecondary || secondaryStartDate.isEmpty()) return 0

    return try {
        val formatter = DateTimeFormatter.ofPattern("MM/dd/yy")
        val start = LocalDate.parse(secondaryStartDate, formatter)
        val today = LocalDate.now()
        ChronoUnit.DAYS.between(start, today)
    } catch (e: Exception) {
        0
    }
}

fun calculateSugarForLiters(liters: Float): Float {
    return 56.25f * liters
}

fun calculateTeaForLiters(liters: Float): Float {
    return 4.5f * liters
}

// Extension functions to convert between Entity and UI model
fun KombuchaEntity.toKombuchaData() = KombuchaData(
    id = id,
    fermentName = fermentName,
    liters = liters,
    teaType = try { TeaType.valueOf(teaType) } catch (e: Exception) { TeaType.BLACK },
    sugarGrams = sugarGrams,
    teaGrams = teaGrams,
    scobyLiters = scobyLiters,
    primaryStartDate = primaryStartDate,
    primaryEndDate = primaryEndDate,
    inSecondary = inSecondary,
    secondaryStartDate = secondaryStartDate,
    notes = notes,
    active = active
)

fun KombuchaData.toEntity() = KombuchaEntity(
    id = id,
    fermentName = fermentName,
    liters = liters,
    teaType = teaType.name,
    sugarGrams = sugarGrams,
    teaGrams = teaGrams,
    scobyLiters = scobyLiters,
    primaryStartDate = primaryStartDate,
    primaryEndDate = primaryEndDate,
    inSecondary = inSecondary,
    secondaryStartDate = secondaryStartDate,
    notes = notes,
    active = active
)