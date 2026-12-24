package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class SiliconPalette(
    val cyan: Color = SignalCyan,
    val cyanContainer: Color = SignalCyanContainer,
    val amber: Color = PmicAmber,
    val amberContainer: Color = PmicAmberContainer,
    val crimson: Color = ThermalCrimson,
    val crimsonContainer: Color = ThermalCrimsonContainer,
    val emerald: Color = NvidiaEmerald,
    val emeraldContainer: Color = NvidiaEmeraldContainer,
    val violet: Color = SingularityViolet,
    val violetContainer: Color = SingularityVioletContainer,
    val border: Color = TraceBorder,
    val gridLine: Color = TraceGridLine,
    val elevatedSurface: Color = ElevatedDie
)

val LocalSiliconPalette = staticCompositionLocalOf { SiliconPalette() }

private val SiliconDarkColorScheme = darkColorScheme(
    primary = SignalCyan,
    onPrimary = WaferObsidian,
    primaryContainer = SignalCyanContainer,
    onPrimaryContainer = SignalCyan,
    secondary = PmicAmber,
    onSecondary = WaferObsidian,
    secondaryContainer = PmicAmberContainer,
    onSecondaryContainer = PmicAmber,
    tertiary = SingularityViolet,
    onTertiary = InkPrimary,
    tertiaryContainer = SingularityVioletContainer,
    onTertiaryContainer = SingularityViolet,
    background = WaferObsidian,
    onBackground = InkPrimary,
    surface = DeepSilicon,
    onSurface = InkPrimary,
    surfaceVariant = SlateDie,
    onSurfaceVariant = InkSecondary,
    outline = TraceBorder,
    outlineVariant = TraceGridLine,
    error = ThermalCrimson,
    onError = InkPrimary,
    errorContainer = ThermalCrimsonContainer,
    onErrorContainer = ThermalCrimson
)

@Composable
fun SiliconAscentTheme(
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(LocalSiliconPalette provides SiliconPalette()) {
        MaterialTheme(
            colorScheme = SiliconDarkColorScheme,
            typography = Typography,
            content = content
        )
    }
}
