package com.example.microbemommy.model

import com.example.microbemommy.data.FermentEntity

enum class MeadStage(val displayName: String) {
    PRIMARY("Primary"),
    SECONDARY("Secondary"),
    BULK_AGING("Bulk Aging"),
    CLARIFYING("Clarifying"),
    BOTTLED("Bottled")
}

data class FermentData(
    val id: Int = 0,
    val fermentName: String = "",
    val honeyType: String = "",
    val yeast: String = "",
    val originalGravity: Float = 1.0f,
    val stage: MeadStage = MeadStage.PRIMARY,
    val startDate: String = "",
    val endDate: String = "",
    val active: Boolean = true
)

fun FermentEntity.toFermentData() = FermentData(
    id = id,
    fermentName = fermentName,
    honeyType = honeyType,
    yeast = yeast,
    originalGravity = originalGravity,
    stage = try { MeadStage.valueOf(stage) } catch (e: Exception) { MeadStage.PRIMARY },
    startDate = startDate,
    endDate = endDate,
    active = active
)

fun FermentData.toEntity() = FermentEntity(
    id = id,
    fermentName = fermentName,
    honeyType = honeyType,
    yeast = yeast,
    originalGravity = originalGravity,
    stage = stage.name,
    startDate = startDate,
    endDate = endDate,
    active = active
)