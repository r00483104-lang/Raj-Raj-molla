package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.HijriCalculationMode
import com.example.model.QuranScript
import com.example.model.TranslationLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "noor_prefs")

enum class ThemePreference { SYSTEM, LIGHT, DARK }

data class UserPreferences(
    val themePreference: ThemePreference = ThemePreference.SYSTEM,
    val arabicFontScale: Float = 1.0f,
    val translationFontScale: Float = 1.0f,
    val quranScript: QuranScript = QuranScript.UTHMANI,
    val translationLanguage: TranslationLanguage = TranslationLanguage.ENGLISH,
    val hijriMode: HijriCalculationMode = HijriCalculationMode.UMM_AL_QURA,
    val hijriDayOffset: Int = 0,
    val tasbihCount: Int = 0,
    val tasbihTarget: Int = 33,
    val tasbihPresetIndex: Int = 0,
    val selectedCityId: String = "makkah",
    val customCityName: String? = null,
    val customLat: Double? = null,
    val customLng: Double? = null,
    val hanafiAsr: Boolean = false,
    val completedSurahs: Set<String> = emptySet(),
    val readingStreakDays: Int = 1,
    val lastReadDateKey: String = ""
)

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val THEME = stringPreferencesKey("theme_pref")
        val ARABIC_SCALE = floatPreferencesKey("arabic_scale")
        val TRANS_SCALE = floatPreferencesKey("trans_scale")
        val QURAN_SCRIPT = stringPreferencesKey("quran_script")
        val TRANS_LANG = stringPreferencesKey("trans_lang")
        val HIJRI_MODE = stringPreferencesKey("hijri_mode")
        val HIJRI_OFFSET = intPreferencesKey("hijri_offset")
        val TASBIH_COUNT = intPreferencesKey("tasbih_count")
        val TASBIH_TARGET = intPreferencesKey("tasbih_target")
        val TASBIH_PRESET = intPreferencesKey("tasbih_preset")
        val CITY_ID = stringPreferencesKey("city_id")
        val CUSTOM_CITY = stringPreferencesKey("custom_city")
        val CUSTOM_LAT = doublePreferencesKey("custom_lat")
        val CUSTOM_LNG = doublePreferencesKey("custom_lng")
        val HANAFI_ASR = booleanPreferencesKey("hanafi_asr")
        val COMPLETED_SURAHS = stringSetPreferencesKey("completed_surahs")
        val READING_STREAK = intPreferencesKey("reading_streak")
        val LAST_READ_DATE = stringPreferencesKey("last_read_date")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { p ->
        UserPreferences(
            themePreference = p[Keys.THEME]?.let { runCatching { ThemePreference.valueOf(it) }.getOrNull() } ?: ThemePreference.SYSTEM,
            arabicFontScale = (p[Keys.ARABIC_SCALE] ?: 1.0f).coerceIn(0.8f, 1.6f),
            translationFontScale = (p[Keys.TRANS_SCALE] ?: 1.0f).coerceIn(0.85f, 1.45f),
            quranScript = p[Keys.QURAN_SCRIPT]?.let { runCatching { QuranScript.valueOf(it) }.getOrNull() } ?: QuranScript.UTHMANI,
            translationLanguage = p[Keys.TRANS_LANG]?.let { runCatching { TranslationLanguage.valueOf(it) }.getOrNull() } ?: TranslationLanguage.ENGLISH,
            hijriMode = p[Keys.HIJRI_MODE]?.let { runCatching { HijriCalculationMode.valueOf(it) }.getOrNull() } ?: HijriCalculationMode.UMM_AL_QURA,
            hijriDayOffset = (p[Keys.HIJRI_OFFSET] ?: 0).coerceIn(-1, 1),
            tasbihCount = p[Keys.TASBIH_COUNT] ?: 0,
            tasbihTarget = p[Keys.TASBIH_TARGET] ?: 33,
            tasbihPresetIndex = p[Keys.TASBIH_PRESET] ?: 0,
            selectedCityId = p[Keys.CITY_ID] ?: "makkah",
            customCityName = p[Keys.CUSTOM_CITY],
            customLat = p[Keys.CUSTOM_LAT],
            customLng = p[Keys.CUSTOM_LNG],
            hanafiAsr = p[Keys.HANAFI_ASR] ?: false,
            completedSurahs = p[Keys.COMPLETED_SURAHS] ?: emptySet(),
            readingStreakDays = p[Keys.READING_STREAK] ?: 1,
            lastReadDateKey = p[Keys.LAST_READ_DATE] ?: ""
        )
    }

    suspend fun setThemePreference(theme: ThemePreference) {
        context.dataStore.edit { it[Keys.THEME] = theme.name }
    }

    suspend fun setFontScales(arabic: Float, translation: Float) {
        context.dataStore.edit {
            it[Keys.ARABIC_SCALE] = arabic.coerceIn(0.8f, 1.6f)
            it[Keys.TRANS_SCALE] = translation.coerceIn(0.85f, 1.45f)
        }
    }

    suspend fun setQuranScript(script: QuranScript) {
        context.dataStore.edit { it[Keys.QURAN_SCRIPT] = script.name }
    }

    suspend fun setTranslationLanguage(language: TranslationLanguage) {
        context.dataStore.edit { it[Keys.TRANS_LANG] = language.name }
    }

    suspend fun setHijriConfig(mode: HijriCalculationMode, offset: Int) {
        context.dataStore.edit {
            it[Keys.HIJRI_MODE] = mode.name
            it[Keys.HIJRI_OFFSET] = offset.coerceIn(-1, 1)
        }
    }

    suspend fun updateTasbih(count: Int, target: Int, presetIndex: Int) {
        context.dataStore.edit {
            it[Keys.TASBIH_COUNT] = count
            it[Keys.TASBIH_TARGET] = target
            it[Keys.TASBIH_PRESET] = presetIndex
        }
    }

    suspend fun setCity(cityId: String) {
        context.dataStore.edit {
            it[Keys.CITY_ID] = cityId
            it.remove(Keys.CUSTOM_CITY)
            it.remove(Keys.CUSTOM_LAT)
            it.remove(Keys.CUSTOM_LNG)
        }
    }

    suspend fun setGpsLocation(name: String, lat: Double, lng: Double) {
        context.dataStore.edit {
            it[Keys.CUSTOM_CITY] = name
            it[Keys.CUSTOM_LAT] = lat
            it[Keys.CUSTOM_LNG] = lng
        }
    }

    suspend fun setHanafiAsr(enabled: Boolean) {
        context.dataStore.edit { it[Keys.HANAFI_ASR] = enabled }
    }

    suspend fun toggleSurahCompleted(surahNumber: Int, todayKey: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_SURAHS]?.toMutableSet() ?: mutableSetOf()
            val key = surahNumber.toString()
            if (current.contains(key)) current.remove(key) else current.add(key)
            prefs[Keys.COMPLETED_SURAHS] = current

            val prevDate = prefs[Keys.LAST_READ_DATE] ?: ""
            if (prevDate != todayKey) {
                val streak = prefs[Keys.READING_STREAK] ?: 0
                prefs[Keys.READING_STREAK] = if (prevDate.isEmpty()) 1 else streak + 1
                prefs[Keys.LAST_READ_DATE] = todayKey
            }
        }
    }
}
