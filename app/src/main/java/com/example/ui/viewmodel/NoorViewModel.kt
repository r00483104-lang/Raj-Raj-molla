package com.example.ui.viewmodel

import android.app.Application
import android.app.WallpaperManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.location.LocationManager
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.speech.tts.TextToSpeech
import androidx.core.content.FileProvider
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.NoorRepository
import com.example.data.local.PhotoStateEntity
import com.example.data.local.QuranBookmarkEntity
import com.example.data.local.SunnahCheckEntity
import com.example.data.local.TalimProgressEntity
import com.example.data.local.ThemePreference
import com.example.data.local.UserPreferences
import com.example.model.CityLocation
import com.example.model.GalleryPhoto
import com.example.model.HijriCalculationMode
import com.example.model.HijriDate
import com.example.model.PrayerTimesResult
import com.example.model.QuranScript
import com.example.model.TranslationLanguage
import com.example.util.HijriCalendarEngine
import com.example.util.PrayerTimesEngine
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class NoorViewModel(application: Application) : AndroidViewModel(application), SensorEventListener {

    private val appContext = application.applicationContext
    private val repo = NoorRepository(appContext)

    val todayKey: String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    val preferences: StateFlow<UserPreferences> = repo.preferences.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        UserPreferences()
    )

    val photoStates: StateFlow<Map<String, PhotoStateEntity>> = repo.photoStates
        .combine(MutableStateFlow(Unit)) { list, _ -> list.associateBy { it.photoId } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    val sunnahChecks: StateFlow<Map<String, Boolean>> = repo.sunnahChecksForDate(todayKey)
        .combine(MutableStateFlow(Unit)) { list, _ -> list.associate { it.sunnahId to it.isCompleted } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    val quranBookmarks: StateFlow<List<QuranBookmarkEntity>> = repo.quranBookmarks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val talimProgress: StateFlow<Map<String, TalimProgressEntity>> = repo.talimProgress
        .combine(MutableStateFlow(Unit)) { list, _ -> list.associateBy { it.lessonId } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    // Content streams
    val galleryPhotos = repo.galleryPhotos
    val talimLessons = repo.talimLessons
    val sunnahItems = repo.sunnahItems
    val surahs = repo.surahs
    val qaidaLetters = repo.qaidaLetters
    val tajweedRules = repo.tajweedRules
    val quranicRoots = repo.quranicRoots
    val urduResources = repo.urduResources
    val adhkarList = repo.adhkarList
    val tasbihPresets = repo.tasbihPresets

    // Audio playback state
    private val _playingAudioKey = MutableStateFlow<String?>(null)
    val playingAudioKey: StateFlow<String?> = _playingAudioKey.asStateFlow()

    private val _audioStatusMessage = MutableStateFlow<String?>(null)
    val audioStatusMessage: StateFlow<String?> = _audioStatusMessage.asStateFlow()

    private val _cachedAudioKeys = MutableStateFlow<Set<String>>(emptySet())
    val cachedAudioKeys: StateFlow<Set<String>> = _cachedAudioKeys.asStateFlow()

    // Status message for snackbars
    private val _uiMessage = MutableStateFlow<String?>(null)
    val uiMessage: StateFlow<String?> = _uiMessage.asStateFlow()

    // Compass azimuth (degrees 0..360)
    private val _compassAzimuth = MutableStateFlow(0f)
    val compassAzimuth: StateFlow<Float> = _compassAzimuth.asStateFlow()

    private val _hasCompassSensor = MutableStateFlow(false)
    val hasCompassSensor: StateFlow<Boolean> = _hasCompassSensor.asStateFlow()

    private var mediaPlayer: MediaPlayer? = null
    private var textToSpeech: TextToSpeech? = null
    private var ttsReady = false

    private val sensorManager = appContext.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val rotationSensor: Sensor? = sensorManager.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR)

    init {
        _hasCompassSensor.value = rotationSensor != null
        refreshCachedAudioList()
        textToSpeech = TextToSpeech(appContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val res = textToSpeech?.setLanguage(Locale("ar"))
                ttsReady = res != TextToSpeech.LANG_MISSING_DATA && res != TextToSpeech.LANG_NOT_SUPPORTED
                if (!ttsReady) {
                    textToSpeech?.setLanguage(Locale.US)
                    ttsReady = true
                }
            }
        }
    }

    fun startCompass() {
        rotationSensor?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_UI)
        }
    }

    fun stopCompass() {
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_ROTATION_VECTOR) {
            val rotationMatrix = FloatArray(9)
            SensorManager.getRotationMatrixFromVector(rotationMatrix, event.values)
            val orientation = FloatArray(3)
            SensorManager.getOrientation(rotationMatrix, orientation)
            val azimuthDeg = ((Math.toDegrees(orientation[0].toDouble()) + 360.0) % 360.0).toFloat()
            _compassAzimuth.value = azimuthDeg
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit

    fun clearUiMessage() {
        _uiMessage.value = null
    }

    fun todayHijri(prefs: UserPreferences): HijriDate {
        return HijriCalendarEngine.gregorianToHijri(
            Calendar.getInstance(),
            prefs.hijriMode,
            prefs.hijriDayOffset
        )
    }

    fun activeCity(prefs: UserPreferences): CityLocation {
        if (prefs.customCityName != null && prefs.customLat != null && prefs.customLng != null) {
            return CityLocation(
                id = "gps",
                name = prefs.customCityName,
                country = "Current Location",
                latitude = prefs.customLat,
                longitude = prefs.customLng,
                timeZoneId = TimeZone.getDefault().id
            )
        }
        return PrayerTimesEngine.presetCities.firstOrNull { it.id == prefs.selectedCityId }
            ?: PrayerTimesEngine.presetCities.first()
    }

    fun computePrayerTimes(prefs: UserPreferences): PrayerTimesResult {
        val city = activeCity(prefs)
        return PrayerTimesEngine.calculatePrayerTimes(
            latitude = city.latitude,
            longitude = city.longitude,
            timeZoneId = city.timeZoneId,
            hanafiAsr = prefs.hanafiAsr
        )
    }

    // Gallery actions
    fun togglePhotoFavorite(photoId: String) {
        viewModelScope.launch {
            val current = photoStates.value[photoId] ?: PhotoStateEntity(photoId)
            repo.setPhotoState(current.copy(isFavorite = !current.isFavorite))
        }
    }

    fun togglePhotoOfflineSave(photo: GalleryPhoto) {
        viewModelScope.launch {
            val current = photoStates.value[photo.id] ?: PhotoStateEntity(photo.id)
            val nextSaved = !current.isSavedOffline
            withContext(Dispatchers.IO) {
                val offlineDir = File(appContext.filesDir, "offline_gallery").apply { mkdirs() }
                val targetFile = File(offlineDir, "${photo.id}.jpg")
                if (nextSaved) {
                    val bmp = BitmapFactory.decodeResource(appContext.resources, photo.imageRes)
                    FileOutputStream(targetFile).use { out ->
                        bmp.compress(Bitmap.CompressFormat.JPEG, 92, out)
                    }
                } else if (targetFile.exists()) {
                    targetFile.delete()
                }
            }
            repo.setPhotoState(current.copy(isSavedOffline = nextSaved))
            _uiMessage.value = if (nextSaved) "Saved to offline sanctuary archive" else "Removed from offline storage"
        }
    }

    fun sharePhoto(context: Context, photo: GalleryPhoto) {
        viewModelScope.launch {
            val uri = withContext(Dispatchers.IO) {
                val shareDir = File(context.cacheDir, "shared_images").apply { mkdirs() }
                val outFile = File(shareDir, "${photo.id}.jpg")
                val bmp = BitmapFactory.decodeResource(context.resources, photo.imageRes)
                FileOutputStream(outFile).use { out ->
                    bmp.compress(Bitmap.CompressFormat.JPEG, 92, out)
                }
                FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", outFile)
            }
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "image/jpeg"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(
                    Intent.EXTRA_TEXT,
                    "${photo.title} (${photo.arabicTitle})\n${photo.caption}\n— Shared from Noor Haramain"
                )
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(Intent.createChooser(intent, "Share Haramain Reflection"))
        }
    }

    fun setAsWallpaper(photo: GalleryPhoto) {
        viewModelScope.launch {
            val success = withContext(Dispatchers.IO) {
                runCatching {
                    val bmp = BitmapFactory.decodeResource(appContext.resources, photo.imageRes)
                    WallpaperManager.getInstance(appContext).setBitmap(bmp)
                }.isSuccess
            }
            _uiMessage.value = if (success) {
                "Set ${photo.landmark} as your serene wallpaper"
            } else {
                "Unable to update wallpaper on this device"
            }
        }
    }

    // Sunnah & Talim
    fun toggleSunnahCheck(sunnahId: String, current: Boolean) {
        viewModelScope.launch {
            repo.toggleSunnahCheck(sunnahId, todayKey, !current)
        }
    }

    fun saveTalimQuizResult(lessonId: String, score: Int, total: Int) {
        viewModelScope.launch {
            val prev = talimProgress.value[lessonId]
            val best = maxOf(prev?.bestQuizScore ?: 0, score)
            repo.saveTalimProgress(lessonId, completed = true, score = best, total = total)
            _uiMessage.value = "Lesson completed • Quiz score: $score/$total"
        }
    }

    fun markTalimCompleted(lessonId: String) {
        viewModelScope.launch {
            val prev = talimProgress.value[lessonId]
            repo.saveTalimProgress(
                lessonId,
                completed = true,
                score = prev?.bestQuizScore ?: 0,
                total = prev?.totalQuizQuestions ?: 0
            )
        }
    }

    // Quran & Audio
    fun toggleBookmark(surahNumber: Int, ayahNumber: Int, surahName: String, isBookmarked: Boolean) {
        viewModelScope.launch {
            if (isBookmarked) {
                repo.removeQuranBookmark(surahNumber, ayahNumber)
                _uiMessage.value = "Bookmark removed"
            } else {
                repo.addQuranBookmark(surahNumber, ayahNumber, surahName)
                _uiMessage.value = "Bookmarked $surahName : $ayahNumber"
            }
        }
    }

    fun toggleSurahKhatam(surahNumber: Int) {
        viewModelScope.launch {
            repo.toggleSurahCompleted(surahNumber, todayKey)
        }
    }

    fun playOrPauseAyah(audioKey: String) {
        if (_playingAudioKey.value == audioKey) {
            stopAudio()
            return
        }
        stopAudio()
        viewModelScope.launch {
            _playingAudioKey.value = audioKey
            _audioStatusMessage.value = "Loading Qari Mishary Alafasy recitation..."
            val offlineFile = File(audioCacheDir(), "$audioKey.mp3")
            val source = if (offlineFile.exists() && offlineFile.length() > 1024L) {
                offlineFile.absolutePath
            } else {
                "https://everyayah.com/data/Alafasy_128kbps/$audioKey.mp3"
            }

            try {
                val player = MediaPlayer().apply {
                    setAudioAttributes(
                        AudioAttributes.Builder()
                            .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .build()
                    )
                    setDataSource(source)
                    setOnPreparedListener { mp ->
                        _audioStatusMessage.value = "Reciting (Mishary Rashid Alafasy)"
                        mp.start()
                    }
                    setOnCompletionListener {
                        _playingAudioKey.value = null
                        _audioStatusMessage.value = null
                    }
                    setOnErrorListener { _, _, _ ->
                        _playingAudioKey.value = null
                        _audioStatusMessage.value = "Offline mode: connect or download audio for Qari stream"
                        true
                    }
                    prepareAsync()
                }
                mediaPlayer = player
            } catch (_: Exception) {
                _playingAudioKey.value = null
                _audioStatusMessage.value = "Audio unavailable offline unless downloaded"
            }
        }
    }

    fun downloadSurahAudioOffline(surahNumber: Int) {
        val surah = surahs.firstOrNull { it.number == surahNumber } ?: return
        viewModelScope.launch {
            _uiMessage.value = "Downloading ${surah.englishName} recitation..."
            var downloadedCount = 0
            withContext(Dispatchers.IO) {
                val dir = audioCacheDir()
                surah.ayahs.forEach { ayah ->
                    val target = File(dir, "${ayah.audioKey}.mp3")
                    if (!target.exists() || target.length() < 1024L) {
                        runCatching {
                            val url = URL("https://everyayah.com/data/Alafasy_128kbps/${ayah.audioKey}.mp3")
                            val conn = (url.openConnection() as HttpURLConnection).apply {
                                connectTimeout = 8000
                                readTimeout = 8000
                            }
                            if (conn.responseCode == 200) {
                                conn.inputStream.use { input ->
                                    FileOutputStream(target).use { output -> input.copyTo(output) }
                                }
                                downloadedCount++
                            }
                            conn.disconnect()
                        }
                    } else {
                        downloadedCount++
                    }
                }
            }
            refreshCachedAudioList()
            _uiMessage.value = if (downloadedCount > 0) {
                "${surah.englishName} audio saved for offline listening ($downloadedCount ayahs)"
            } else {
                "Unable to reach recitation server; check network connection"
            }
        }
    }

    fun speakArabicLetter(text: String) {
        if (ttsReady) {
            textToSpeech?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "qaida_${text.hashCode()}")
        } else {
            _uiMessage.value = "Pronounce: $text"
        }
    }

    private fun stopAudio() {
        runCatching {
            mediaPlayer?.stop()
            mediaPlayer?.release()
        }
        mediaPlayer = null
        _playingAudioKey.value = null
        _audioStatusMessage.value = null
    }

    private fun audioCacheDir(): File = File(appContext.filesDir, "quran_audio").apply { mkdirs() }

    private fun refreshCachedAudioList() {
        val files = audioCacheDir().listFiles()?.map { it.nameWithoutExtension }?.toSet() ?: emptySet()
        _cachedAudioKeys.value = files
    }

    // Preferences & Worship tools
    fun setTheme(theme: ThemePreference) = viewModelScope.launch { repo.setTheme(theme) }
    fun setFontScales(arabic: Float, translation: Float) = viewModelScope.launch { repo.setFontScales(arabic, translation) }
    fun setQuranScript(script: QuranScript) = viewModelScope.launch { repo.setQuranScript(script) }
    fun setTranslationLanguage(lang: TranslationLanguage) = viewModelScope.launch { repo.setTranslationLanguage(lang) }
    fun setHijriConfig(mode: HijriCalculationMode, offset: Int) = viewModelScope.launch { repo.setHijriConfig(mode, offset) }
    fun setHanafiAsr(enabled: Boolean) = viewModelScope.launch { repo.setHanafiAsr(enabled) }
    fun selectCity(cityId: String) = viewModelScope.launch { repo.setCity(cityId) }

    fun incrementTasbih(prefs: UserPreferences) {
        viewModelScope.launch {
            val next = if (prefs.tasbihCount + 1 > prefs.tasbihTarget) 1 else prefs.tasbihCount + 1
            repo.updateTasbih(next, prefs.tasbihTarget, prefs.tasbihPresetIndex)
        }
    }

    fun resetTasbih(prefs: UserPreferences) {
        viewModelScope.launch {
            repo.updateTasbih(0, prefs.tasbihTarget, prefs.tasbihPresetIndex)
        }
    }

    fun setTasbihTargetAndPreset(target: Int, presetIndex: Int, prefs: UserPreferences) {
        viewModelScope.launch {
            repo.updateTasbih(0, target, presetIndex)
        }
    }

    @Suppress("MissingPermission")
    fun detectCoarseLocation() {
        viewModelScope.launch {
            val locManager = appContext.getSystemService(Context.LOCATION_SERVICE) as LocationManager
            val loc = runCatching {
                locManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER)
                    ?: locManager.getLastKnownLocation(LocationManager.GPS_PROVIDER)
                    ?: locManager.getLastKnownLocation(LocationManager.PASSIVE_PROVIDER)
            }.getOrNull()

            if (loc != null) {
                repo.setGpsLocation("GPS (${String.format(Locale.US, "%.2f, %.2f", loc.latitude, loc.longitude)})", loc.latitude, loc.longitude)
                _uiMessage.value = "Updated prayer times & Qibla for your coordinates"
            } else {
                _uiMessage.value = "Location unavailable on emulator; select your city from the list"
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        stopAudio()
        stopCompass()
        textToSpeech?.shutdown()
    }
}
