package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PhotoStateDao {
    @Query("SELECT * FROM photo_states")
    fun observeAll(): Flow<List<PhotoStateEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: PhotoStateEntity)
}

@Dao
interface SunnahCheckDao {
    @Query("SELECT * FROM sunnah_checks WHERE dateKey = :dateKey")
    fun observeForDate(dateKey: String): Flow<List<SunnahCheckEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: SunnahCheckEntity)
}

@Dao
interface QuranBookmarkDao {
    @Query("SELECT * FROM quran_bookmarks ORDER BY timestamp DESC")
    fun observeAll(): Flow<List<QuranBookmarkEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: QuranBookmarkEntity)

    @Query("DELETE FROM quran_bookmarks WHERE surahNumber = :surahNumber AND ayahNumber = :ayahNumber")
    suspend fun delete(surahNumber: Int, ayahNumber: Int)
}

@Dao
interface TalimProgressDao {
    @Query("SELECT * FROM talim_progress")
    fun observeAll(): Flow<List<TalimProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: TalimProgressEntity)
}
