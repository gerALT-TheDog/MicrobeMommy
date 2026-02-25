package com.example.microbemommy.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface KombuchaDao {

    @Query("SELECT * FROM kombucha_ferments WHERE active = 1 ORDER BY primaryStartDate ASC")
    fun getActiveKombuchaByDateOldest(): Flow<List<KombuchaEntity>>

    @Query("SELECT * FROM kombucha_ferments WHERE active = 1 AND inSecondary = 1")
    fun getActiveKombuchaBySize(): Flow<List<KombuchaEntity>>

    @Query("SELECT * FROM kombucha_ferments WHERE active = 1 ORDER BY fermentName COLLATE NOCASE ASC")
    fun getActiveKombuchaByName(): Flow<List<KombuchaEntity>>

    @Query("SELECT * FROM kombucha_ferments WHERE active = 0 ORDER BY primaryStartDate ASC")
    fun getFinishedKombuchaByDateOldest(): Flow<List<KombuchaEntity>>

    @Query("SELECT * FROM kombucha_ferments WHERE active = 0 AND inSecondary = 1")
    fun getFinishedKombuchaBySize(): Flow<List<KombuchaEntity>>

    @Query("SELECT * FROM kombucha_ferments WHERE active = 0 ORDER BY fermentName COLLATE NOCASE ASC")
    fun getFinishedKombuchaByName(): Flow<List<KombuchaEntity>>

    @Query("SELECT * FROM kombucha_ferments WHERE active = 1 ORDER BY id DESC")
    fun getActiveKombucha(): Flow<List<KombuchaEntity>>

    @Query("SELECT * FROM kombucha_ferments WHERE active = 0 ORDER BY id DESC")
    fun getFinishedKombucha(): Flow<List<KombuchaEntity>>

    @Query("SELECT * FROM kombucha_ferments ORDER BY id DESC")
    fun getAllKombucha(): Flow<List<KombuchaEntity>>

    @Query("SELECT * FROM kombucha_ferments WHERE inSecondary = 1 AND active = 1 ORDER BY fermentName ASC")
    fun getKombuchaReadyToBottle(): Flow<List<KombuchaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertKombucha(kombucha: KombuchaEntity)

    @Update
    suspend fun updateKombucha(kombucha: KombuchaEntity)

    @Delete
    suspend fun deleteKombucha(kombucha: KombuchaEntity)
}