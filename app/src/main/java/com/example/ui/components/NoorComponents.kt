package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.AmiriFamily
import com.example.ui.theme.UrduNastaliqFamily

@Composable
fun IslamicGeometricHeader(
    title: String,
    arabicSubtitle: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val surfaceTop = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        tonalElevation = 2.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            primary.copy(alpha = 0.14f),
                            surfaceTop,
                            secondary.copy(alpha = 0.10f)
                        )
                    )
                )
        ) {
            Canvas(
                modifier = Modifier
                    .matchParentSize()
            ) {
                val starRadius = 64.dp.toPx()
                val center = Offset(size.width - starRadius * 0.7f, starRadius * 0.65f)
                val path = Path()
                for (i in 0 until 8) {
                    val angle = Math.toRadians((i * 45).toDouble())
                    val nextAngle = Math.toRadians(((i + 2) * 45).toDouble())
                    val x1 = center.x + (starRadius * kotlin.math.cos(angle)).toFloat()
                    val y1 = center.y + (starRadius * kotlin.math.sin(angle)).toFloat()
                    val x2 = center.x + (starRadius * kotlin.math.cos(nextAngle)).toFloat()
                    val y2 = center.y + (starRadius * kotlin.math.sin(nextAngle)).toFloat()
                    if (i % 2 == 0) {
                        path.moveTo(x1, y1)
                        path.lineTo(x2, y2)
                    }
                }
                drawCircle(
                    color = secondary.copy(alpha = 0.14f),
                    radius = starRadius * 0.85f,
                    center = center,
                    style = Stroke(width = 1.5.dp.toPx())
                )
                drawCircle(
                    color = primary.copy(alpha = 0.10f),
                    radius = starRadius * 0.52f,
                    center = center,
                    style = Stroke(width = 1.2.dp.toPx())
                )
            }

            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 18.dp)
            ) {
                ArabicText(
                    text = arabicSubtitle,
                    fontSizeSp = 18f,
                    color = secondary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun ArabicText(
    text: String,
    modifier: Modifier = Modifier,
    fontSizeSp: Float = 22f,
    color: Color = MaterialTheme.colorScheme.onSurface,
    textAlign: TextAlign = TextAlign.End
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Text(
            text = text,
            modifier = modifier,
            fontFamily = AmiriFamily,
            fontSize = fontSizeSp.sp,
            lineHeight = (fontSizeSp * 1.7f).sp,
            color = color,
            textAlign = textAlign
        )
    }
}

@Composable
fun UrduRtlText(
    text: String,
    modifier: Modifier = Modifier,
    fontSizeSp: Float = 17f,
    color: Color = MaterialTheme.colorScheme.onSurface,
    fontWeight: FontWeight = FontWeight.Normal
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Text(
            text = text,
            modifier = modifier.fillMaxWidth(),
            fontFamily = UrduNastaliqFamily,
            fontWeight = fontWeight,
            fontSize = fontSizeSp.sp,
            lineHeight = (fontSizeSp * 2.0f).sp,
            color = color,
            textAlign = TextAlign.Start
        )
    }
}

@Composable
fun OrnamentalDivider(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Box(
            modifier = Modifier
                .size(8.dp)
                .background(MaterialTheme.colorScheme.secondary, shape = RoundedCornerShape(2.dp))
        )
        Spacer(modifier = Modifier.width(10.dp))
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
        )
    }
}
