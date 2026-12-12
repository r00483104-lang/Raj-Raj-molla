package com.example.ui.screens

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.local.UserPreferences
import com.example.model.AdhkarItem
import com.example.model.CityLocation
import com.example.model.HijriCalculationMode
import com.example.model.HijriDate
import com.example.model.PrayerTimesResult
import com.example.ui.components.ArabicText
import com.example.ui.components.IslamicGeometricHeader
import com.example.ui.components.UrduRtlText
import com.example.util.HijriCalendarEngine
import com.example.util.PrayerTimesEngine
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HijriAndToolsScreen(
    initialSubTab: Int,
    prefs: UserPreferences,
    hijriToday: HijriDate,
    activeCity: CityLocation,
    prayerTimes: PrayerTimesResult,
    compassAzimuth: Float,
    hasCompassSensor: Boolean,
    tasbihPresets: List<Pair<String, String>>,
    adhkarList: List<AdhkarItem>,
    onStartCompass: () -> Unit,
    onStopCompass: () -> Unit,
    onHijriConfigChange: (HijriCalculationMode, Int) -> Unit,
    onSelectCity: (String) -> Unit,
    onRequestLocation: () -> Unit,
    onToggleHanafiAsr: (Boolean) -> Unit,
    onIncrementTasbih: () -> Unit,
    onResetTasbih: () -> Unit,
    onSelectTasbihConfig: (Int, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var activeTab by remember { mutableIntStateOf(initialSubTab.coerceIn(0, 2)) }
    LaunchedEffect(initialSubTab) {
        activeTab = initialSubTab.coerceIn(0, 2)
    }

    var viewHijriYear by remember(hijriToday) { mutableIntStateOf(hijriToday.year) }
    var viewHijriMonth by remember(hijriToday) { mutableIntStateOf(hijriToday.month) }
    var showCityPicker by remember { mutableStateOf(false) }

    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) onRequestLocation()
    }

    DisposableEffect(activeTab) {
        if (activeTab == 1) onStartCompass()
        onDispose { onStopCompass() }
    }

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
                        0 -> "Multi-Mode Hijri Calendar"
                        1 -> "Prayer Times & Qibla"
                        else -> "Digital Tasbih & Adhkar"
                    },
                    arabicSubtitle = when (activeTab) {
                        0 -> "${hijriToday.day} ${hijriToday.monthArabic} ${hijriToday.year} هـ"
                        1 -> "إِنَّ الصَّلَاةَ كَانَتْ عَلَى الْمُؤْمِنِينَ كِتَابًا مَّوْقُوتًا"
                        else -> "أَلَا بِذِكْرِ اللَّهِ تَطْمَئِنُّ الْقُلُوبُ"
                    },
                    subtitle = when (activeTab) {
                        0 -> "Dual Hijri-Gregorian calendar with sighting modes, -1/0/+1 adjustment, and fasting highlights."
                        1 -> "Astronomical prayer schedule and Great-Circle Qibla direction toward the Holy Kaaba."
                        else -> "Mindful Tasbih counter with categorized morning, evening, and post-Salah Adhkar."
                    }
                )
            }

            item {
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    SegmentedButton(
                        selected = activeTab == 0,
                        onClick = { activeTab = 0 },
                        shape = SegmentedButtonDefaults.itemShape(0, 3),
                        modifier = Modifier.testTag("tab_hijri_calendar")
                    ) { Text("Hijri") }
                    SegmentedButton(
                        selected = activeTab == 1,
                        onClick = { activeTab = 1 },
                        shape = SegmentedButtonDefaults.itemShape(1, 3),
                        modifier = Modifier.testTag("tab_prayer_qibla")
                    ) { Text("Prayer & Qibla") }
                    SegmentedButton(
                        selected = activeTab == 2,
                        onClick = { activeTab = 2 },
                        shape = SegmentedButtonDefaults.itemShape(2, 3),
                        modifier = Modifier.testTag("tab_tasbih_adhkar")
                    ) { Text("Tasbih") }
                }
            }

            when (activeTab) {
                0 -> {
                    // Mode & -1/0/+1 Day Offset Controls
                    item {
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Calculation & Sighting Mode", style = MaterialTheme.typography.titleMedium)
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(HijriCalculationMode.entries) { mode ->
                                        FilterChip(
                                            selected = prefs.hijriMode == mode,
                                            onClick = { onHijriConfigChange(mode, prefs.hijriDayOffset) },
                                            label = { Text(mode.label) }
                                        )
                                    }
                                }
                                Text(
                                    text = prefs.hijriMode.description,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text("Local Crescent Adjustment", style = MaterialTheme.typography.titleMedium)
                                        Text("Match your local community sighting (-1 / 0 / +1 day)", style = MaterialTheme.typography.labelSmall)
                                    }
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        IconButton(
                                            onClick = { onHijriConfigChange(prefs.hijriMode, (prefs.hijriDayOffset - 1).coerceIn(-1, 1)) },
                                            modifier = Modifier.testTag("hijri_offset_minus")
                                        ) {
                                            Icon(Icons.Filled.Remove, contentDescription = "Minus 1 day")
                                        }
                                        Text(
                                            text = if (prefs.hijriDayOffset > 0) "+${prefs.hijriDayOffset}" else "${prefs.hijriDayOffset}",
                                            style = MaterialTheme.typography.titleMedium,
                                            modifier = Modifier.padding(horizontal = 6.dp)
                                        )
                                        IconButton(
                                            onClick = { onHijriConfigChange(prefs.hijriMode, (prefs.hijriDayOffset + 1).coerceIn(-1, 1)) },
                                            modifier = Modifier.testTag("hijri_offset_plus")
                                        ) {
                                            Icon(Icons.Filled.Add, contentDescription = "Plus 1 day")
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // 12-Month Hijri Calendar Grid
                    item {
                        val (monthName, monthArabic) = HijriCalendarEngine.hijriMonths[viewHijriMonth - 1]
                        val isSacred = viewHijriMonth in HijriCalendarEngine.sacredMonths
                        val totalDays = HijriCalendarEngine.daysInHijriMonth(viewHijriYear, viewHijriMonth)
                        val firstGregorian = HijriCalendarEngine.hijriToGregorian(viewHijriYear, viewHijriMonth, 1, prefs.hijriMode, prefs.hijriDayOffset)
                        val startDayOfWeek = firstGregorian.get(Calendar.DAY_OF_WEEK) - 1 // 0=Sun..6=Sat
                        val gregFmt = SimpleDateFormat("d MMM", Locale.US)

                        Card(
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    IconButton(
                                        onClick = {
                                            if (viewHijriMonth == 1) {
                                                viewHijriMonth = 12
                                                viewHijriYear -= 1
                                            } else viewHijriMonth -= 1
                                        },
                                        modifier = Modifier.testTag("hijri_prev_month")
                                    ) {
                                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Previous Hijri Month")
                                    }
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text("$monthName $viewHijriYear AH", style = MaterialTheme.typography.titleLarge)
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            ArabicText(text = monthArabic, fontSizeSp = 17f, color = MaterialTheme.colorScheme.secondary)
                                            if (isSacred) {
                                                Spacer(modifier = Modifier.width(8.dp))
                                                Surface(
                                                    shape = RoundedCornerShape(50),
                                                    color = MaterialTheme.colorScheme.secondaryContainer
                                                ) {
                                                    Text(
                                                        "Sacred Month",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                                    )
                                                }
                                            }
                                        }
                                    }
                                    IconButton(
                                        onClick = {
                                            if (viewHijriMonth == 12) {
                                                viewHijriMonth = 1
                                                viewHijriYear += 1
                                            } else viewHijriMonth += 1
                                        },
                                        modifier = Modifier.testTag("hijri_next_month")
                                    ) {
                                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = "Next Hijri Month")
                                    }
                                }

                                // Weekday Header
                                Row(modifier = Modifier.fillMaxWidth()) {
                                    listOf("Su", "Mo*", "Tu", "We", "Th*", "Fr", "Sa").forEach { d ->
                                        Text(
                                            text = d,
                                            modifier = Modifier.weight(1f),
                                            textAlign = TextAlign.Center,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (d.endsWith("*")) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                // Calendar Weeks
                                val totalCells = startDayOfWeek + totalDays
                                val weeks = (totalCells + 6) / 7
                                for (w in 0 until weeks) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        for (d in 0 until 7) {
                                            val cellIdx = w * 7 + d
                                            val hDay = cellIdx - startDayOfWeek + 1
                                            if (hDay in 1..totalDays) {
                                                val gregCal = (firstGregorian.clone() as Calendar).apply {
                                                    add(Calendar.DAY_OF_MONTH, hDay - 1)
                                                }
                                                val isToday = viewHijriYear == hijriToday.year &&
                                                    viewHijriMonth == hijriToday.month &&
                                                    hDay == hijriToday.day
                                                val isWhiteDay = HijriCalendarEngine.isAyyamAlBeed(hDay)
                                                val hasEvent = HijriCalendarEngine.getEventsForHijriDate(viewHijriMonth, hDay).isNotEmpty()

                                                Surface(
                                                    shape = RoundedCornerShape(10.dp),
                                                    color = when {
                                                        isToday -> MaterialTheme.colorScheme.primary
                                                        hasEvent -> MaterialTheme.colorScheme.secondaryContainer
                                                        isWhiteDay -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                                                        else -> MaterialTheme.colorScheme.surface
                                                    },
                                                    modifier = Modifier
                                                        .weight(1f)
                                                        .height(48.dp)
                                                ) {
                                                    Column(
                                                        modifier = Modifier.fillMaxSize(),
                                                        horizontalAlignment = Alignment.CenterHorizontally,
                                                        verticalArrangement = Arrangement.Center
                                                    ) {
                                                        Text(
                                                            text = "$hDay",
                                                            style = MaterialTheme.typography.labelLarge,
                                                            color = if (isToday) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                                        )
                                                        Text(
                                                            text = gregFmt.format(gregCal.time).substringBefore(" "),
                                                            style = MaterialTheme.typography.labelSmall,
                                                            color = if (isToday) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f) else MaterialTheme.colorScheme.onSurfaceVariant
                                                        )
                                                    }
                                                }
                                            } else {
                                                Spacer(modifier = Modifier.weight(1f))
                                            }
                                        }
                                    }
                                }

                                Text(
                                    text = "Legend: Highlighted = Today / Milestones • Pale Green = Ayyam al-Beed (13–15) • * = Sunnah Mon/Thu fasts",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    // Key Events for this Hijri Month (plus all upcoming highlights)
                    item {
                        Text("Islamic Milestones & Fasting Days", style = MaterialTheme.typography.titleMedium)
                    }
                    val monthEvents = HijriCalendarEngine.keyIslamicEvents.filter { it.hijriMonth == viewHijriMonth }
                        .ifEmpty { HijriCalendarEngine.keyIslamicEvents }
                    items(monthEvents, key = { "${it.hijriMonth}_${it.hijriDay}_${it.title}" }) { ev ->
                        val (mName, _) = HijriCalendarEngine.hijriMonths[ev.hijriMonth - 1]
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("${ev.hijriDay} $mName", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                                    Text(ev.category, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                }
                                Text(ev.title, style = MaterialTheme.typography.titleMedium)
                                Text(ev.description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }

                1 -> {
                    // Location & Prayer Times Card
                    item {
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("${activeCity.name}, ${activeCity.country}", style = MaterialTheme.typography.titleLarge)
                                        Text(
                                            "Next Prayer: ${prayerTimes.nextPrayerName} at ${prayerTimes.nextPrayerTime}",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }

                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedButton(
                                        onClick = { showCityPicker = true },
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("select_city_button")
                                    ) {
                                        Icon(Icons.Filled.LocationOn, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Select City")
                                    }
                                    Button(
                                        onClick = { locationPermissionLauncher.launch(Manifest.permission.ACCESS_COARSE_LOCATION) },
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("use_gps_button")
                                    ) {
                                        Icon(Icons.Filled.MyLocation, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Use GPS")
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("Hanafi Asr Shadow Method (2x)", style = MaterialTheme.typography.bodyMedium)
                                    Switch(checked = prefs.hanafiAsr, onCheckedChange = onToggleHanafiAsr)
                                }

                                val rows = listOf(
                                    "Fajr" to prayerTimes.fajr,
                                    "Sunrise" to prayerTimes.sunrise,
                                    "Dhuhr" to prayerTimes.dhuhr,
                                    "Asr" to prayerTimes.asr,
                                    "Maghrib" to prayerTimes.maghrib,
                                    "Isha" to prayerTimes.isha
                                )
                                rows.forEach { (name, time) ->
                                    val isNext = name == prayerTimes.nextPrayerName
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = if (isNext) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 14.dp, vertical = 10.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Text(name, style = MaterialTheme.typography.titleMedium)
                                            Text(time, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Qibla Compass Card
                    item {
                        val qiblaBearing = prayerTimes.qiblaBearingDegrees.toFloat()
                        val needleRotation = qiblaBearing - compassAzimuth
                        val primaryColor = MaterialTheme.colorScheme.primary
                        val secondaryColor = MaterialTheme.colorScheme.secondary
                        val ringColor = MaterialTheme.colorScheme.outline

                        Card(
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text("Qibla Direction Finder", style = MaterialTheme.typography.titleLarge)
                                Text(
                                    text = "Kaaba Bearing from ${activeCity.name}: ${String.format(Locale.US, "%.1f", qiblaBearing)}° from True North",
                                    style = MaterialTheme.typography.bodyMedium,
                                    textAlign = TextAlign.Center
                                )

                                Box(
                                    modifier = Modifier.size(210.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Canvas(modifier = Modifier.fillMaxSize()) {
                                        val r = size.minDimension / 2f
                                        drawCircle(
                                            color = ringColor.copy(alpha = 0.35f),
                                            radius = r - 8.dp.toPx(),
                                            style = Stroke(width = 3.dp.toPx())
                                        )
                                        drawCircle(
                                            color = primaryColor.copy(alpha = 0.08f),
                                            radius = r - 12.dp.toPx()
                                        )
                                        rotate(degrees = needleRotation) {
                                            val arrowPath = Path().apply {
                                                moveTo(center.x, center.y - r + 24.dp.toPx())
                                                lineTo(center.x - 14.dp.toPx(), center.y + 16.dp.toPx())
                                                lineTo(center.x, center.y + 4.dp.toPx())
                                                lineTo(center.x + 14.dp.toPx(), center.y + 16.dp.toPx())
                                                close()
                                            }
                                            drawPath(arrowPath, color = primaryColor)
                                            drawLine(
                                                color = secondaryColor,
                                                start = Offset(center.x, center.y),
                                                end = Offset(center.x, center.y + r - 34.dp.toPx()),
                                                strokeWidth = 4.dp.toPx(),
                                                cap = StrokeCap.Round
                                            )
                                        }
                                        drawCircle(color = secondaryColor, radius = 8.dp.toPx())
                                    }
                                    Text(
                                        text = "N",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.secondary,
                                        modifier = Modifier
                                            .align(Alignment.TopCenter)
                                            .padding(top = 12.dp)
                                    )
                                }

                                Text(
                                    text = if (hasCompassSensor) {
                                        "Rotate device flat; live heading ${compassAzimuth.toInt()}°"
                                    } else {
                                        "Static bearing displayed (compass sensor unavailable on this device)"
                                    },
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }

                2 -> {
                    // Digital Tasbih Counter
                    item {
                        val haptic = LocalHapticFeedback.current
                        val preset = tasbihPresets.getOrElse(prefs.tasbihPresetIndex) { tasbihPresets.first() }
                        val progress = (prefs.tasbihCount.toFloat() / prefs.tasbihTarget.coerceAtLeast(1)).coerceIn(0f, 1f)
                        val primaryColor = MaterialTheme.colorScheme.primary
                        val trackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)

                        Card(
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                ArabicText(text = preset.first, fontSizeSp = 26f, color = MaterialTheme.colorScheme.primary, textAlign = TextAlign.Center)
                                Text(preset.second, style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center)

                                Box(
                                    modifier = Modifier
                                        .size(190.dp)
                                        .clip(CircleShape)
                                        .clickable {
                                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                            onIncrementTasbih()
                                        }
                                        .testTag("tasbih_tap_pad"),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Canvas(modifier = Modifier.fillMaxSize()) {
                                        val stroke = 12.dp.toPx()
                                        drawCircle(color = trackColor, style = Stroke(width = stroke))
                                        drawArc(
                                            color = primaryColor,
                                            startAngle = -90f,
                                            sweepAngle = progress * 360f,
                                            useCenter = false,
                                            style = Stroke(width = stroke, cap = StrokeCap.Round)
                                        )
                                    }
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(
                                            text = "${prefs.tasbihCount}",
                                            style = MaterialTheme.typography.displaySmall,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Text(
                                            text = "of ${prefs.tasbihTarget} • Tap",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    listOf(33, 99, 100).forEach { target ->
                                        FilterChip(
                                            selected = prefs.tasbihTarget == target,
                                            onClick = { onSelectTasbihConfig(target, prefs.tasbihPresetIndex) },
                                            label = { Text("$target") }
                                        )
                                    }
                                    OutlinedButton(
                                        onClick = onResetTasbih,
                                        modifier = Modifier.testTag("tasbih_reset_button")
                                    ) {
                                        Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Reset")
                                    }
                                }

                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(tasbihPresets.indices.toList()) { idx ->
                                        FilterChip(
                                            selected = prefs.tasbihPresetIndex == idx,
                                            onClick = { onSelectTasbihConfig(prefs.tasbihTarget, idx) },
                                            label = { Text(tasbihPresets[idx].second.substringBefore(" (")) }
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Daily Adhkar & Duas
                    item {
                        Text("Categorized Daily Adhkar & Duas", style = MaterialTheme.typography.titleMedium)
                    }
                    items(adhkarList, key = { it.id }) { dhikr ->
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(dhikr.category, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                    Text("${dhikr.repeatCount}x", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                }
                                Text(dhikr.title, style = MaterialTheme.typography.titleMedium)
                                ArabicText(text = dhikr.arabic, fontSizeSp = 21f, modifier = Modifier.fillMaxWidth())
                                Text(dhikr.transliteration, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
                                Text(dhikr.translation, style = MaterialTheme.typography.bodyMedium)
                                UrduRtlText(text = dhikr.urduTranslation, fontSizeSp = 15f, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text("Source: ${dhikr.reference}", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                }
            }
        }
    }

    if (showCityPicker) {
        ModalBottomSheet(onDismissRequest = { showCityPicker = false }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Select City for Prayer Times & Qibla", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(4.dp))
                LazyColumn(
                    modifier = Modifier.height(340.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    items(PrayerTimesEngine.presetCities, key = { it.id }) { city ->
                        val selected = city.id == activeCity.id
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onSelectCity(city.id)
                                    showCityPicker = false
                                }
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("${city.name}, ${city.country}", style = MaterialTheme.typography.titleMedium)
                                Text(city.timeZoneId, style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                }
            }
        }
    }
}
