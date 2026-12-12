package com.example.data

import android.content.Context
import com.example.data.content.AdhkarData
import com.example.data.content.HaramainGalleryData
import com.example.data.content.QuranAndArabicData
import com.example.data.content.SunnahData
import com.example.data.content.TalimData
import com.example.data.local.AppDatabase
import com.example.data.local.PhotoStateEntity
import com.example.data.local.QuranBookmarkEntity
import com.example.data.local.SunnahCheckEntity
import com.example.data.local.TalimProgressEntity
import com.example.data.local.ThemePreference
import com.example.data.local.UserPreferences
import com.example.data.local.UserPreferencesRepository
import com.example.model.HijriCalculationMode
import com.example.model.QuranScript
import com.example.model.TranslationLanguage
import kotlinx.coroutines.flow.Flow

class NoorRepository(context: Context) {
    private val db = AppDatabase.getInstance(context)
    private val prefsRepo = UserPreferencesRepository(context)

    val preferences: Flow<UserPreferences> = prefsRepo.preferencesFlow
    val photoStates: Flow<List<PhotoStateEntity>> = db.photoStateDao().observeAll()
    val quranBookmarks: Flow<List<QuranBookmarkEntity>> = db.quranBookmarkDao().observeAll()
    val talimProgress: Flow<List<TalimProgressEntity>> = db.talimProgressDao().observeAll()

    fun sunnahChecksForDate(dateKey: String): Flow<List<SunnahCheckEntity>> =
        db.sunnahCheckDao().observeForDate(dateKey)

    val galleryPhotos = HaramainGalleryData.photos
    val talimLessons = TalimData.lessons
    val sunnahItems = SunnahData.items
    val surahs = QuranAndArabicData.surahs
    val qaidaLetters = QuranAndArabicData.qaidaLetters
    val tajweedRules = QuranAndArabicData.tajweedRules
    val quranicRoots = QuranAndArabicData.quranicRoots
    val urduResources = QuranAndArabicData.urduResources
    val adhkarList = AdhkarData.adhkarList
    val tasbihPresets = AdhkarData.tasbihPresets

    suspend fun setPhotoState(state: PhotoStateEntity) = db.photoStateDao().upsert(state)

    suspend fun toggleSunnahCheck(sunnahId: String, dateKey: String, completed: Boolean) =
        db.sunnahCheckDao().upsert(SunnahCheckEntity(sunnahId, dateKey, completed))

    suspend fun addQuranBookmark(surahNumber: Int, ayahNumber: Int, surahName: String) =
        db.quranBookmarkDao().insert(QuranBookmarkEntity(surahNumber, ayahNumber, surahName))

    suspend fun removeQuranBookmark(surahNumber: Int, ayahNumber: Int) =
        db.quranBookmarkDao().delete(surahNumber, ayahNumber)

    suspend fun saveTalimProgress(lessonId: String, completed: Boolean, score: Int, total: Int) =
        db.talimProgressDao().upsert(TalimProgressEntity(lessonId, completed, score, total))

    suspend fun setTheme(theme: ThemePreference) = prefsRepo.setThemePreference(theme)
    suspend fun setFontScales(arabic: Float, translation: Float) = prefsRepo.setFontScales(arabic, translation)
    suspend fun setQuranScript(script: QuranScript) = prefsRepo.setQuranScript(script)
    suspend fun setTranslationLanguage(lang: TranslationLanguage) = prefsRepo.setTranslationLanguage(lang)
    suspend fun setHijriConfig(mode: HijriCalculationMode, offset: Int) = prefsRepo.setHijriConfig(mode, offset)
    suspend fun updateTasbih(count: Int, target: Int, preset: Int) = prefsRepo.updateTasbih(count, target, preset)
    suspend fun setCity(cityId: String) = prefsRepo.setCity(cityId)
    suspend fun setGpsLocation(name: String, lat: Double, lng: Double) = prefsRepo.setGpsLocation(name, lat, lng)
    suspend fun setHanafiAsr(enabled: Boolean) = prefsRepo.setHanafiAsr(enabled)
    suspend fun toggleSurahCompleted(surahNumber: Int, todayKey: String) = prefsRepo.toggleSurahCompleted(surahNumber, todayKey)
}
