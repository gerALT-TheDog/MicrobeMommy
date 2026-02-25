package com.example.microbemommy.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        FermentEntity::class,
        LactoEntity::class,
        KombuchaEntity::class,
        KombuchaBottleEntity::class
    ],
    version = 8,
    exportSchema = false
)
abstract class MicrobeDatabase : RoomDatabase() {

    abstract fun fermentDao(): FermentDao
    abstract fun lactoDao(): LactoDao
    abstract fun kombuchaDao(): KombuchaDao
    abstract fun kombuchaBottleDao(): KombuchaBottleDao

    companion object {
        @Volatile
        private var INSTANCE: MicrobeDatabase? = null

        fun getDatabase(context: Context): MicrobeDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    MicrobeDatabase::class.java,
                    "microbe_db"
                )
                    .fallbackToDestructiveMigration()
                    .build().also { INSTANCE = it }
            }
        }
    }
}