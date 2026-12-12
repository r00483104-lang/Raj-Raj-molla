package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "photo_states")
data class PhotoStateEntity(
    @PrimaryKey val photoId: String,
    val isFavorite: Boolean = false,
    val isSavedOffline: Boolean = false
)

@Entity(tableName = "sunnah_checks", primaryKeys = ["sunnahId", "dateKey"])
data class SunnahCheckEntity(
    val sunnahId: String,
    val dateKey: String,
    val isCompleted: Boolean
)

@Entity(tableName = "quran_bookmarks", primaryKeys = ["surahNumber", "ayahNumber"])
data class QuranBookmarkEntity(
    val surahNumber: Int,
    val ayahNumber: Int,
    val surahName: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "talim_progress")
data class TalimProgressEntity(
    @PrimaryKey val lessonId: String,
    val isCompleted: Boolean = false,
    val bestQuizScore: Int = 0,
    val totalQuizQuestions: Int = 0
)
