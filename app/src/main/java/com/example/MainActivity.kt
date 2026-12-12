package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.local.ThemePreference
import com.example.ui.screens.GalleryScreen
import com.example.ui.screens.HijriAndToolsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PhotoDetailScreen
import com.example.ui.screens.QuranAndArabicScreen
import com.example.ui.screens.SettingsSheet
import com.example.ui.screens.SurahReaderScreen
import com.example.ui.screens.TalimAndSunnahScreen
import com.example.ui.screens.TalimLessonDetailScreen
import com.example.ui.theme.NoorHaramainTheme
import com.example.ui.viewmodel.NoorViewModel

object Routes {
    const val HOME = "home"
    const val GALLERY = "gallery"
    const val TALIM = "talim"
    const val QURAN = "quran"
    const val HIJRI = "hijri"
    const val PHOTO_DETAIL = "photo_detail/{photoId}"
    const val LESSON_DETAIL = "lesson_detail/{lessonId}"
    const val SURAH_READER = "surah_reader/{surahNumber}"

    fun photoDetail(photoId: String) = "photo_detail/$photoId"
    fun lessonDetail(lessonId: String) = "lesson_detail/$lessonId"
    fun surahReader(surahNumber: Int) = "surah_reader/$surahNumber"
}

private data class NavDestination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NoorHaramainApp()
        }
    }
}

@Composable
fun NoorHaramainApp(viewModel: NoorViewModel = viewModel()) {
    val prefs by viewModel.preferences.collectAsStateWithLifecycle()
    val photoStates by viewModel.photoStates.collectAsStateWithLifecycle()
    val sunnahChecks by viewModel.sunnahChecks.collectAsStateWithLifecycle()
    val quranBookmarks by viewModel.quranBookmarks.collectAsStateWithLifecycle()
    val talimProgress by viewModel.talimProgress.collectAsStateWithLifecycle()
    val playingAudioKey by viewModel.playingAudioKey.collectAsStateWithLifecycle()
    val audioStatusMessage by viewModel.audioStatusMessage.collectAsStateWithLifecycle()
    val cachedAudioKeys by viewModel.cachedAudioKeys.collectAsStateWithLifecycle()
    val uiMessage by viewModel.uiMessage.collectAsStateWithLifecycle()
    val compassAzimuth by viewModel.compassAzimuth.collectAsStateWithLifecycle()
    val hasCompassSensor by viewModel.hasCompassSensor.collectAsStateWithLifecycle()

    val isDark = when (prefs.themePreference) {
        ThemePreference.SYSTEM -> isSystemInDarkTheme()
        ThemePreference.LIGHT -> false
        ThemePreference.DARK -> true
    }

    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }
    var showSettingsSheet by remember { mutableStateOf(false) }
    var hijriInitialSubTab by remember { mutableIntStateOf(0) }
    val context = LocalContext.current

    LaunchedEffect(uiMessage) {
        uiMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.clearUiMessage()
        }
    }

    val topDestinations = remember {
        listOf(
            NavDestination(Routes.HOME, "Home", Icons.Filled.Home, Icons.Outlined.Home, "nav_home"),
            NavDestination(Routes.GALLERY, "Haramain", Icons.Filled.PhotoLibrary, Icons.Outlined.PhotoLibrary, "nav_gallery"),
            NavDestination(Routes.TALIM, "Talim", Icons.Filled.AutoStories, Icons.Outlined.AutoStories, "nav_talim"),
            NavDestination(Routes.QURAN, "Quran", Icons.Filled.MenuBook, Icons.Outlined.MenuBook, "nav_quran"),
            NavDestination(Routes.HIJRI, "Hijri", Icons.Filled.CalendarMonth, Icons.Outlined.CalendarMonth, "nav_hijri")
        )
    }

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showTopLevelNav = currentRoute in topDestinations.map { it.route }

    NoorHaramainTheme(darkTheme = isDark) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavRail = maxWidth >= 600.dp

            Scaffold(
                snackbarHost = { SnackbarHost(snackbarHostState) },
                contentWindowInsets = WindowInsets.safeDrawing,
                bottomBar = {
                    if (showTopLevelNav && !useNavRail) {
                        NavigationBar {
                            topDestinations.forEach { dest ->
                                val selected = currentRoute == dest.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = {
                                        if (dest.route == Routes.HIJRI) hijriInitialSubTab = 0
                                        navController.navigate(dest.route) {
                                            popUpTo(Routes.HOME) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label
                                        )
                                    },
                                    label = { Text(dest.label) },
                                    modifier = Modifier.testTag(dest.testTag)
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (showTopLevelNav && useNavRail) {
                        NavigationRail {
                            topDestinations.forEach { dest ->
                                val selected = currentRoute == dest.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = {
                                        if (dest.route == Routes.HIJRI) hijriInitialSubTab = 0
                                        navController.navigate(dest.route) {
                                            popUpTo(Routes.HOME) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label
                                        )
                                    },
                                    label = { Text(dest.label) },
                                    modifier = Modifier.testTag(dest.testTag)
                                )
                            }
                        }
                    }

                    NavHost(
                        navController = navController,
                        startDestination = Routes.HOME,
                        modifier = Modifier.weight(1f)
                    ) {
                        composable(Routes.HOME) {
                            val hijriToday = viewModel.todayHijri(prefs)
                            val activeCity = viewModel.activeCity(prefs)
                            val prayerTimes = viewModel.computePrayerTimes(prefs)
                            val sunnahDone = viewModel.sunnahItems.count { sunnahChecks[it.id] == true }

                            HomeScreen(
                                prefs = prefs,
                                hijriToday = hijriToday,
                                city = activeCity,
                                prayerTimes = prayerTimes,
                                featuredPhotos = listOf(
                                    viewModel.galleryPhotos[0],
                                    viewModel.galleryPhotos[7],
                                    viewModel.galleryPhotos[4],
                                    viewModel.galleryPhotos[10]
                                ),
                                dailyLesson = viewModel.talimLessons.first(),
                                dailySunnah = viewModel.sunnahItems.first(),
                                sunnahDoneCount = sunnahDone,
                                sunnahTotalCount = viewModel.sunnahItems.size,
                                onOpenSettings = { showSettingsSheet = true },
                                onNavigateGallery = { navController.navigate(Routes.GALLERY) },
                                onOpenPhoto = { id -> navController.navigate(Routes.photoDetail(id)) },
                                onNavigateTalim = { navController.navigate(Routes.TALIM) },
                                onNavigateQuran = { navController.navigate(Routes.QURAN) },
                                onNavigateHijriTools = { subTab ->
                                    hijriInitialSubTab = subTab
                                    navController.navigate(Routes.HIJRI)
                                }
                            )
                        }

                        composable(Routes.GALLERY) {
                            GalleryScreen(
                                photos = viewModel.galleryPhotos,
                                photoStates = photoStates,
                                onToggleFavorite = viewModel::togglePhotoFavorite,
                                onOpenPhoto = { id -> navController.navigate(Routes.photoDetail(id)) }
                            )
                        }

                        composable(
                            route = Routes.PHOTO_DETAIL,
                            arguments = listOf(navArgument("photoId") { type = NavType.StringType })
                        ) { entry ->
                            val photoId = entry.arguments?.getString("photoId")
                            val photo = viewModel.galleryPhotos.firstOrNull { it.id == photoId }
                                ?: viewModel.galleryPhotos.first()
                            val state = photoStates[photo.id]
                            PhotoDetailScreen(
                                photo = photo,
                                isFavorite = state?.isFavorite == true,
                                isOfflineSaved = state?.isSavedOffline == true,
                                onBack = { navController.popBackStack() },
                                onToggleFavorite = { viewModel.togglePhotoFavorite(photo.id) },
                                onToggleOfflineSave = { viewModel.togglePhotoOfflineSave(photo) },
                                onShare = { viewModel.sharePhoto(context, photo) },
                                onSetWallpaper = { viewModel.setAsWallpaper(photo) }
                            )
                        }

                        composable(Routes.TALIM) {
                            TalimAndSunnahScreen(
                                lessons = viewModel.talimLessons,
                                talimProgress = talimProgress,
                                sunnahItems = viewModel.sunnahItems,
                                sunnahChecks = sunnahChecks,
                                onOpenLesson = { id -> navController.navigate(Routes.lessonDetail(id)) },
                                onToggleSunnah = viewModel::toggleSunnahCheck
                            )
                        }

                        composable(
                            route = Routes.LESSON_DETAIL,
                            arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
                        ) { entry ->
                            val lessonId = entry.arguments?.getString("lessonId")
                            val lesson = viewModel.talimLessons.firstOrNull { it.id == lessonId }
                                ?: viewModel.talimLessons.first()
                            TalimLessonDetailScreen(
                                lesson = lesson,
                                onBack = { navController.popBackStack() },
                                onComplete = { viewModel.markTalimCompleted(lesson.id) },
                                onSubmitQuiz = { score, total -> viewModel.saveTalimQuizResult(lesson.id, score, total) }
                            )
                        }

                        composable(Routes.QURAN) {
                            QuranAndArabicScreen(
                                prefs = prefs,
                                surahs = viewModel.surahs,
                                bookmarks = quranBookmarks,
                                qaidaLetters = viewModel.qaidaLetters,
                                tajweedRules = viewModel.tajweedRules,
                                quranicRoots = viewModel.quranicRoots,
                                urduResources = viewModel.urduResources,
                                onOpenSurah = { num -> navController.navigate(Routes.surahReader(num)) },
                                onToggleSurahKhatam = viewModel::toggleSurahKhatam,
                                onSpeakArabic = viewModel::speakArabicLetter
                            )
                        }

                        composable(
                            route = Routes.SURAH_READER,
                            arguments = listOf(navArgument("surahNumber") { type = NavType.IntType })
                        ) { entry ->
                            val surahNum = entry.arguments?.getInt("surahNumber") ?: 1
                            val surah = viewModel.surahs.firstOrNull { it.number == surahNum }
                                ?: viewModel.surahs.first()
                            SurahReaderScreen(
                                surah = surah,
                                prefs = prefs,
                                bookmarks = quranBookmarks,
                                playingAudioKey = playingAudioKey,
                                audioStatusMessage = audioStatusMessage,
                                cachedAudioKeys = cachedAudioKeys,
                                onBack = { navController.popBackStack() },
                                onScriptChange = viewModel::setQuranScript,
                                onLanguageChange = viewModel::setTranslationLanguage,
                                onFontScaleChange = viewModel::setFontScales,
                                onToggleBookmark = viewModel::toggleBookmark,
                                onPlayPauseAyah = viewModel::playOrPauseAyah,
                                onDownloadSurahAudio = viewModel::downloadSurahAudioOffline
                            )
                        }

                        composable(Routes.HIJRI) {
                            val hijriToday = viewModel.todayHijri(prefs)
                            val activeCity = viewModel.activeCity(prefs)
                            val prayerTimes = viewModel.computePrayerTimes(prefs)
                            HijriAndToolsScreen(
                                initialSubTab = hijriInitialSubTab,
                                prefs = prefs,
                                hijriToday = hijriToday,
                                activeCity = activeCity,
                                prayerTimes = prayerTimes,
                                compassAzimuth = compassAzimuth,
                                hasCompassSensor = hasCompassSensor,
                                tasbihPresets = viewModel.tasbihPresets,
                                adhkarList = viewModel.adhkarList,
                                onStartCompass = viewModel::startCompass,
                                onStopCompass = viewModel::stopCompass,
                                onHijriConfigChange = viewModel::setHijriConfig,
                                onSelectCity = viewModel::selectCity,
                                onRequestLocation = viewModel::detectCoarseLocation,
                                onToggleHanafiAsr = viewModel::setHanafiAsr,
                                onIncrementTasbih = { viewModel.incrementTasbih(prefs) },
                                onResetTasbih = { viewModel.resetTasbih(prefs) },
                                onSelectTasbihConfig = { target, preset -> viewModel.setTasbihTargetAndPreset(target, preset, prefs) }
                            )
                        }
                    }
                }
            }

            if (showSettingsSheet) {
                SettingsSheet(
                    prefs = prefs,
                    onDismiss = { showSettingsSheet = false },
                    onThemeChange = viewModel::setTheme,
                    onFontScaleChange = viewModel::setFontScales
                )
            }
        }
    }
}
