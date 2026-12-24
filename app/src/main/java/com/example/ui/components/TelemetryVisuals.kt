package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.model.HistoryPoint
import com.example.model.PowerRailMode
import com.example.ui.theme.LocalSiliconPalette
import com.example.ui.theme.MonoMetricLarge
import com.example.ui.theme.MonoMetricSmall
import kotlin.math.PI
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin

val IntelBlue = Color(0xFF60A5FA)
val AmdRedOrange = Color(0xFFFB7185)
val AppleSlate = Color(0xFFCBD5E1)
val MediaTekGold = Color(0xFFFBBF24)
val SamsungIndigo = Color(0xFF818CF8)
val HuaweiCrimson = Color(0xFFF43F5E)

@Composable
fun CleanroomGridBackground(modifier: Modifier = Modifier) {
    val palette = LocalSiliconPalette.current
    val bgColor = MaterialTheme.colorScheme.background
    Canvas(modifier = modifier.fillMaxSize()) {
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(
                    bgColor,
                    Color(0xFF0C1426),
                    bgColor
                )
            )
        )
        val step = 36.dp.toPx()
        var x = 0f
        while (x < size.width) {
            drawLine(
                color = palette.gridLine.copy(alpha = 0.35f),
                start = Offset(x, 0f),
                end = Offset(x, size.height),
                strokeWidth = 1f
            )
            x += step
        }
        var y = 0f
        while (y < size.height) {
            drawLine(
                color = palette.gridLine.copy(alpha = 0.35f),
                start = Offset(0f, y),
                end = Offset(size.width, y),
                strokeWidth = 1f
            )
            y += step
        }
    }
}

@Composable
fun VitalMetricCard(
    label: String,
    valueText: String,
    subText: String,
    progress: Float,
    accentColor: Color,
    icon: ImageVector,
    isCritical: Boolean = false,
    modifier: Modifier = Modifier
) {
    val palette = LocalSiliconPalette.current
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween(420),
        label = "vital_progress"
    )
    val borderColor = if (isCritical) palette.crimson else palette.border

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.92f),
        border = BorderStroke(if (isCritical) 1.5.dp else 1.dp, borderColor)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accentColor,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                }
                if (isCritical) {
                    Text(
                        text = "ALERT",
                        style = MaterialTheme.typography.labelSmall,
                        color = palette.crimson
                    )
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = valueText,
                style = MonoMetricLarge,
                color = if (isCritical) palette.crimson else MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(6.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp))
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    drawRect(color = palette.gridLine)
                    drawRect(
                        color = accentColor,
                        size = size.copy(width = size.width * animatedProgress)
                    )
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = subText,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
    }
}

@Composable
fun PmicOscilloscopeCard(
    pmicHealth: Int,
    junctionTempC: Int,
    powerRailMode: PowerRailMode,
    modifier: Modifier = Modifier
) {
    val palette = LocalSiliconPalette.current
    val infiniteTransition = rememberInfiniteTransition(label = "oscilloscope_wave")
    val phase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = when (powerRailMode) {
                    PowerRailMode.CONSERVATIVE -> 2200
                    PowerRailMode.NOMINAL -> 1500
                    PowerRailMode.OVERDRIVE -> 850
                },
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "wave_phase"
    )

    val isDanger = pmicHealth <= 30 || junctionTempC >= 102
    val waveColor = when {
        isDanger -> palette.crimson
        powerRailMode == PowerRailMode.OVERDRIVE -> palette.amber
        else -> palette.cyan
    }
    val rippleAmplitude = when {
        isDanger -> 0.42f
        powerRailMode == PowerRailMode.OVERDRIVE -> 0.30f
        powerRailMode == PowerRailMode.NOMINAL -> 0.16f
        else -> 0.08f
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, if (isDanger) palette.crimson.copy(alpha = 0.8f) else palette.border)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "PMIC RAIL SCOPE · ${powerRailMode.voltageSpec}",
                    style = MaterialTheme.typography.labelMedium,
                    color = waveColor
                )
                Text(
                    text = "Tj ${junctionTempC}°C / 125°C",
                    style = MonoMetricSmall,
                    color = if (junctionTempC >= 100) palette.crimson else palette.amber
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .clip(RoundedCornerShape(8.dp))
            ) {
                drawRect(color = Color(0xFF060A12))
                val cols = 8
                for (i in 1 until cols) {
                    val x = size.width * i / cols
                    drawLine(
                        color = palette.gridLine.copy(alpha = 0.6f),
                        start = Offset(x, 0f),
                        end = Offset(x, size.height),
                        strokeWidth = 1f
                    )
                }
                val midY = size.height / 2f
                drawLine(
                    color = palette.gridLine,
                    start = Offset(0f, midY),
                    end = Offset(size.width, midY),
                    strokeWidth = 1f
                )

                val path = Path()
                val samples = 90
                val freq = if (isDanger) 7.5f else if (powerRailMode == PowerRailMode.OVERDRIVE) 5.5f else 3.5f
                for (i in 0..samples) {
                    val t = i.toFloat() / samples
                    val x = t * size.width
                    val harmonic = sin(t * freq * 2f * PI.toFloat() + phase) +
                        0.45f * sin(t * freq * 5.2f * PI.toFloat() - phase * 1.6f)
                    val y = midY + harmonic * (size.height * rippleAmplitude)
                    if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                }
                drawPath(
                    path = path,
                    color = waveColor.copy(alpha = 0.25f),
                    style = Stroke(width = 7f, cap = StrokeCap.Round)
                )
                drawPath(
                    path = path,
                    color = waveColor,
                    style = Stroke(width = 2.6f, cap = StrokeCap.Round)
                )
            }
        }
    }
}

@Composable
fun MultiSegmentShareBar(
    segments: List<Pair<Float, Color>>,
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(14.dp)
            .clip(RoundedCornerShape(7.dp))
    ) {
        val total = segments.sumOf { it.first.toDouble() }.toFloat().coerceAtLeast(1f)
        var startX = 0f
        segments.forEach { (value, color) ->
            val segWidth = (value.coerceAtLeast(0f) / total) * size.width
            drawRect(
                color = color,
                topLeft = Offset(startX, 0f),
                size = size.copy(width = segWidth)
            )
            startX += segWidth
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FourWayDataCenterChart(
    history: List<HistoryPoint>,
    modifier: Modifier = Modifier
) {
    val palette = LocalSiliconPalette.current
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, palette.border)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = "4-WAY DATA CENTER SHARE TRAJECTORY",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(6.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                LegendDot(label = "Qualcomm", color = palette.cyan)
                LegendDot(label = "Nvidia", color = palette.emerald)
                LegendDot(label = "Intel", color = IntelBlue)
                LegendDot(label = "AMD", color = AmdRedOrange)
            }
            Spacer(modifier = Modifier.height(10.dp))
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(126.dp)
            ) {
                listOf(0.25f, 0.50f, 0.75f).forEach { fraction ->
                    val y = size.height * (1f - fraction)
                    drawLine(
                        color = palette.gridLine,
                        start = Offset(0f, y),
                        end = Offset(size.width, y),
                        strokeWidth = 1f
                    )
                }

                if (history.size >= 2) {
                    val maxIdx = (history.size - 1).coerceAtLeast(1)
                    fun drawSeries(selector: (HistoryPoint) -> Float, color: Color, strokeW: Float) {
                        val path = Path()
                        history.forEachIndexed { idx, pt ->
                            val x = (idx.toFloat() / maxIdx) * size.width
                            val y = size.height * (1f - (selector(pt) / 100f).coerceIn(0f, 1f))
                            if (idx == 0) path.moveTo(x, y) else path.lineTo(x, y)
                        }
                        drawPath(path = path, color = color, style = Stroke(width = strokeW, cap = StrokeCap.Round))
                        val lastY = size.height * (1f - (selector(history.last()) / 100f).coerceIn(0f, 1f))
                        drawCircle(color = color, radius = 4.5f, center = Offset(size.width, lastY))
                    }
                    drawSeries({ it.amdDcShare }, AmdRedOrange, 2.5f)
                    drawSeries({ it.intelDcShare }, IntelBlue, 2.5f)
                    drawSeries({ it.nvidiaDcShare }, palette.emerald, 3.0f)
                    drawSeries({ it.qualcommDcShare }, palette.cyan, 3.8f)
                } else if (history.size == 1) {
                    val only = history.first()
                    val x = size.width * 0.1f
                    drawCircle(palette.cyan, 5f, Offset(x, size.height * (1f - only.qualcommDcShare / 100f)))
                    drawCircle(palette.emerald, 5f, Offset(x, size.height * (1f - only.nvidiaDcShare / 100f)))
                    drawCircle(IntelBlue, 5f, Offset(x, size.height * (1f - only.intelDcShare / 100f)))
                    drawCircle(AmdRedOrange, 5f, Offset(x, size.height * (1f - only.amdDcShare / 100f)))
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StockBenchmarkChart(
    history: List<HistoryPoint>,
    qcomIndex: Float,
    spxIndex: Float,
    ndxIndex: Float,
    modifier: Modifier = Modifier
) {
    val palette = LocalSiliconPalette.current
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, palette.border)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "STOCK BENCHMARK (BASE 100)",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "QCOM ${String.format("%.0f", qcomIndex)}",
                    style = MonoMetricSmall,
                    color = palette.cyan
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                LegendDot(label = "QCOM (${fmtPct(qcomIndex - 100f)})", color = palette.cyan)
                LegendDot(label = "Nasdaq 100 (${fmtPct(ndxIndex - 100f)})", color = palette.violet)
                LegendDot(label = "S&P 500 (${fmtPct(spxIndex - 100f)})", color = palette.amber)
            }
            Spacer(modifier = Modifier.height(10.dp))
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
            ) {
                val minVal = if (history.isEmpty()) 80f else {
                    history.minOf { min(it.qcomIndex, min(it.spxIndex, it.ndxIndex)) } * 0.92f
                }
                val maxVal = if (history.isEmpty()) 120f else {
                    max(
                        115f,
                        history.maxOf { max(it.qcomIndex, max(it.spxIndex, it.ndxIndex)) } * 1.06f
                    )
                }
                val range = (maxVal - minVal).coerceAtLeast(10f)

                listOf(0.25f, 0.50f, 0.75f).forEach { fraction ->
                    val y = size.height * (1f - fraction)
                    drawLine(
                        color = palette.gridLine,
                        start = Offset(0f, y),
                        end = Offset(size.width, y),
                        strokeWidth = 1f
                    )
                }

                if (history.size >= 2) {
                    val maxIdx = (history.size - 1).coerceAtLeast(1)
                    fun drawIdx(selector: (HistoryPoint) -> Float, color: Color, strokeW: Float) {
                        val path = Path()
                        history.forEachIndexed { idx, pt ->
                            val x = (idx.toFloat() / maxIdx) * size.width
                            val norm = ((selector(pt) - minVal) / range).coerceIn(0f, 1f)
                            val y = size.height * (1f - norm)
                            if (idx == 0) path.moveTo(x, y) else path.lineTo(x, y)
                        }
                        drawPath(path = path, color = color, style = Stroke(width = strokeW, cap = StrokeCap.Round))
                        val lastNorm = ((selector(history.last()) - minVal) / range).coerceIn(0f, 1f)
                        drawCircle(color = color, radius = 4.5f, center = Offset(size.width, size.height * (1f - lastNorm)))
                    }
                    drawIdx({ it.spxIndex }, palette.amber, 2.5f)
                    drawIdx({ it.ndxIndex }, palette.violet, 2.8f)
                    drawIdx({ it.qcomIndex }, palette.cyan, 3.8f)
                } else {
                    val y = size.height * 0.5f
                    drawCircle(palette.cyan, 5f, Offset(size.width * 0.1f, y))
                }
            }
        }
    }
}

private fun fmtPct(delta: Float): String {
    val sign = if (delta >= 0f) "+" else ""
    return "$sign${String.format("%.0f", delta)}%"
}

@Composable
fun LegendDot(label: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Canvas(modifier = Modifier.size(8.dp)) {
            drawCircle(color = color)
        }
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun ImpactTagChip(tag: String, modifier: Modifier = Modifier) {
    val palette = LocalSiliconPalette.current
    val isBad = (tag.contains("Singularity") && tag.startsWith("+")) ||
        (tag.contains("PMIC") && tag.startsWith("-")) ||
        (tag.contains("Clout") && tag.startsWith("-")) ||
        (tag.contains("°C") && tag.startsWith("+")) ||
        (tag.contains("HQ") && tag.startsWith("-")) ||
        (tag.contains("Stock") && tag.startsWith("-")) ||
        (tag.contains("BYD") && tag.startsWith("+")) ||
        (tag.contains("Huawei") && tag.startsWith("+")) ||
        (tag.contains("Auto/IoT") && tag.startsWith("-")) ||
        (tag.contains("Tariff") && tag.startsWith("+")) ||
        (tag.contains("MegaSpeed") && tag.startsWith("+")) ||
        (tag.contains("Russian") && tag.startsWith("+")) ||
        (tag.contains("Trump") && tag.startsWith("-")) ||
        (tag.contains("DC") && tag.startsWith("-"))

    val isGood = (tag.contains("PMIC") && tag.startsWith("+")) ||
        (tag.contains("Clout") && tag.startsWith("+")) ||
        (tag.contains("DC") && tag.startsWith("+")) ||
        (tag.contains("Pivot") && tag.startsWith("+")) ||
        (tag.contains("Singularity") && tag.startsWith("-")) ||
        (tag.contains("Cristy") && tag.startsWith("-")) ||
        (tag.contains("°C") && tag.startsWith("-")) ||
        (tag.contains("HQ") && tag.startsWith("+")) ||
        (tag.contains("Stock") && tag.startsWith("+")) ||
        (tag.contains("BYD") && tag.startsWith("-")) ||
        (tag.contains("Auto/IoT") && tag.startsWith("+")) ||
        (tag.contains("Tariff") && tag.startsWith("-")) ||
        (tag.contains("China Lim") && tag.startsWith("-")) ||
        (tag.contains("MegaSpeed") && tag.startsWith("-")) ||
        (tag.contains("Russian") && tag.startsWith("-")) ||
        (tag.contains("Trump") && tag.startsWith("+")) ||
        (tag.contains("Nvidia") && tag.startsWith("-")) ||
        (tag.contains("Intel") && tag.startsWith("-")) ||
        (tag.contains("AMD") && tag.startsWith("-")) ||
        tag.contains("Irvin") ||
        tag.contains("Paul") ||
        tag.contains("XP")

    val bg = when {
        isBad -> palette.crimsonContainer
        isGood -> palette.cyanContainer
        else -> palette.amberContainer
    }
    val fg = when {
        isBad -> palette.crimson
        isGood -> palette.cyan
        else -> palette.amber
    }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(6.dp),
        color = bg
    ) {
        Text(
            text = tag,
            style = MaterialTheme.typography.labelSmall,
            color = fg,
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
        )
    }
}
