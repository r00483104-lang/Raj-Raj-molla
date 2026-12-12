package com.example.model

import androidx.annotation.DrawableRes

enum class HaramainCity(val label: String) {
    MAKKAH("Makkah Al-Mukarramah"),
    MADINAH("Madinah Al-Munawwarah")
}

enum class TimeOfDay(val label: String) {
    FAJR_DAWN("Dawn / Fajr"),
    DAYLIGHT("Daylight"),
    SUNSET("Sunset"),
    NIGHT("Night")
}

enum class SeasonTag(val label: String) {
    REGULAR("Year-Round"),
    UMRAH("Umrah Season"),
    HAJJ("Hajj Pilgrimage"),
    RAMADAN("Ramadan")
}

data class GalleryPhoto(
    val id: String,
    val title: String,
    val arabicTitle: String,
    val city: HaramainCity,
    val landmark: String,
    val timeOfDay: TimeOfDay,
    val season: SeasonTag,
    @DrawableRes val imageRes: Int,
    val caption: String,
    val historicalContext: String,
    val spiritualSignificance: String,
    val sourceAttribution: String,
    val licenseNote: String
)

enum class TalimTrack(val label: String, val subtitle: String) {
    SEERAH("Madinah & Seerah", "Prophetic biography, Hijrah & Sahabah"),
    AQEEDAH("Aqeedah", "Core Islamic beliefs & Tawheed"),
    FIQH("Fiqh & Worship", "Purification, Salah, Fasting, Zakat & Hajj"),
    AKHLAQ("Akhlaq & Adab", "Prophetic character & daily etiquette")
}

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class TalimLesson(
    val id: String,
    val track: TalimTrack,
    val level: String,
    val durationMinutes: Int,
    val title: String,
    val urduTitle: String,
    val summary: String,
    val contentParagraphs: List<String>,
    val madhhabNote: String?,
    val keyTakeaways: List<String>,
    val urduSummary: String,
    val referenceCitation: String,
    val quiz: List<QuizQuestion>
)

enum class SunnahCategory(val label: String) {
    DAILY_LIFE("Daily Life"),
    SOCIAL_ADAB("Family & Social"),
    SPECIAL_OCCASIONS("Jumu'ah, Ramadan & Eid")
}

data class SunnahItem(
    val id: String,
    val category: SunnahCategory,
    val title: String,
    val subtitle: String,
    val steps: List<String>,
    val duaArabic: String,
    val duaTransliteration: String,
    val duaEnglish: String,
    val duaUrdu: String,
    val practicalBenefit: String,
    val hadithReference: String
)

enum class QuranScript(val label: String) {
    UTHMANI("Uthmani Script"),
    INDO_PAK("Indo-Pak Script")
}

enum class TranslationLanguage(val label: String) {
    ENGLISH("English"),
    URDU("اردو (Urdu)"),
    BENGALI("বাংলা (Bengali)")
}

data class WordMeaning(
    val arabic: String,
    val transliteration: String,
    val english: String,
    val urdu: String
)

data class QuranAyah(
    val numberInSurah: Int,
    val uthmaniText: String,
    val indoPakText: String,
    val transliteration: String,
    val englishTranslation: String,
    val urduTranslation: String,
    val bengaliTranslation: String,
    val tafsirNote: String,
    val wordByWord: List<WordMeaning>,
    val audioKey: String // e.g. "001001" for surah 1 ayah 1
)

data class QuranSurah(
    val number: Int,
    val arabicName: String,
    val englishName: String,
    val meaning: String,
    val revelationPlace: String,
    val totalAyahsInMushaf: Int,
    val juzNumber: Int,
    val ayahs: List<QuranAyah>
)

data class ArabicQaidaLetter(
    val letter: String,
    val name: String,
    val transliteration: String,
    val makhraj: String,
    val exampleWord: String,
    val exampleMeaning: String
)

data class TajweedRule(
    val title: String,
    val arabicTerm: String,
    val description: String,
    val exampleArabic: String,
    val exampleNote: String
)

data class QuranicRoot(
    val root: String,
    val coreMeaning: String,
    val derivedWords: List<String>
)

data class UrduResource(
    val id: String,
    val titleUrdu: String,
    val titleEnglish: String,
    val authorOrSource: String,
    val category: String,
    val durationOrPages: String,
    val bodyUrdu: String,
    val reflectionEnglish: String
)

enum class HijriCalculationMode(val label: String, val description: String) {
    UMM_AL_QURA("Umm al-Qura", "Official Makkah calendar convention"),
    ASTRONOMICAL("Astronomical", "Global lunar conjunction calculation"),
    REGIONAL_SIGHTING("Regional Sighting", "Local crescent sighting alignment")
}

data class HijriDate(
    val year: Int,
    val month: Int, // 1..12
    val day: Int,
    val monthName: String,
    val monthArabic: String,
    val isSacredMonth: Boolean
)

data class IslamicEvent(
    val hijriMonth: Int,
    val hijriDay: Int,
    val title: String,
    val category: String,
    val description: String,
    val isFastingRecommended: Boolean
)

data class CityLocation(
    val id: String,
    val name: String,
    val country: String,
    val latitude: Double,
    val longitude: Double,
    val timeZoneId: String
)

data class PrayerTimesResult(
    val fajr: String,
    val sunrise: String,
    val dhuhr: String,
    val asr: String,
    val maghrib: String,
    val isha: String,
    val nextPrayerName: String,
    val nextPrayerTime: String,
    val qiblaBearingDegrees: Double
)

data class AdhkarItem(
    val id: String,
    val category: String,
    val title: String,
    val arabic: String,
    val transliteration: String,
    val translation: String,
    val urduTranslation: String,
    val repeatCount: Int,
    val reference: String
)
