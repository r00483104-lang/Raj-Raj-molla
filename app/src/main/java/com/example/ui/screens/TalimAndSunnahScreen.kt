package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.TalimProgressEntity
import com.example.model.SunnahCategory
import com.example.model.SunnahItem
import com.example.model.TalimLesson
import com.example.model.TalimTrack
import com.example.ui.components.ArabicText
import com.example.ui.components.IslamicGeometricHeader
import com.example.ui.components.UrduRtlText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TalimAndSunnahScreen(
    lessons: List<TalimLesson>,
    talimProgress: Map<String, TalimProgressEntity>,
    sunnahItems: List<SunnahItem>,
    sunnahChecks: Map<String, Boolean>,
    onOpenLesson: (String) -> Unit,
    onToggleSunnah: (String, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var activeTab by remember { mutableIntStateOf(0) } // 0 = Deeni Talim, 1 = Sunnah Tarika
    var selectedTrack by remember { mutableStateOf<TalimTrack?>(null) }
    var selectedSunnahCategory by remember { mutableStateOf<SunnahCategory?>(null) }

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
                    title = if (activeTab == 0) "Madinah & Deeni Talim" else "Sunnah Tarika & Practice",
                    arabicSubtitle = if (activeTab == 0) "طلب العلم فريضة" else "لَقَدْ كَانَ لَكُمْ فِي رَسُولِ اللَّهِ أُسْوَةٌ حَسَنَةٌ",
                    subtitle = if (activeTab == 0) {
                        "Structured Seerah, Sahabah, Aqeedah, Fiqh, and Akhlaq learning tracks."
                    } else {
                        "Actionable Prophetic habits with Duas, benefits, and gentle daily checklist."
                    }
                )
            }

            item {
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    SegmentedButton(
                        selected = activeTab == 0,
                        onClick = { activeTab = 0 },
                        shape = SegmentedButtonDefaults.itemShape(0, 2),
                        modifier = Modifier.testTag("tab_deeni_talim")
                    ) {
                        Text("Deeni Talim")
                    }
                    SegmentedButton(
                        selected = activeTab == 1,
                        onClick = { activeTab = 1 },
                        shape = SegmentedButtonDefaults.itemShape(1, 2),
                        modifier = Modifier.testTag("tab_sunnah_tarika")
                    ) {
                        Text("Sunnah Tarika")
                    }
                }
            }

            if (activeTab == 0) {
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = selectedTrack == null,
                                onClick = { selectedTrack = null },
                                label = { Text("All Tracks") }
                            )
                        }
                        items(TalimTrack.entries) { track ->
                            FilterChip(
                                selected = selectedTrack == track,
                                onClick = { selectedTrack = if (selectedTrack == track) null else track },
                                label = { Text(track.label) }
                            )
                        }
                    }
                }

                val filteredLessons = lessons.filter { selectedTrack == null || it.track == selectedTrack }
                items(filteredLessons, key = { it.id }) { lesson ->
                    val progress = talimProgress[lesson.id]
                    TalimLessonCard(
                        lesson = lesson,
                        progress = progress,
                        onClick = { onOpenLesson(lesson.id) }
                    )
                }
            } else {
                // Gentle Sunnah Checklist Banner
                item {
                    val completedCount = sunnahItems.count { sunnahChecks[it.id] == true }
                    val ratio = if (sunnahItems.isEmpty()) 0f else completedCount.toFloat() / sunnahItems.size
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Gentle Daily Sunnah Checklist",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Text(
                                    text = "$completedCount / ${sunnahItems.size}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            LinearProgressIndicator(
                                progress = { ratio },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Build steady habits with peace—even one sincere Sunnah a day brings barakah.",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                            )
                        }
                    }
                }

                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = selectedSunnahCategory == null,
                                onClick = { selectedSunnahCategory = null },
                                label = { Text("All Situations") }
                            )
                        }
                        items(SunnahCategory.entries) { cat ->
                            FilterChip(
                                selected = selectedSunnahCategory == cat,
                                onClick = { selectedSunnahCategory = if (selectedSunnahCategory == cat) null else cat },
                                label = { Text(cat.label) }
                            )
                        }
                    }
                }

                val filteredSunnah = sunnahItems.filter {
                    selectedSunnahCategory == null || it.category == selectedSunnahCategory
                }
                items(filteredSunnah, key = { it.id }) { item ->
                    val checked = sunnahChecks[item.id] == true
                    SunnahExpandableCard(
                        item = item,
                        isChecked = checked,
                        onToggleCheck = { onToggleSunnah(item.id, checked) }
                    )
                }
            }
        }
    }
}

@Composable
private fun TalimLessonCard(
    lesson: TalimLesson,
    progress: TalimProgressEntity?,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("talim_card_${lesson.id}")
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Text(
                        text = "${lesson.track.label} • ${lesson.level}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                if (progress?.isCompleted == true) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = "Completed",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (progress.totalQuizQuestions > 0) "Quiz ${progress.bestQuizScore}/${progress.totalQuizQuestions}" else "Completed",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                } else {
                    Text(
                        text = "${lesson.durationMinutes} min",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Text(text = lesson.title, style = MaterialTheme.typography.titleLarge)
            UrduRtlText(text = lesson.urduTitle, fontSizeSp = 15f, color = MaterialTheme.colorScheme.secondary)
            Text(
                text = lesson.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun SunnahExpandableCard(
    item: SunnahItem,
    isChecked: Boolean,
    onToggleCheck: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("sunnah_card_${item.id}")
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = isChecked,
                    onCheckedChange = { onToggleCheck() },
                    modifier = Modifier.testTag("sunnah_check_${item.id}")
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.category.label.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(text = item.title, style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = item.subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = { expanded = !expanded }) {
                    Icon(
                        imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                        contentDescription = if (expanded) "Collapse" else "Expand"
                    )
                }
            }

            AnimatedVisibility(visible = expanded) {
                Column(
                    modifier = Modifier.padding(top = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("Step-by-Step Guidance", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                    item.steps.forEachIndexed { idx, step ->
                        Text("${idx + 1}. $step", style = MaterialTheme.typography.bodyMedium)
                    }

                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            ArabicText(text = item.duaArabic, fontSizeSp = 21f, modifier = Modifier.fillMaxWidth())
                            Text(
                                text = item.duaTransliteration,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(text = item.duaEnglish, style = MaterialTheme.typography.bodyMedium)
                            UrduRtlText(text = item.duaUrdu, fontSizeSp = 15f, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }

                    Text(
                        text = "Benefit: ${item.practicalBenefit}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Reference: ${item.hadithReference}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TalimLessonDetailScreen(
    lesson: TalimLesson,
    onBack: () -> Unit,
    onComplete: () -> Unit,
    onSubmitQuiz: (Int, Int) -> Unit
) {
    var showUrdu by remember { mutableStateOf(false) }
    val selectedAnswers = remember { mutableStateMapOf<Int, Int>() }
    var quizSubmitted by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(lesson.track.label, maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("lesson_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { showUrdu = !showUrdu }, modifier = Modifier.testTag("lesson_urdu_toggle")) {
                        Icon(Icons.Filled.Translate, contentDescription = "Toggle Urdu Summary")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "${lesson.track.label} • ${lesson.level} • ${lesson.durationMinutes} min",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.secondary
            )
            Text(text = lesson.title, style = MaterialTheme.typography.headlineMedium)
            UrduRtlText(text = lesson.urduTitle, fontSizeSp = 18f, color = MaterialTheme.colorScheme.primary)

            AnimatedVisibility(visible = showUrdu) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text("Urdu Summary (اردو خلاصہ)", style = MaterialTheme.typography.labelMedium)
                        Spacer(modifier = Modifier.height(6.dp))
                        UrduRtlText(text = lesson.urduSummary, fontSizeSp = 17f)
                    }
                }
            }

            lesson.contentParagraphs.forEach { para ->
                Text(text = para, style = MaterialTheme.typography.bodyLarge)
            }

            lesson.madhhabNote?.let { note ->
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                        Icon(Icons.Filled.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(text = note, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }

            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Key Takeaways", style = MaterialTheme.typography.titleMedium)
                    lesson.keyTakeaways.forEach { takeaway ->
                        Text("• $takeaway", style = MaterialTheme.typography.bodyMedium)
                    }
                    Text(
                        text = "Verified Source: ${lesson.referenceCitation}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // Interactive Quiz Section
            if (lesson.quiz.isNotEmpty()) {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Quiz, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Check Understanding", style = MaterialTheme.typography.titleMedium)
                        }
                        lesson.quiz.forEachIndexed { qIndex, q ->
                            Text("${qIndex + 1}. ${q.question}", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                            q.options.forEachIndexed { optIndex, optText ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { if (!quizSubmitted) selectedAnswers[qIndex] = optIndex },
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    RadioButton(
                                        selected = selectedAnswers[qIndex] == optIndex,
                                        onClick = { if (!quizSubmitted) selectedAnswers[qIndex] = optIndex }
                                    )
                                    Text(optText, style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                            if (quizSubmitted) {
                                val correct = selectedAnswers[qIndex] == q.correctIndex
                                Text(
                                    text = (if (correct) "Correct: " else "Note: ") + q.explanation,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (correct) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                                )
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = {
                                    val score = lesson.quiz.indices.count { idx ->
                                        selectedAnswers[idx] == lesson.quiz[idx].correctIndex
                                    }
                                    quizSubmitted = true
                                    onSubmitQuiz(score, lesson.quiz.size)
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("lesson_submit_quiz")
                            ) {
                                Text(if (quizSubmitted) "Submitted" else "Submit Quiz")
                            }
                            OutlinedButton(
                                onClick = onComplete,
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Mark Read")
                            }
                        }
                    }
                }
            }
        }
    }
}
