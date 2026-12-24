package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ActionBurst
import com.example.model.BurstStyle
import com.example.model.TauntCharacter
import com.example.ui.theme.MonoMetricSmall
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.exp
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.random.Random

private data class BurstPalette(
    val primary: Color,
    val secondary: Color,
    val accent: Color,
    val tag: String,
    val durationSec: Float
)

private fun paletteFor(style: BurstStyle): BurstPalette = when (style) {
    BurstStyle.THERMAL_SURGE -> BurstPalette(Color(0xFFF59E0B), Color(0xFFEF4444), Color(0xFF22D3EE), "THERMAL SURGE", 2.15f)
    BurstStyle.BOARDROOM_CLASH -> BurstPalette(Color(0xFFFDE047), Color(0xFFF59E0B), Color(0xFF22D3EE), "BOARDROOM SHOCK", 2.20f)
    BurstStyle.HYPERSCALE_NOVA -> BurstPalette(Color(0xFF22D3EE), Color(0xFF10B981), Color(0xFFF8FAFC), "HYPERSCALE NOVA", 2.20f)
    BurstStyle.MOBILE_STRIKE -> BurstPalette(Color(0xFF22D3EE), Color(0xFFEC4899), Color(0xFFF59E0B), "MOBILE BLITZ", 2.10f)
    BurstStyle.AUTO_TURBO -> BurstPalette(Color(0xFF10B981), Color(0xFFF59E0B), Color(0xFF22D3EE), "EV TURBO BOOST", 2.15f)
    BurstStyle.SINGULARITY_RIFT -> BurstPalette(Color(0xFFA855F7), Color(0xFF22D3EE), Color(0xFFEC4899), "SINGULARITY RIFT", 2.30f)
    BurstStyle.TRADE_SHIELD -> BurstPalette(Color(0xFFF59E0B), Color(0xFF3B82F6), Color(0xFFEF4444), "TRADE IMPACT", 2.20f)
    BurstStyle.SEISMIC_QUAKE -> BurstPalette(Color(0xFFEF4444), Color(0xFFF97316), Color(0xFFFDE047), "SEISMIC JOLT", 2.30f)
    BurstStyle.ESPIONAGE_ALERT -> BurstPalette(Color(0xFFEF4444), Color(0xFFA855F7), Color(0xFF22D3EE), "ESPIONAGE ALERT", 2.55f)
    BurstStyle.GALA_FIREWORKS -> BurstPalette(Color(0xFFFDE047), Color(0xFFEC4899), Color(0xFF22D3EE), "VIP GALA POP", 2.20f)
    BurstStyle.FOUNDER_ULTIMATE -> BurstPalette(Color(0xFFFDE047), Color(0xFF22D3EE), Color(0xFF10B981), "FOUNDER ULTIMATE", 2.50f)
    BurstStyle.PROMOTION_SUPERNOVA -> BurstPalette(Color(0xFFFDE047), Color(0xFF10B981), Color(0xFF22D3EE), "PROMOTION!", 2.65f)
    BurstStyle.TECH_DEPLOY -> BurstPalette(Color(0xFF22D3EE), Color(0xFFA855F7), Color(0xFF10B981), "TECH DEPLOYED", 2.10f)
    BurstStyle.COUNTER_INTEL_SWEEP -> BurstPalette(Color(0xFF10B981), Color(0xFF22D3EE), Color(0xFFFDE047), "SWEEP COMPLETE", 2.25f)
}

private data class ExplosionParticle(
    val angleRad: Float,
    val speedFactor: Float,
    val sizePx: Float,
    val colorSlot: Int,
    val spinSpeed: Float,
    val shapeKind: Int, // 0=spark circle, 1=shard diamond, 2=confetti rect, 3=streak line
    val gravityFactor: Float
)

@Composable
fun rememberBurstShakeOffset(burst: ActionBurst?): IntOffset {
    var shakeTime by remember(burst?.id) { mutableFloatStateOf(0f) }

    LaunchedEffect(burst?.id) {
        if (burst == null || burst.shakeMagnitude <= 0.01f) {
            shakeTime = 0f
            return@LaunchedEffect
        }
        var last = 0L
        var t = 0f
        while (t < 0.65f) {
            withFrameNanos { now ->
                if (last != 0L) {
                    val dt = ((now - last) / 1_000_000_000f).coerceIn(0f, 0.05f)
                    t += dt
                    shakeTime = t
                }
                last = now
            }
        }
        shakeTime = 0f
    }

    if (burst == null || shakeTime <= 0f) return IntOffset.Zero
    val decay = exp(-shakeTime * 7.5f)
    val amp = 22f * burst.shakeMagnitude * decay
    val dx = (sin(shakeTime * 68f) * amp).roundToInt()
    val dy = (cos(shakeTime * 54f) * amp * 0.65f).roundToInt()
    return IntOffset(dx, dy)
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DecisionExplosionOverlay(
    burst: ActionBurst?,
    onBurstFinished: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    if (burst == null) return

    val spec = remember(burst.style) { paletteFor(burst.style) }
    var elapsed by remember(burst.id) { mutableFloatStateOf(0f) }

    val particles = remember(burst.id) {
        val rng = Random(burst.id)
        val count = (44 * burst.intensity).roundToInt().coerceIn(32, 76)
        List(count) { i ->
            ExplosionParticle(
                angleRad = (i.toFloat() / count) * 2f * PI.toFloat() + (rng.nextFloat() - 0.5f) * 0.35f,
                speedFactor = 0.28f + rng.nextFloat() * 0.85f,
                sizePx = 5f + rng.nextFloat() * 11f,
                colorSlot = i % 3,
                spinSpeed = (rng.nextFloat() - 0.5f) * 520f,
                shapeKind = when (burst.style) {
                    BurstStyle.PROMOTION_SUPERNOVA, BurstStyle.GALA_FIREWORKS, BurstStyle.BOARDROOM_CLASH -> if (i % 2 == 0) 2 else 1
                    BurstStyle.HYPERSCALE_NOVA, BurstStyle.AUTO_TURBO, BurstStyle.MOBILE_STRIKE -> if (i % 2 == 0) 3 else 0
                    else -> i % 4
                },
                gravityFactor = if (burst.style == BurstStyle.SINGULARITY_RIFT) -0.35f else 0.7f
            )
        }
    }

    LaunchedEffect(burst.id) {
        var lastNanos = 0L
        elapsed = 0f
        while (elapsed < spec.durationSec) {
            withFrameNanos { now ->
                if (lastNanos != 0L) {
                    val dt = ((now - lastNanos) / 1_000_000_000f).coerceIn(0f, 0.05f)
                    elapsed = (elapsed + dt).coerceAtMost(spec.durationSec)
                }
                lastNanos = now
            }
        }
        onBurstFinished(burst.id)
    }

    val p = (elapsed / spec.durationSec).coerceIn(0f, 1f)
    val flashAlpha = ((1f - (p / 0.22f)).coerceIn(0f, 1f)) * 0.58f
    val bannerEnter = (p / 0.16f).coerceIn(0f, 1f)
    val bannerExit = if (p > 0.72f) ((1f - p) / 0.28f).coerceIn(0f, 1f) else 1f
    val bannerAlpha = (bannerEnter * bannerExit).coerceIn(0f, 1f)
    val bannerScale = if (p < 0.16f) {
        0.55f + 0.56f * sin(bannerEnter * PI.toFloat() * 0.65f)
    } else {
        1.0f + sin(p * 12f) * 0.015f
    }

    // Non-blocking visual layer: never consumes touches!
    Box(modifier = modifier.fillMaxSize()) {
        // Screen edge impact flash
        if (flashAlpha > 0.01f) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                spec.primary.copy(alpha = flashAlpha * 0.75f),
                                spec.secondary.copy(alpha = flashAlpha * 0.35f),
                                Color.Transparent
                            )
                        )
                    )
            )
        }

        // Main Explosive Canvas
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val cx = w * 0.5f
            val cy = h * 0.44f
            val maxR = maxOf(w, h) * 0.62f * burst.intensity

            // 1. Expanding multi-layered shockwave rings
            val ring1 = (p * 1.45f).coerceIn(0f, 1f)
            val ring2 = ((p - 0.09f) * 1.35f).coerceIn(0f, 1f)
            val ring3 = ((p - 0.18f) * 1.25f).coerceIn(0f, 1f)
            drawCircle(
                color = spec.primary.copy(alpha = (1f - ring1) * 0.9f),
                radius = maxR * ring1,
                center = Offset(cx, cy),
                style = Stroke(width = 22f * (1f - ring1) + 2f)
            )
            if (ring2 > 0f) {
                drawCircle(
                    color = spec.secondary.copy(alpha = (1f - ring2) * 0.8f),
                    radius = maxR * ring2 * 0.82f,
                    center = Offset(cx, cy),
                    style = Stroke(width = 14f * (1f - ring2) + 1.5f)
                )
            }
            if (ring3 > 0f && burst.intensity >= 1.15f) {
                drawCircle(
                    color = spec.accent.copy(alpha = (1f - ring3) * 0.75f),
                    radius = maxR * ring3 * 0.66f,
                    center = Offset(cx, cy),
                    style = Stroke(width = 10f * (1f - ring3) + 1.5f)
                )
            }

            // 2. Signature Style FX
            when (burst.style) {
                BurstStyle.THERMAL_SURGE, BurstStyle.SEISMIC_QUAKE, BurstStyle.MOBILE_STRIKE -> {
                    drawLightningArcs(Offset(cx, cy), maxR * 0.75f, p, spec.primary, spec.accent)
                }
                BurstStyle.SINGULARITY_RIFT -> {
                    drawSingularityVortex(Offset(cx, cy), maxR * 0.55f, p, spec.primary, spec.secondary)
                }
                BurstStyle.COUNTER_INTEL_SWEEP, BurstStyle.ESPIONAGE_ALERT -> {
                    drawRadarSweep(Offset(cx, cy), maxR * 0.68f, p, spec.primary, spec.secondary)
                }
                BurstStyle.HYPERSCALE_NOVA, BurstStyle.AUTO_TURBO -> {
                    drawSpeedRays(Offset(cx, cy), maxR, p, spec.primary, spec.secondary)
                }
                BurstStyle.FOUNDER_ULTIMATE, BurstStyle.PROMOTION_SUPERNOVA, BurstStyle.GALA_FIREWORKS -> {
                    drawStarburstRays(Offset(cx, cy), maxR * 0.85f, p, spec.primary, spec.secondary)
                }
                else -> {
                    drawStarburstRays(Offset(cx, cy), maxR * 0.62f, p, spec.primary, spec.secondary)
                }
            }

            // 3. Full Supersonic MegaSpeed Jet flyby on spy breaches, Alice Huang cameos & Trio chaos!
            val showJet = burst.includeMegaSpeedFlyby ||
                burst.tauntCharacter == TauntCharacter.ALICE_HUANG_SPY ||
                burst.tauntCharacter == TauntCharacter.TRIO_CHAOS
            if (showJet) {
                val jx = -w * 0.35f + w * 1.75f * p
                val jy = h * 0.24f - sin(p * PI.toFloat()) * h * 0.07f
                drawMegaSpeedJetSprite(
                    center = Offset(jx, jy),
                    scale = 1.05f,
                    goingRight = true,
                    angleDeg = -7f + p * 12f,
                    t = elapsed,
                    labelText = "MEGASPEED"
                )
            }

            // 4. Taunting Character Stage Cameo (slides up from bottom with bouncy overshoot!)
            if (burst.tauntCharacter != TauntCharacter.NONE) {
                val enterP = (p / 0.20f).coerceIn(0f, 1f)
                val exitP = if (p > 0.78f) ((1f - p) / 0.22f).coerceIn(0f, 1f) else 1f
                val slideCurve = sin(enterP * PI.toFloat() * 0.62f).coerceAtLeast(0f) * exitP
                val baseY = h * 0.90f
                val hiddenOffset = h * 0.36f * (1f - slideCurve)
                val unit = minOf(w / 420f, h / 820f).coerceIn(0.68f, 1.25f)
                val bounce = abs(sin(elapsed * 8.2f))

                when (burst.tauntCharacter) {
                    TauntCharacter.KOALA_WALKER -> {
                        drawTauntingKoalaFigure(
                            anchor = Offset(w * 0.50f, baseY - 22f * unit + hiddenOffset),
                            scale = unit * 1.18f,
                            t = elapsed,
                            bounce = bounce
                        )
                    }
                    TauntCharacter.CHRISTMAS_TREE -> {
                        drawTauntingTreeFigure(
                            anchor = Offset(w * 0.50f, baseY - 16f * unit + hiddenOffset),
                            scale = unit * 1.16f,
                            t = elapsed,
                            bounce = bounce
                        )
                    }
                    TauntCharacter.ALICE_HUANG_SPY -> {
                        drawSpyAliceHuangFigure(
                            anchor = Offset(w * 0.50f, baseY - 18f * unit + hiddenOffset),
                            scale = unit * 1.22f,
                            t = elapsed,
                            bounce = bounce
                        )
                    }
                    TauntCharacter.TRIO_CHAOS -> {
                        drawTauntingKoalaFigure(
                            anchor = Offset(w * 0.19f, baseY - 12f * unit + hiddenOffset),
                            scale = unit * 0.88f,
                            t = elapsed,
                            bounce = bounce
                        )
                        drawTauntingTreeFigure(
                            anchor = Offset(w * 0.50f, baseY - 18f * unit + hiddenOffset),
                            scale = unit * 0.94f,
                            t = elapsed + 0.5f,
                            bounce = bounce
                        )
                        drawSpyAliceHuangFigure(
                            anchor = Offset(w * 0.81f, baseY - 12f * unit + hiddenOffset),
                            scale = unit * 0.92f,
                            t = elapsed + 0.25f,
                            bounce = bounce
                        )
                    }
                    TauntCharacter.NONE -> Unit
                }
            }

            // 5. Physics-driven explosion particles
            val colorList = listOf(spec.primary, spec.secondary, spec.accent)
            val easeOut = 1f - (1f - p) * (1f - p)
            particles.forEach { pt ->
                val dist = maxR * pt.speedFactor * easeOut * 1.15f
                val px = cx + cos(pt.angleRad) * dist
                val py = cy + sin(pt.angleRad) * dist + pt.gravityFactor * p * p * 170f
                val col = colorList[pt.colorSlot].copy(alpha = (1f - p * 0.88f).coerceIn(0f, 1f))
                val s = pt.sizePx * (1f - p * 0.35f)

                when (pt.shapeKind) {
                    0 -> drawCircle(col, radius = s, center = Offset(px, py))
                    1 -> rotate(pt.spinSpeed * p, pivot = Offset(px, py)) {
                        val diamond = Path().apply {
                            moveTo(px, py - s * 1.3f)
                            lineTo(px + s, py)
                            lineTo(px, py + s * 1.3f)
                            lineTo(px - s, py)
                            close()
                        }
                        drawPath(diamond, col)
                    }
                    2 -> rotate(pt.spinSpeed * p, pivot = Offset(px, py)) {
                        drawRect(col, Offset(px - s, py - s * 0.55f), Size(s * 2f, s * 1.1f))
                    }
                    else -> {
                        val tail = 24f + s * 2f
                        drawLine(
                            color = col,
                            start = Offset(px - cos(pt.angleRad) * tail, py - sin(pt.angleRad) * tail),
                            end = Offset(px, py),
                            strokeWidth = (s * 0.45f).coerceAtLeast(2.5f),
                            cap = StrokeCap.Round
                        )
                    }
                }
            }
        }

        // Dramatic Impact Headline Banner + Stat Delta Pills (top-middle)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                modifier = Modifier
                    .padding(bottom = 175.dp)
                    .scale(bannerScale)
                    .alpha(bannerAlpha),
                shape = RoundedCornerShape(20.dp),
                color = Color(0xEB070B14),
                border = BorderStroke(2.dp, spec.primary),
                shadowElevation = 18.dp
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = spec.primary.copy(alpha = 0.22f)
                    ) {
                        Text(
                            text = spec.tag,
                            style = MonoMetricSmall.copy(fontWeight = FontWeight.Black, letterSpacing = 1.4.sp),
                            color = spec.primary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = burst.headline,
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black),
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                    if (burst.subline.isNotBlank()) {
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = burst.subline,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFCBD5E1),
                            textAlign = TextAlign.Center
                        )
                    }
                    if (burst.chips.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            burst.chips.take(4).forEachIndexed { idx, chip ->
                                val chipColor = when (idx % 3) {
                                    0 -> spec.primary
                                    1 -> spec.secondary
                                    else -> spec.accent
                                }
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = chipColor.copy(alpha = 0.18f),
                                    border = BorderStroke(1.dp, chipColor.copy(alpha = 0.65f))
                                ) {
                                    Text(
                                        text = chip,
                                        style = MonoMetricSmall,
                                        color = chipColor,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Comic Taunt Speech Bubble right above the dancing character!
            if (burst.tauntCharacter != TauntCharacter.NONE && burst.tauntLine.isNotBlank()) {
                val (speakerLabel, bubbleBg, bubbleBorder) = when (burst.tauntCharacter) {
                    TauntCharacter.KOALA_WALKER -> Triple("VP KOALA WALKER", Color(0xFF22D3EE), Color(0xFF0E7490))
                    TauntCharacter.CHRISTMAS_TREE -> Triple("SR DR CHRISTMAS TREE", Color(0xFF34D399), Color(0xFF065F46))
                    TauntCharacter.ALICE_HUANG_SPY -> Triple("MEGASPEED SPY · ALICE HUANG", Color(0xFFFCA5A5), Color(0xFFB91C1C))
                    TauntCharacter.TRIO_CHAOS -> Triple("KOALA × DR TREE × ALICE HUANG", Color(0xFFFDE047), Color(0xFF92400E))
                    TauntCharacter.NONE -> Triple("", Color.White, Color.Black)
                }
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 268.dp)
                        .scale(bannerScale)
                        .alpha(bannerAlpha),
                    shape = RoundedCornerShape(16.dp),
                    color = bubbleBg,
                    border = BorderStroke(2.5.dp, bubbleBorder),
                    shadowElevation = 14.dp
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = speakerLabel,
                            style = MonoMetricSmall.copy(fontWeight = FontWeight.Black, fontSize = 10.sp),
                            color = Color(0xFF0F172A)
                        )
                        Text(
                            text = "\"${burst.tauntLine}\"",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Black),
                            color = Color(0xFF090D16),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

private fun DrawScope.drawLightningArcs(center: Offset, radius: Float, p: Float, c1: Color, c2: Color) {
    val alpha = (1f - p * 1.15f).coerceIn(0f, 1f)
    if (alpha <= 0f) return
    val boltCount = 8
    for (b in 0 until boltCount) {
        val baseAngle = (b * (360f / boltCount) + p * 35f) * (PI / 180.0)
        val path = Path().apply {
            moveTo(center.x, center.y)
            var curR = 0f
            val steps = 5
            for (s in 1..steps) {
                curR = radius * (s.toFloat() / steps) * (0.4f + p * 0.85f)
                val jitter = sin(p * 42f + b * 3.1f + s * 2.4f) * 0.22f
                val a = baseAngle + jitter
                lineTo(center.x + (cos(a) * curR).toFloat(), center.y + (sin(a) * curR).toFloat())
            }
        }
        drawPath(path, (if (b % 2 == 0) c1 else c2).copy(alpha = alpha * 0.85f), style = Stroke(width = 6f * alpha + 1.5f, cap = StrokeCap.Round))
        drawPath(path, Color.White.copy(alpha = alpha * 0.9f), style = Stroke(width = 2f * alpha + 0.5f, cap = StrokeCap.Round))
    }
}

private fun DrawScope.drawSingularityVortex(center: Offset, radius: Float, p: Float, c1: Color, c2: Color) {
    val alpha = (1f - p * 0.9f).coerceIn(0f, 1f)
    withTransform({
        translate(center.x, center.y)
        rotate(p * 320f)
    }) {
        for (i in 0 until 6) {
            val r = radius * (0.28f + i * 0.14f) * (0.4f + p * 0.9f)
            drawArc(
                color = (if (i % 2 == 0) c1 else c2).copy(alpha = alpha * 0.78f),
                startAngle = i * 58f,
                sweepAngle = 150f,
                useCenter = false,
                topLeft = Offset(-r, -r),
                size = Size(r * 2f, r * 2f),
                style = Stroke(width = 8f * alpha + 2f, cap = StrokeCap.Round)
            )
        }
    }
}

private fun DrawScope.drawRadarSweep(center: Offset, radius: Float, p: Float, c1: Color, c2: Color) {
    val alpha = (1f - p * 0.85f).coerceIn(0f, 1f)
    val sweepAngle = p * 540f
    drawArc(
        brush = Brush.sweepGradient(listOf(Color.Transparent, c1.copy(alpha = alpha * 0.55f), Color.Transparent), center),
        startAngle = sweepAngle,
        sweepAngle = 70f,
        useCenter = true,
        topLeft = Offset(center.x - radius, center.y - radius),
        size = Size(radius * 2f, radius * 2f)
    )
    drawLine(c2.copy(alpha = alpha * 0.75f), Offset(center.x - radius, center.y), Offset(center.x + radius, center.y), 2.5f)
    drawLine(c2.copy(alpha = alpha * 0.75f), Offset(center.x, center.y - radius), Offset(center.x, center.y + radius), 2.5f)
}

private fun DrawScope.drawSpeedRays(center: Offset, radius: Float, p: Float, c1: Color, c2: Color) {
    val alpha = (1f - p * 0.95f).coerceIn(0f, 1f)
    for (i in 0 until 16) {
        val a = (i * 22.5f) * (PI / 180.0)
        val r0 = radius * (0.18f + p * 0.45f)
        val r1 = radius * (0.38f + p * 0.75f)
        drawLine(
            color = (if (i % 2 == 0) c1 else c2).copy(alpha = alpha * 0.8f),
            start = Offset(center.x + (cos(a) * r0).toFloat(), center.y + (sin(a) * r0).toFloat()),
            end = Offset(center.x + (cos(a) * r1).toFloat(), center.y + (sin(a) * r1).toFloat()),
            strokeWidth = 6f * alpha + 1.5f,
            cap = StrokeCap.Round
        )
    }
}

private fun DrawScope.drawStarburstRays(center: Offset, radius: Float, p: Float, c1: Color, c2: Color) {
    val alpha = (1f - p * 0.92f).coerceIn(0f, 1f)
    withTransform({
        translate(center.x, center.y)
        rotate(p * 42f)
    }) {
        for (i in 0 until 12) {
            val a = (i * 30f) * (PI / 180.0)
            val r = radius * (0.4f + p * 0.85f) * (if (i % 2 == 0) 1f else 0.65f)
            drawLine(
                color = (if (i % 2 == 0) c1 else c2).copy(alpha = alpha * 0.65f),
                start = Offset.Zero,
                end = Offset((cos(a) * r).toFloat(), (sin(a) * r).toFloat()),
                strokeWidth = 10f * alpha + 1.5f,
                cap = StrokeCap.Round
            )
        }
    }
}
