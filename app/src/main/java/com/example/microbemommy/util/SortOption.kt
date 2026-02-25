package com.example.microbemommy.util

import com.example.microbemommy.data.FermentDao
import com.example.microbemommy.data.FermentEntity
import com.example.microbemommy.data.LactoDao
import com.example.microbemommy.data.LactoEntity
import com.example.microbemommy.data.KombuchaDao
import com.example.microbemommy.data.KombuchaEntity
import com.example.microbemommy.data.KombuchaBottleDao
import com.example.microbemommy.data.KombuchaBottleEntity
import kotlinx.coroutines.flow.Flow

enum class SortOption(
    val allDisplayName: String,
    val meadDisplayName: String,
    val lactoDisplayName: String,
    val kombuchaDisplayName: String,
    val bottleDisplayName: String
) {
    DATE_OLDEST("Date (Oldest First)", "Date (Oldest First)", "Date (Oldest First)", "Date (Oldest First)", "Date (Oldest First)"),
    ABV_OR_SALT_HIGHEST("","Potential ABV (Highest)", "Salt % (Highest)", "In Secondary", "Volume (Largest)"),
    NAME_AZ( "Name (A-Z)", "Name (A-Z)", "Name (A-Z)", "Name (A-Z)", "Name (A-Z)")
}

// Mead sorting
fun FermentDao.getActiveFermentsSorted(sortOption: SortOption): Flow<List<FermentEntity>> {
    return when (sortOption) {
        SortOption.DATE_OLDEST -> getActiveFermentsByDateOldest()
        SortOption.ABV_OR_SALT_HIGHEST -> getActiveFermentsByAbvHighest()
        SortOption.NAME_AZ -> getActiveFermentsByName()
    }
}

fun FermentDao.getFinishedFermentsSorted(sortOption: SortOption): Flow<List<FermentEntity>> {
    return when (sortOption) {
        SortOption.DATE_OLDEST -> getFinishedFermentsByDateOldest()
        SortOption.ABV_OR_SALT_HIGHEST -> getFinishedFermentsByAbvHighest()
        SortOption.NAME_AZ -> getFinishedFermentsByName()
    }
}

// Lacto sorting
fun LactoDao.getActiveLactoSorted(sortOption: SortOption): Flow<List<LactoEntity>> {
    return when (sortOption) {
        SortOption.DATE_OLDEST -> getActiveLactoByDateOldest()
        SortOption.ABV_OR_SALT_HIGHEST -> getActiveLactoBySaltHighest()
        SortOption.NAME_AZ -> getActiveLactoByName()
    }
}

fun LactoDao.getFinishedLactoSorted(sortOption: SortOption): Flow<List<LactoEntity>> {
    return when (sortOption) {
        SortOption.DATE_OLDEST -> getFinishedLactoByDateOldest()
        SortOption.ABV_OR_SALT_HIGHEST -> getFinishedLactoBySaltHighest()
        SortOption.NAME_AZ -> getFinishedLactoByName()
    }
}

// Kombucha sorting
fun KombuchaDao.getActiveKombuchaSorted(sortOption: SortOption): Flow<List<KombuchaEntity>> {
    return when (sortOption) {
        SortOption.DATE_OLDEST -> getActiveKombuchaByDateOldest()
        SortOption.ABV_OR_SALT_HIGHEST -> getActiveKombuchaBySize()
        SortOption.NAME_AZ -> getActiveKombuchaByName()
    }
}

fun KombuchaDao.getFinishedKombuchaSorted(sortOption: SortOption): Flow<List<KombuchaEntity>> {
    return when (sortOption) {
        SortOption.DATE_OLDEST -> getFinishedKombuchaByDateOldest()
        SortOption.ABV_OR_SALT_HIGHEST -> getFinishedKombuchaBySize()
        SortOption.NAME_AZ -> getFinishedKombuchaByName()
    }
}

// Bottle sorting
fun KombuchaBottleDao.getActiveBottlesSorted(sortOption: SortOption): Flow<List<KombuchaBottleEntity>> {
    return when (sortOption) {
        SortOption.DATE_OLDEST -> getActiveBottlesByDateOldest()
        SortOption.ABV_OR_SALT_HIGHEST -> getActiveBottlesBySize()
        SortOption.NAME_AZ -> getActiveBottlesByName()
    }
}

fun KombuchaBottleDao.getFinishedBottlesSorted(sortOption: SortOption): Flow<List<KombuchaBottleEntity>> {
    return when (sortOption) {
        SortOption.DATE_OLDEST -> getFinishedBottlesByDateOldest()
        SortOption.ABV_OR_SALT_HIGHEST -> getFinishedBottlesBySize()
        SortOption.NAME_AZ -> getFinishedBottlesByName()
    }
}