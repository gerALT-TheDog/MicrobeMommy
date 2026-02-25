package com.example.microbemommy.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lacto_ferments")
data class LactoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val fermentName: String,
    val lactoMethod: String,
    val substance: String,
    val weight: Float,
    val saltPercentage: Float,
    val stage: String,
    val startDate: String,
    val endDate: String,
    val active: Boolean = true
)