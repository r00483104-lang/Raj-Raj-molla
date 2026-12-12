package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.data.local.ThemePreference
import com.example.data.local.UserPreferences

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsSheet(
    prefs: UserPreferences,
    onDismiss: () -> Unit,
    onThemeChange: (ThemePreference) -> Unit,
    onFontScaleChange: (Float, Float) -> Unit
) {
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text("Appearance & Reading Comfort", style = MaterialTheme.typography.headlineSmall)

            Text("Theme Mode", style = MaterialTheme.typography.titleMedium)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ThemePreference.entries.forEach { mode ->
                    FilterChip(
                        selected = prefs.themePreference == mode,
                        onClick = { onThemeChange(mode) },
                        label = { Text(mode.name.lowercase().replaceFirstChar { it.uppercase() }) }
                    )
                }
            }

            Text("Arabic Script Size (${(prefs.arabicFontScale * 100).toInt()}%)", style = MaterialTheme.typography.titleMedium)
            Slider(
                value = prefs.arabicFontScale,
                onValueChange = { onFontScaleChange(it, prefs.translationFontScale) },
                valueRange = 0.8f..1.5f
            )

            Text("Translation Size (${(prefs.translationFontScale * 100).toInt()}%)", style = MaterialTheme.typography.titleMedium)
            Slider(
                value = prefs.translationFontScale,
                onValueChange = { onFontScaleChange(prefs.arabicFontScale, it) },
                valueRange = 0.85f..1.4f
            )

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Authenticity & Trust Standards", style = MaterialTheme.typography.titleMedium)
                    Text(
                        "All Quranic texts follow standard Uthmani and Indo-Pak orthography. Hadith citations reference Sahih al-Bukhari, Sahih Muslim, Sunan Abi Dawud, and Jami' at-Tirmidhi. Madhhab notes honor scholarly diversity across the four Sunni schools.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Spacer(modifier = Modifier.height(18.dp))
        }
    }
}
