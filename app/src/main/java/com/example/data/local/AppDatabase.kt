package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        PhotoStateEntity::class,
        SunnahCheckEntity::class,
        QuranBookmarkEntity::class,
        TalimProgressEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun photoStateDao(): PhotoStateDao
    abstract fun sunnahCheckDao(): SunnahCheckDao
    abstract fun quranBookmarkDao(): QuranBookmarkDao
    abstract fun talimProgressDao(): TalimProgressDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "noor_haramain.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
