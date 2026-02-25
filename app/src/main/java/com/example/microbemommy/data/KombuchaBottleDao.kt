package com.example.microbemommy.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface KombuchaBottleDao {

    @Query("SELECT * FROM kombucha_bottles WHERE active = 1 ORDER BY bottledDate ASC")
    fun getActiveBottlesByDateOldest(): Flow<List<KombuchaBottleEntity>>

    @Query("SELECT * FROM kombucha_bottles WHERE active = 1 ORDER BY volumeMl DESC")
    fun getActiveBottlesBySize(): Flow<List<KombuchaBottleEntity>>

    @Query("SELECT * FROM kombucha_bottles WHERE active = 1 ORDER BY bottleName COLLATE NOCASE ASC")
    fun getActiveBottlesByName(): Flow<List<KombuchaBottleEntity>>

    @Query("SELECT * FROM kombucha_bottles WHERE active = 0 ORDER BY bottledDate ASC")
    fun getFinishedBottlesByDateOldest(): Flow<List<KombuchaBottleEntity>>

    @Query("SELECT * FROM kombucha_bottles WHERE active = 0 ORDER BY volumeMl DESC")
    fun getFinishedBottlesBySize(): Flow<List<KombuchaBottleEntity>>

    @Query("SELECT * FROM kombucha_bottles WHERE active = 0 ORDER BY bottleName COLLATE NOCASE ASC")
    fun getFinishedBottlesByName(): Flow<List<KombuchaBottleEntity>>

    @Query("SELECT * FROM kombucha_bottles WHERE motherKombuchaId = :motherId ORDER BY bottleName ASC")
    fun getBottlesByMother(motherId: Int): Flow<List<KombuchaBottleEntity>>

    @Query("SELECT * FROM kombucha_bottles WHERE active = 1 ORDER BY id DESC")
    fun getActiveBottles(): Flow<List<KombuchaBottleEntity>>

    @Query("SELECT * FROM kombucha_bottles WHERE active = 0 ORDER BY id DESC")
    fun getFinishedBottles(): Flow<List<KombuchaBottleEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBottle(bottle: KombuchaBottleEntity)

    @Update
    suspend fun updateBottle(bottle: KombuchaBottleEntity)

    @Delete
    suspend fun deleteBottle(bottle: KombuchaBottleEntity)
}