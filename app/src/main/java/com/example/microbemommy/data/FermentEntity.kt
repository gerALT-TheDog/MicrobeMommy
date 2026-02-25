package com.example.microbemommy.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ferments")
data class FermentEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val fermentName: String,
    val honeyType: String,
    val yeast: String,
    val originalGravity: Float,
    val stage: String,
    val startDate: String,
    val endDate: String,
    val active: Boolean = true
)