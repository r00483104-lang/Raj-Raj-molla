package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightHaramainScheme = lightColorScheme(
    primary = MadinahEmerald,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD2ECE3),
    onPrimaryContainer = DeepSanctuaryGreen,
    secondary = KiswahGold,
    onSecondary = Color.White,
    secondaryContainer = SoftGoldContainer,
    onSecondaryContainer = Color(0xFF4B370C),
    tertiary = EmeraldAccent,
    onTertiary = Color.White,
    background = AlabasterMarble,
    onBackground = SlateInk,
    surface = AlabasterMarble,
    onSurface = SlateInk,
    surfaceVariant = WarmParchment,
    onSurfaceVariant = MutedOliveInk,
    surfaceContainerLow = WarmParchment,
    surfaceContainer = SoftSandCard,
    outline = OutlineLight,
    error = TerracottaWarm
)

private val DarkHaramainScheme = darkColorScheme(
    primary = MintCrescent,
    onPrimary = DeepSanctuaryGreen,
    primaryContainer = Color(0xFF11473A),
    onPrimaryContainer = Color(0xFFBCEEE0),
    secondary = MoonlitGold,
    onSecondary = Color(0xFF332506),
    secondaryContainer = DarkGoldContainer,
    onSecondaryContainer = SoftGoldContainer,
    tertiary = Color(0xFF7AD2BA),
    onTertiary = DeepSanctuaryGreen,
    background = NightHaramainBg,
    onBackground = IvoryText,
    surface = NightSurface,
    onSurface = IvoryText,
    surfaceVariant = NightCard,
    onSurfaceVariant = SoftSageText,
    surfaceContainerLow = NightSurface,
    surfaceContainer = NightCard,
    outline = OutlineDark,
    error = Color(0xFFE88D7C)
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun NoorHaramainTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkHaramainScheme else LightHaramainScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
