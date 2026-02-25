package com.example.microbemommy.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface LactoDao {

    // Active lacto ferments with different sort options
    @Query("SELECT * FROM lacto_ferments WHERE active = 1 ORDER BY startDate ASC")
    fun getActiveLactoByDateOldest(): Flow<List<LactoEntity>>

    @Query("SELECT * FROM lacto_ferments WHERE active = 1 ORDER BY saltPercentage DESC")
    fun getActiveLactoBySaltHighest(): Flow<List<LactoEntity>>

    @Query("SELECT * FROM lacto_ferments WHERE active = 1 ORDER BY fermentName COLLATE NOCASE ASC")
    fun getActiveLactoByName(): Flow<List<LactoEntity>>

    // Finished lacto ferments with different sort options
    @Query("SELECT * FROM lacto_ferments WHERE active = 0 ORDER BY startDate ASC")
    fun getFinishedLactoByDateOldest(): Flow<List<LactoEntity>>

    @Query("SELECT * FROM lacto_ferments WHERE active = 0 ORDER BY saltPercentage DESC")
    fun getFinishedLactoBySaltHighest(): Flow<List<LactoEntity>>

    @Query("SELECT * FROM lacto_ferments WHERE active = 0 ORDER BY fermentName COLLATE NOCASE ASC")
    fun getFinishedLactoByName(): Flow<List<LactoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLacto(lacto: LactoEntity)

    @Update
    suspend fun updateLacto(lacto: LactoEntity)

    @Delete
    suspend fun deleteLacto(lacto: LactoEntity)
}