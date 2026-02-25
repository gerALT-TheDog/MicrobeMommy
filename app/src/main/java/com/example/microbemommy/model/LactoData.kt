package com.example.microbemommy.model

import com.example.microbemommy.data.LactoEntity

enum class LactoMethod(val displayName: String) {
    DRY("Dry"),
    WET("Wet")
}

data class LactoData(
    val id: Int = 0,
    val fermentName: String = "",
    val lactoMethod: LactoMethod = LactoMethod.DRY,
    val substance: String = "",
    val weight: Float = 0f,
    val saltPercentage: Float = 0.02f,
    val stage: String = "",
    val startDate: String = "",
    val endDate: String = "",
    val active: Boolean = true
)

fun LactoEntity.toLactoData() = LactoData(
    id = id,
    fermentName = fermentName,
    lactoMethod = try { LactoMethod.valueOf(lactoMethod) } catch (e: Exception) { LactoMethod.DRY },
    substance = substance,
    weight = weight,
    saltPercentage = saltPercentage,
    stage = stage,
    startDate = startDate,
    endDate = endDate,
    active = active
)

fun LactoData.toEntity() = LactoEntity(
    id = id,
    fermentName = fermentName,
    lactoMethod = lactoMethod.name,
    substance = substance,
    weight = weight,
    saltPercentage = saltPercentage,
    stage = stage,
    startDate = startDate,
    endDate = endDate,
    active = active
)