package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.local.QuranBookmarkEntity
import com.example.data.local.UserPreferences
import com.example.model.ArabicQaidaLetter
import com.example.model.QuranScript
import com.example.model.QuranSurah
import com.example.model.QuranicRoot
import com.example.model.TajweedRule
import com.example.model.TranslationLanguage
import com.example.model.UrduResource
import com.example.ui.components.ArabicText
import com.example.ui.components.IslamicGeometricHeader
import com.example.ui.components.UrduRtlText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuranAndArabicScreen(
    prefs: UserPreferences,
    surahs: List<QuranSurah>,
    bookmarks: List<QuranBookmarkEntity>,
    qaidaLetters: List<ArabicQaidaLetter>,
    tajweedRules: List<TajweedRule>,
    quranicRoots: List<QuranicRoot>,
    urduResources: List<UrduResource>,
    onOpenSurah: (Int) -> Unit,
    onToggleSurahKhatam: (Int) -> Unit,
    onSpeakArabic: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var activeTab by remember { mutableIntStateOf(0) } // 0 = Al-Quran, 1 = Arabic Qaida, 2 = Urdu & Books
    var selectedLetter by remember { mutableStateOf<ArabicQaidaLetter?>(null) }
    var rootQuery by remember { mutableStateOf("") }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                IslamicGeometricHeader(
                    title = when (activeTab) {
                        0 -> "Al-Quran al-Karim"
                        1 -> "Arabic Qaida & Tajweed"
                        else -> "Urdu & Islamic Books"
                    },
                    arabicSubtitle = when (activeTab) {
                        0 -> "الْقُرْآنُ الْكَرِيمُ"
                        1 -> "الْقَاعِدَةُ النُّورَانِيَّةُ وَالتَّجْوِيدُ"
                        else -> "اردو تراجم و اسلامی کتب"
                    },
                    subtitle = when (activeTab) {
                        0 -> "Uthmani & Indo-Pak scripts, word-by-word meanings, Tafsir, and Qari audio."
                        1 -> "Tap letters for phonetics & Makharij, learn Tajweed, and explore Quranic roots."
                        else -> "Authentic Right-to-Left Urdu translations, Bayan reflections, and classical books."
                    }
                )
            }

            item {
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    SegmentedButton(
                        selected = activeTab == 0,
                        onClick = { activeTab = 0 },
                        shape = SegmentedButtonDefaults.itemShape(0, 3),
                        modifier = Modifier.testTag("tab_quran")
                    ) { Text("Al-Quran") }
                    SegmentedButton(
                        selected = activeTab == 1,
                        onClick = { activeTab = 1 },
                        shape = SegmentedButtonDefaults.itemShape(1, 3),
                        modifier = Modifier.testTag("tab_arabic")
                    ) { Text("Arabic Qaida") }
                    SegmentedButton(
                        selected = activeTab == 2,
                        onClick = { activeTab = 2 },
                        shape = SegmentedButtonDefaults.itemShape(2, 3),
                        modifier = Modifier.testTag("tab_urdu")
                    ) { Text("Urdu & Books") }
                }
            }

            when (activeTab) {
                0 -> {
                    // Khatam Progress & Streak Banner
                    item {
                        val khatamProgress = if (surahs.isEmpty()) 0f else prefs.completedSurahs.size.toFloat() / surahs.size
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Khatam Progress (${prefs.completedSurahs.size}/${surahs.size} Surahs)",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            Icons.Filled.LocalFireDepartment,
                                            contentDescription = "Reading streak",
                                            tint = MaterialTheme.colorScheme.secondary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = "${prefs.readingStreakDays}d streak",
                                            style = MaterialTheme.typography.labelLarge
                                        )
                                    }
                                }
                                LinearProgressIndicator(
                                    progress = { khatamProgress },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(8.dp)
                                )
                            }
                        }
                    }

                    if (bookmarks.isNotEmpty()) {
                        item {
                            Text("Bookmarked Ayahs", style = MaterialTheme.typography.titleMedium)
                            Spacer(modifier = Modifier.height(6.dp))
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(bookmarks, key = { "${it.surahNumber}_${it.ayahNumber}" }) { bm ->
                                    AssistChip(
                                        onClick = { onOpenSurah(bm.surahNumber) },
                                        label = { Text("${bm.surahName} : ${bm.ayahNumber}") },
                                        leadingIcon = {
                                            Icon(Icons.Filled.Bookmark, contentDescription = null, modifier = Modifier.size(16.dp))
                                        }
                                    )
                                }
                            }
                        }
                    }

                    items(surahs, key = { it.number }) { surah ->
                        val isCompleted = prefs.completedSurahs.contains(surah.number.toString())
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onOpenSurah(surah.number) }
                                .testTag("surah_card_${surah.number}")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(42.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = "${surah.number}",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.onPrimary
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = "${surah.englishName} (${surah.meaning})", style = MaterialTheme.typography.titleMedium)
                                    Text(
                                        text = "${surah.revelationPlace} • Juz ${surah.juzNumber} • ${surah.totalAyahsInMushaf} Ayahs",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                ArabicText(text = surah.arabicName, fontSizeSp = 20f, color = MaterialTheme.colorScheme.primary)
                                Spacer(modifier = Modifier.width(8.dp))
                                IconButton(
                                    onClick = { onToggleSurahKhatam(surah.number) },
                                    modifier = Modifier.testTag("khatam_toggle_${surah.number}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = "Mark Surah read in Khatam",
                                        tint = if (isCompleted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                                    )
                                }
                            }
                        }
                    }
                }

                1 -> {
                    // Arabic Qaida Alphabet
                    item {
                        Text("Interactive Qaida Alphabet (Tap for Sound & Makhraj)", style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        Box(modifier = Modifier.height(320.dp)) {
                            LazyVerticalGrid(
                                columns = GridCells.Adaptive(76.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.fillMaxSize()
                            ) {
                                items(qaidaLetters, key = { it.name }) { item ->
                                    val active = selectedLetter == item
                                    Card(
                                        shape = RoundedCornerShape(14.dp),
                                        colors = CardDefaults.cardColors(
                                            containerColor = if (active) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
                                        ),
                                        modifier = Modifier
                                            .clickable {
                                                selectedLetter = item
                                                onSpeakArabic(item.exampleWord)
                                            }
                                            .testTag("qaida_${item.name}")
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 10.dp, horizontal = 4.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            ArabicText(text = item.letter, fontSizeSp = 26f, textAlign = TextAlign.Center)
                                            Text(item.name, style = MaterialTheme.typography.labelSmall)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    selectedLetter?.let { letter ->
                        item {
                            Card(
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text("${letter.name} (${letter.transliteration})", style = MaterialTheme.typography.titleMedium)
                                        Text("Makhraj: ${letter.makhraj}", style = MaterialTheme.typography.bodyMedium)
                                        Text("Example: ${letter.exampleWord} — ${letter.exampleMeaning}", style = MaterialTheme.typography.labelLarge)
                                    }
                                    IconButton(onClick = { onSpeakArabic(letter.exampleWord) }) {
                                        Icon(Icons.Filled.VolumeUp, contentDescription = "Pronounce letter")
                                    }
                                }
                            }
                        }
                    }

                    // Tajweed Basics
                    item {
                        Text("Tajweed Essentials", style = MaterialTheme.typography.titleMedium)
                    }
                    items(tajweedRules, key = { it.title }) { rule ->
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(rule.title, style = MaterialTheme.typography.titleMedium)
                                    ArabicText(text = rule.arabicTerm, fontSizeSp = 19f, color = MaterialTheme.colorScheme.secondary)
                                }
                                Text(rule.description, style = MaterialTheme.typography.bodyMedium)
                                ArabicText(text = rule.exampleArabic, fontSizeSp = 20f, color = MaterialTheme.colorScheme.primary)
                                Text(rule.exampleNote, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }

                    // Root-Word Lookup
                    item {
                        Text("Quranic Root-Word Lookup", style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = rootQuery,
                            onValueChange = { rootQuery = it },
                            placeholder = { Text("Search root or meaning (e.g. Mercy, Peace, Patience)") },
                            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("root_search_field")
                        )
                    }

                    val matchedRoots = quranicRoots.filter {
                        rootQuery.isBlank() ||
                            it.coreMeaning.contains(rootQuery, ignoreCase = true) ||
                            it.root.contains(rootQuery) ||
                            it.derivedWords.any { w -> w.contains(rootQuery, ignoreCase = true) }
                    }
                    items(matchedRoots, key = { it.root }) { r ->
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(r.coreMeaning, style = MaterialTheme.typography.titleMedium)
                                    ArabicText(text = r.root, fontSizeSp = 20f, color = MaterialTheme.colorScheme.primary)
                                }
                                Text(r.derivedWords.joinToString("  •  "), style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }

                2 -> {
                    items(urduResources, key = { it.id }) { res ->
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "${res.category} • ${res.durationOrPages}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                    UrduRtlText(
                                        text = res.authorOrSource,
                                        fontSizeSp = 13f,
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.widthIn(max = 180.dp)
                                    )
                                }
                                UrduRtlText(text = res.titleUrdu, fontSizeSp = 19f, fontWeight = FontWeight.Bold)
                                Text(res.titleEnglish, style = MaterialTheme.typography.titleMedium)
                                UrduRtlText(text = res.bodyUrdu, fontSizeSp = 17f)
                                Text(
                                    text = res.reflectionEnglish,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SurahReaderScreen(
    surah: QuranSurah,
    prefs: UserPreferences,
    bookmarks: List<QuranBookmarkEntity>,
    playingAudioKey: String?,
    audioStatusMessage: String?,
    cachedAudioKeys: Set<String>,
    onBack: () -> Unit,
    onScriptChange: (QuranScript) -> Unit,
    onLanguageChange: (TranslationLanguage) -> Unit,
    onFontScaleChange: (Float, Float) -> Unit,
    onToggleBookmark: (Int, Int, String, Boolean) -> Unit,
    onPlayPauseAyah: (String) -> Unit,
    onDownloadSurahAudio: (Int) -> Unit
) {
    var pageViewMode by remember { mutableStateOf(false) }
    var showFontControls by remember { mutableStateOf(false) }
    val expandedTafsir = remember { mutableStateOf<Int?>(null) }
    val expandedWords = remember { mutableStateOf<Int?>(null) }

    val allAyahsCached = surah.ayahs.all { cachedAudioKeys.contains(it.audioKey) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("${surah.englishName} (${surah.arabicName})", maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("surah_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = { onDownloadSurahAudio(surah.number) },
                        modifier = Modifier.testTag("surah_download_audio")
                    ) {
                        Icon(
                            imageVector = if (allAyahsCached) Icons.Filled.DownloadDone else Icons.Filled.CloudDownload,
                            contentDescription = "Download Surah Audio Offline",
                            tint = if (allAyahsCached) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Reader Controls
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(QuranScript.entries) { script ->
                                FilterChip(
                                    selected = prefs.quranScript == script,
                                    onClick = { onScriptChange(script) },
                                    label = { Text(script.label) }
                                )
                            }
                            item {
                                FilterChip(
                                    selected = pageViewMode,
                                    onClick = { pageViewMode = !pageViewMode },
                                    label = { Text(if (pageViewMode) "Page View" else "Verse View") }
                                )
                            }
                            item {
                                FilterChip(
                                    selected = showFontControls,
                                    onClick = { showFontControls = !showFontControls },
                                    label = { Text("Font Size") }
                                )
                            }
                        }

                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(TranslationLanguage.entries) { lang ->
                                FilterChip(
                                    selected = prefs.translationLanguage == lang,
                                    onClick = { onLanguageChange(lang) },
                                    label = { Text(lang.label) }
                                )
                            }
                        }

                        AnimatedVisibility(visible = showFontControls) {
                            Column {
                                Text("Arabic Size (${(prefs.arabicFontScale * 100).toInt()}%)", style = MaterialTheme.typography.labelSmall)
                                Slider(
                                    value = prefs.arabicFontScale,
                                    onValueChange = { onFontScaleChange(it, prefs.translationFontScale) },
                                    valueRange = 0.8f..1.5f
                                )
                                Text("Translation Size (${(prefs.translationFontScale * 100).toInt()}%)", style = MaterialTheme.typography.labelSmall)
                                Slider(
                                    value = prefs.translationFontScale,
                                    onValueChange = { onFontScaleChange(prefs.arabicFontScale, it) },
                                    valueRange = 0.85f..1.4f
                                )
                            }
                        }

                        audioStatusMessage?.let { msg ->
                            Text(
                                text = msg,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            if (pageViewMode) {
                // Flowing Mushaf Page View
                item {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            val combinedArabic = surah.ayahs.joinToString("  ۝  ") { ayah ->
                                val text = if (prefs.quranScript == QuranScript.UTHMANI) ayah.uthmaniText else ayah.indoPakText
                                "$text (${ayah.numberInSurah})"
                            }
                            ArabicText(
                                text = combinedArabic,
                                fontSizeSp = 24f * prefs.arabicFontScale,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            } else {
                items(surah.ayahs, key = { it.numberInSurah }) { ayah ->
                    val isBookmarked = bookmarks.any {
                        it.surahNumber == surah.number && it.ayahNumber == ayah.numberInSurah
                    }
                    val isPlaying = playingAudioKey == ayah.audioKey
                    val arabicBody = if (prefs.quranScript == QuranScript.UTHMANI) ayah.uthmaniText else ayah.indoPakText
                    val translationBody = when (prefs.translationLanguage) {
                        TranslationLanguage.ENGLISH -> ayah.englishTranslation
                        TranslationLanguage.URDU -> ayah.urduTranslation
                        TranslationLanguage.BENGALI -> ayah.bengaliTranslation
                    }

                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = MaterialTheme.colorScheme.primaryContainer
                                ) {
                                    Text(
                                        text = "${surah.number}:${ayah.numberInSurah}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                Row {
                                    IconButton(
                                        onClick = { onPlayPauseAyah(ayah.audioKey) },
                                        modifier = Modifier.testTag("play_ayah_${ayah.numberInSurah}")
                                    ) {
                                        Icon(
                                            imageVector = if (isPlaying) Icons.Filled.Stop else Icons.Filled.PlayArrow,
                                            contentDescription = "Play Ayah Recitation",
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                    IconButton(
                                        onClick = {
                                            onToggleBookmark(surah.number, ayah.numberInSurah, surah.englishName, isBookmarked)
                                        },
                                        modifier = Modifier.testTag("bookmark_ayah_${ayah.numberInSurah}")
                                    ) {
                                        Icon(
                                            imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                                            contentDescription = "Bookmark Ayah",
                                            tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }

                            ArabicText(
                                text = arabicBody,
                                fontSizeSp = 25f * prefs.arabicFontScale,
                                modifier = Modifier.fillMaxWidth()
                            )

                            Text(
                                text = ayah.transliteration,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )

                            if (prefs.translationLanguage == TranslationLanguage.URDU) {
                                UrduRtlText(
                                    text = translationBody,
                                    fontSizeSp = 17f * prefs.translationFontScale
                                )
                            } else {
                                Text(
                                    text = translationBody,
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        fontSize = MaterialTheme.typography.bodyLarge.fontSize * prefs.translationFontScale
                                    )
                                )
                            }

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(
                                    onClick = {
                                        expandedWords.value = if (expandedWords.value == ayah.numberInSurah) null else ayah.numberInSurah
                                    }
                                ) {
                                    Text("Word-by-Word")
                                }
                                OutlinedButton(
                                    onClick = {
                                        expandedTafsir.value = if (expandedTafsir.value == ayah.numberInSurah) null else ayah.numberInSurah
                                    }
                                ) {
                                    Text("Tafsir")
                                }
                            }

                            AnimatedVisibility(visible = expandedWords.value == ayah.numberInSurah) {
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    ayah.wordByWord.forEach { w ->
                                        Surface(
                                            shape = RoundedCornerShape(12.dp),
                                            color = MaterialTheme.colorScheme.surface
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                                horizontalAlignment = Alignment.CenterHorizontally
                                            ) {
                                                ArabicText(text = w.arabic, fontSizeSp = 18f, textAlign = TextAlign.Center)
                                                Text(w.transliteration, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                                Text(
                                                    text = if (prefs.translationLanguage == TranslationLanguage.URDU) w.urdu else w.english,
                                                    style = MaterialTheme.typography.labelSmall
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            AnimatedVisibility(visible = expandedTafsir.value == ayah.numberInSurah) {
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = "Tafsir Reflection: ${ayah.tafsirNote}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
