package com.example.microbemommy.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "kombucha_bottles")
data class KombuchaBottleEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,


    val motherKombuchaId: Int,
    val motherBatchName: String,
    val teaType: String,


    val bottleName: String,
    val volumeMl: Int,

    val flavors: String,
    val addedSugarGrams: Float,

    val bottledDate: String,

    val notes: String = "",
    val active: Boolean = true
)