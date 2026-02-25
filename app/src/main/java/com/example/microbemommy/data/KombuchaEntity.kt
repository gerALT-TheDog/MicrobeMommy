package com.example.microbemommy.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "kombucha_ferments")
data class KombuchaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val fermentName: String,
    val liters: Float,
    val teaType: String,
    val sugarGrams: Float,
    val teaGrams: Float,
    val scobyLiters: Float,
    val primaryStartDate: String,
    val primaryEndDate: String,

    val inSecondary: Boolean = false,
    val secondaryStartDate: String = "",

    val notes: String = "",
    val active: Boolean = true
)