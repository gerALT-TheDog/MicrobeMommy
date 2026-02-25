package com.example.microbemommy.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface FermentDao {

    @Query("SELECT * FROM ferments WHERE active = 1 ORDER BY startDate ASC")
    fun getActiveFermentsByDateOldest(): Flow<List<FermentEntity>>

    @Query("SELECT * FROM ferments WHERE active = 1 ORDER BY originalGravity DESC")
    fun getActiveFermentsByAbvHighest(): Flow<List<FermentEntity>>

    @Query("SELECT * FROM ferments WHERE active = 1 ORDER BY fermentName COLLATE NOCASE ASC")
    fun getActiveFermentsByName(): Flow<List<FermentEntity>>

    @Query("SELECT * FROM ferments WHERE active = 0 ORDER BY startDate ASC")
    fun getFinishedFermentsByDateOldest(): Flow<List<FermentEntity>>

    @Query("SELECT * FROM ferments WHERE active = 0 ORDER BY originalGravity DESC")
    fun getFinishedFermentsByAbvHighest(): Flow<List<FermentEntity>>

    @Query("SELECT * FROM ferments WHERE active = 0 ORDER BY fermentName COLLATE NOCASE ASC")
    fun getFinishedFermentsByName(): Flow<List<FermentEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFerment(ferment: FermentEntity)

    @Update
    suspend fun updateFerment(ferment: FermentEntity)

    @Delete
    suspend fun deleteFerment(ferment: FermentEntity)
}