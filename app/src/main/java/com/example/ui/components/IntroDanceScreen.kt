package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.LocalSiliconPalette
import com.example.ui.theme.MonoMetricSmall
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

private const val INTRO_DURATION_SEC = 9.5f

@Composable
fun IntroDanceScreen(
    onFinished: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSiliconPalette.current
    var elapsedSec by remember { mutableFloatStateOf(0f) }
    var isPlaying by remember { mutableStateOf(true) }
    var hasFinished by remember { mutableStateOf(false) }

    LaunchedEffect(isPlaying, hasFinished) {
        if (!isPlaying || hasFinished) return@LaunchedEffect
        var lastNanos = 0L
        while (isPlaying && elapsedSec < INTRO_DURATION_SEC) {
            withFrameNanos { frameNanos ->
                if (lastNanos != 0L) {
                    val dt = ((frameNanos - lastNanos) / 1_000_000_000f).coerceIn(0f, 0.05f)
                    elapsedSec = (elapsedSec + dt).coerceAtMost(INTRO_DURATION_SEC)
                }
                lastNanos = frameNanos
            }
        }
        if (elapsedSec >= INTRO_DURATION_SEC && !hasFinished) {
            hasFinished = true
            onFinished()
        }
    }

    val progress = (elapsedSec / INTRO_DURATION_SEC).coerceIn(0f, 1f)
    val finaleAlpha by animateFloatAsState(
        targetValue = if (elapsedSec > 8.7f) ((elapsedSec - 8.7f) / 0.8f).coerceIn(0f, 1f) else 0f,
        label = "intro_finale"
    )

    val actCaption = when {
        elapsedSec < 3.2f -> "ACT I · VP KOALA & DR. TREE TAKE THE STAGE"
        elapsedSec < 6.3f -> "ACT II · LEMON-HEAD TAUNTS · MEGASPEED SPY FLYBY!"
        else -> "ACT III · SILICON ASCENT BEGINS — BEAT AGE 65!"
    }

    val lemonSpeech = when {
        elapsedSec < 3.2f -> "OH, AN ENGINEER?!\nHAHA, CUTE!"
        elapsedSec < 6.3f -> "KOALA'S ON PTO!\nTREE'S PURE CHAOS!"
        else -> "PASS AGE 65?\nGOOD LUCK, ROOKIE!"
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF060913))
            .testTag("intro_video_screen")
    ) {
        // Futuristic San Diego Rooftop Stage Backdrop
        val beatPulse = 1f + 0.025f * abs(sin(elapsedSec * 2.2f * PI.toFloat()))
        Image(
            painter = painterResource(id = R.drawable.img_intro_stage_1798079357080),
            contentDescription = "San Diego rooftop dance stage backdrop",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Slight dark vignette for figure readability
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0x99040711),
                            Color(0x33050814),
                            Color(0xAA040711)
                        )
                    )
                )
        )

        // 60FPS Animated Canvas: Spotlights, MegaSpeed Flyby, Koala, Christmas Tree, Lemon Stick Figure, Confetti Finale
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val t = elapsedSec
            val beat = sin(t * 7.2f)
            val bounce = abs(sin(t * 7.2f))

            // 1. Sweeping Disco Spotlights in Sky
            drawDiscoSpotlights(w, h, t)

            // 2. MegaSpeed Supersonic Craft flying past in the background!
            drawMegaSpeedPasses(w, h, t)

            // 3. Stage Floor Equalizer Glow Ring
            val stageY = h * 0.72f
            val stageCenter = Offset(w * 0.5f, stageY + h * 0.015f)
            drawOval(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color(0x5522D3EE),
                        Color(0x33A855F7),
                        Color.Transparent
                    ),
                    center = stageCenter,
                    radius = w * 0.48f * beatPulse
                ),
                topLeft = Offset(w * 0.05f, stageY - h * 0.045f),
                size = Size(w * 0.9f, h * 0.13f)
            )
            // Beat pulse ring on floor
            val ringExpand = (t * 1.4f) % 1f
            drawOval(
                color = Color(0xFF22D3EE).copy(alpha = (1f - ringExpand) * 0.55f),
                topLeft = Offset(
                    w * (0.5f - 0.16f - ringExpand * 0.28f),
                    stageY - h * (0.018f + ringExpand * 0.032f)
                ),
                size = Size(
                    w * (0.32f + ringExpand * 0.56f),
                    h * (0.045f + ringExpand * 0.06f)
                ),
                style = Stroke(width = 3.5f)
            )

            // Subtle floating music notes & party sparks
            drawPartySparkles(w, h, t)

            // 4. Scale unit so characters look crisp on phones & tablets alike
            val unit = minOf(w / 420f, h / 820f).coerceIn(0.65f, 1.35f)

            // Left: VP Koala Walker dancing in Hawaiian shirt
            drawDancingKoala(
                anchor = Offset(w * 0.20f, stageY + 12f * unit),
                scale = unit * 1.05f,
                t = t,
                bounce = bounce
            )

            // Center: Sr Dr Christmas Tree doing evil silly shimmy
            drawDancingChristmasTree(
                anchor = Offset(w * 0.50f, stageY + 18f * unit),
                scale = unit * 1.12f,
                t = t,
                bounce = bounce
            )

            // Right: Stick Figure with Lemon Head taunting the user!
            drawTauntingLemonStickFigure(
                anchor = Offset(w * 0.80f, stageY + 16f * unit),
                scale = unit * 1.10f,
                t = t,
                beat = beat,
                bounce = bounce
            )

            // 5. Explosive Confetti & Shockwave Finale (last 1.4s)
            if (t > 8.1f) {
                val fp = ((t - 8.1f) / 1.4f).coerceIn(0f, 1f)
                drawIntroFinaleExplosion(w, h, fp)
            }
        }

        // Animated Comic Speech Bubble from the Lemon-Head Stick Figure
        val bubblePop = ((elapsedSec % 3.2f) / 0.28f).coerceIn(0f, 1f)
        val bubbleScale = 0.6f + 0.4f * sin(bubblePop * PI.toFloat() * 0.5f)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(bottom = 175.dp, end = 4.dp)
                    .alpha((bubblePop * 1.2f).coerceIn(0f, 1f)),
                shape = RoundedCornerShape(18.dp),
                color = Color(0xFFFDE047),
                border = BorderStroke(2.5.dp, Color(0xFF1E293B)),
                shadowElevation = 10.dp
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = lemonSpeech,
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Black,
                            fontSize = (13f * (0.85f + 0.15f * bubbleScale)).sp,
                            lineHeight = 16.sp
                        ),
                        color = Color(0xFF0F172A),
                        textAlign = TextAlign.Center
                    )
                }
            }

            // Funny character micro-badges floating above Koala and Tree
            Surface(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(bottom = 165.dp, start = 4.dp),
                shape = RoundedCornerShape(10.dp),
                color = Color(0xDD0F172A),
                border = BorderStroke(1.dp, palette.cyan)
            ) {
                Text(
                    text = if ((elapsedSec * 1.5f).toInt() % 2 == 0) "KOALA: PTO!" else "BRB · BYRON BAY",
                    style = MonoMetricSmall,
                    color = palette.cyan,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }

            Surface(
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(bottom = 265.dp),
                shape = RoundedCornerShape(10.dp),
                color = Color(0xDD0F172A),
                border = BorderStroke(1.dp, palette.emerald)
            ) {
                Text(
                    text = if ((elapsedSec * 2f).toInt() % 2 == 0) "DR. TREE: HEH HEH!" else "PURE EVIL & SILLY",
                    style = MonoMetricSmall,
                    color = palette.emerald,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }

        // Top Bar: Intro Feature Badge + Skip Button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = Color(0xCC090D16),
                border = BorderStroke(1.dp, palette.amber.copy(alpha = 0.7f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(if ((elapsedSec * 3f).toInt() % 2 == 0) Color(0xFFEF4444) else Color(0xFFF59E0B))
                    )
                    Text(
                        text = "INTRO · SILICON ASCENT",
                        style = MonoMetricSmall,
                        color = palette.amber
                    )
                }
            }

            Button(
                onClick = {
                    if (!hasFinished) {
                        hasFinished = true
                        onFinished()
                    }
                },
                modifier = Modifier
                    .height(48.dp)
                    .testTag("skip_intro_button"),
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xEE1E293B),
                    contentColor = Color.White
                ),
                border = BorderStroke(1.dp, palette.cyan.copy(alpha = 0.8f))
            ) {
                Text("Skip Intro", style = MaterialTheme.typography.labelLarge)
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        // Bottom Video-Style Scrubber & Playback Controls
        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            shape = RoundedCornerShape(18.dp),
            color = Color(0xE6090D16),
            border = BorderStroke(1.dp, palette.border)
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = actCaption,
                        style = MonoMetricSmall,
                        color = palette.cyan,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = String.format("0:%02d / 0:09", elapsedSec.toInt().coerceAtMost(9)),
                        style = MonoMetricSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = palette.amber,
                    trackColor = palette.gridLine
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { isPlaying = !isPlaying },
                            modifier = Modifier.testTag("intro_play_pause_button")
                        ) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                contentDescription = if (isPlaying) "Pause intro" else "Play intro",
                                tint = palette.cyan
                            )
                        }
                        IconButton(
                            onClick = {
                                elapsedSec = 0f
                                hasFinished = false
                                isPlaying = true
                            },
                            modifier = Modifier.testTag("intro_replay_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Replay,
                                contentDescription = "Replay intro",
                                tint = palette.amber
                            )
                        }
                    }

                    Text(
                        text = "MEGASPEED FLYBY · LIVE",
                        style = MonoMetricSmall,
                        color = Color(0xFFF87171)
                    )
                }
            }
        }

        // Flash fade into launch screen on finale
        if (finaleAlpha > 0f) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF22D3EE).copy(alpha = finaleAlpha * 0.65f))
            )
        }
    }
}

private fun DrawScope.drawDiscoSpotlights(w: Float, h: Float, t: Float) {
    val beams = listOf(
        Triple(0.12f, Color(0xFF22D3EE), 1.0f),
        Triple(0.50f, Color(0xFFA855F7), -0.8f),
        Triple(0.88f, Color(0xFFF59E0B), 1.25f)
    )
    beams.forEachIndexed { idx, (originXFrac, col, speed) ->
        val angle = sin(t * speed + idx * 1.4f) * 28f
        val origin = Offset(w * originXFrac, 0f)
        rotate(degrees = angle, pivot = origin) {
            val path = Path().apply {
                moveTo(origin.x - 16f, origin.y)
                lineTo(origin.x + 16f, origin.y)
                lineTo(origin.x + w * 0.22f, h * 0.85f)
                lineTo(origin.x - w * 0.22f, h * 0.85f)
                close()
            }
            drawPath(
                path = path,
                brush = Brush.verticalGradient(
                    colors = listOf(col.copy(alpha = 0.26f), Color.Transparent),
                    startY = 0f,
                    endY = h * 0.82f
                )
            )
        }
    }
}

private fun DrawScope.drawMegaSpeedPasses(w: Float, h: Float, t: Float) {
    // Pass 1: 0.3s -> 2.9s (Left -> Right, high sky)
    if (t in 0.3f..2.9f) {
        val p = (t - 0.3f) / 2.6f
        val x = -w * 0.35f + w * 1.75f * p
        val y = h * 0.21f - sin(p * PI.toFloat()) * h * 0.06f
        drawMegaSpeedJet(Offset(x, y), scale = 0.92f, goingRight = true, angleDeg = -6f + p * 12f, t = t)
    }
    // Pass 2: 3.1s -> 5.7s (Right -> Left, mid skyline dive)
    if (t in 3.1f..5.7f) {
        val p = (t - 3.1f) / 2.6f
        val x = w * 1.35f - w * 1.75f * p
        val y = h * 0.26f + sin(p * PI.toFloat()) * h * 0.05f
        drawMegaSpeedJet(Offset(x, y), scale = 1.08f, goingRight = false, angleDeg = 8f - p * 14f, t = t)
    }
    // Pass 3: 6.0s -> 8.6s (Left -> Right, HUGE turbo blast!)
    if (t in 6.0f..8.6f) {
        val p = (t - 6.0f) / 2.6f
        val x = -w * 0.42f + w * 1.92f * p
        val y = h * 0.31f - sin(p * PI.toFloat()) * h * 0.08f
        drawMegaSpeedJet(Offset(x, y), scale = 1.32f, goingRight = true, angleDeg = -10f + p * 8f, t = t)
    }
}

private fun DrawScope.drawMegaSpeedJet(
    center: Offset,
    scale: Float,
    goingRight: Boolean,
    angleDeg: Float,
    t: Float
) {
    val unit = (size.width / 420f).coerceIn(0.75f, 1.3f) * scale
    val dir = if (goingRight) 1f else -1f

    withTransform({
        translate(center.x, center.y)
        rotate(angleDeg)
    }) {
        // Contrail & Turbo Exhaust Banner
        val trailLen = 230f * unit
        val flameFlicker = 0.85f + 0.25f * sin(t * 48f)
        drawLine(
            brush = Brush.horizontalGradient(
                colors = if (goingRight) {
                    listOf(Color.Transparent, Color(0x88EF4444), Color(0xEEF59E0B), Color.White)
                } else {
                    listOf(Color.White, Color(0xEEF59E0B), Color(0x88EF4444), Color.Transparent)
                },
                startX = if (goingRight) -trailLen else 36f * unit,
                endX = if (goingRight) -36f * unit else trailLen
            ),
            start = Offset(-dir * 38f * unit, 0f),
            end = Offset(-dir * trailLen, 0f),
            strokeWidth = 14f * unit * flameFlicker,
            cap = StrokeCap.Round
        )
        drawLine(
            color = Color(0x9922D3EE),
            start = Offset(-dir * 26f * unit, -10f * unit),
            end = Offset(-dir * trailLen * 0.82f, -12f * unit),
            strokeWidth = 4f * unit,
            cap = StrokeCap.Round
        )

        // Sonic boom rings behind nose
        val ringPhase = (t * 4f) % 1f
        drawOval(
            color = Color(0xFF22D3EE).copy(alpha = (1f - ringPhase) * 0.7f),
            topLeft = Offset(-dir * 22f * unit - 10f * unit, -28f * unit - ringPhase * 16f * unit),
            size = Size(20f * unit, 56f * unit + ringPhase * 32f * unit),
            style = Stroke(width = 3f * unit)
        )

        // Fuselage
        val bodyPath = Path().apply {
            moveTo(dir * 68f * unit, 0f) // nose cone
            quadraticTo(dir * 45f * unit, -16f * unit, -dir * 48f * unit, -12f * unit)
            lineTo(-dir * 60f * unit, -26f * unit) // tail fin
            lineTo(-dir * 64f * unit, 0f)
            lineTo(-dir * 54f * unit, 12f * unit)
            quadraticTo(dir * 26f * unit, 16f * unit, dir * 68f * unit, 0f)
            close()
        }
        drawPath(
            path = bodyPath,
            brush = Brush.verticalGradient(
                colors = listOf(Color(0xFFF8FAFC), Color(0xFF94A3B8), Color(0xFF334155)),
                startY = -20f * unit,
                endY = 18f * unit
            )
        )
        // Racing crimson stripe
        drawLine(
            color = Color(0xFFEF4444),
            start = Offset(-dir * 48f * unit, 2f * unit),
            end = Offset(dir * 48f * unit, 2f * unit),
            strokeWidth = 5f * unit,
            cap = StrokeCap.Round
        )
        // Swept wings
        val wingPath = Path().apply {
            moveTo(dir * 6f * unit, 3f * unit)
            lineTo(-dir * 32f * unit, 24f * unit)
            lineTo(-dir * 44f * unit, 18f * unit)
            lineTo(-dir * 16f * unit, 2f * unit)
            close()
        }
        drawPath(wingPath, color = Color(0xFFDC2626))
        // Glowing cockpit canopy
        drawOval(
            color = Color(0xFF22D3EE),
            topLeft = Offset(if (goingRight) 20f * unit else -44f * unit, -10f * unit),
            size = Size(24f * unit, 9f * unit)
        )

        // Crisp "MEGASPEED" lettering on hull
        drawContext.canvas.nativeCanvas.apply {
            val paint = android.graphics.Paint().apply {
                color = android.graphics.Color.WHITE
                textSize = 11.5f * unit
                typeface = android.graphics.Typeface.create(android.graphics.Typeface.DEFAULT, android.graphics.Typeface.BOLD)
                textAlign = android.graphics.Paint.Align.CENTER
                setShadowLayer(4f, 0f, 0f, android.graphics.Color.BLACK)
            }
            drawText("MEGASPEED", -dir * 4f * unit, -1f * unit, paint)
        }
    }
}

private fun DrawScope.drawPartySparkles(w: Float, h: Float, t: Float) {
    val colors = listOf(Color(0xFF22D3EE), Color(0xFFF59E0B), Color(0xFFA855F7), Color(0xFF10B981), Color(0xFFEF4444))
    for (i in 0 until 20) {
        val seed = i * 1.618f
        val x = ((seed * 197f + sin(t * 1.1f + i) * 28f) % w + w) % w
        val y = ((seed * 313f - t * (30f + (i % 5) * 14f)) % (h * 0.72f) + h * 0.72f) % (h * 0.72f)
        val pulse = 0.5f + 0.5f * sin(t * 5f + i * 2.1f)
        drawCircle(
            color = colors[i % colors.size].copy(alpha = 0.25f + 0.55f * pulse),
            radius = 2.5f + pulse * 4f,
            center = Offset(x, y)
        )
    }
}

private fun DrawScope.drawDancingKoala(anchor: Offset, scale: Float, t: Float, bounce: Float) {
    val sway = sin(t * 3.6f) * 14f * scale
    val hipY = anchor.y - 68f * scale - bounce * 18f * scale
    val tilt = sin(t * 3.6f) * 11f
    val outline = Color(0xFF0F172A)

    // Contact shadow
    drawOval(
        color = Color(0x66000000),
        topLeft = Offset(anchor.x - 38f * scale, anchor.y - 8f * scale),
        size = Size(76f * scale, 18f * scale)
    )

    withTransform({
        translate(anchor.x + sway, hipY)
        rotate(tilt, pivot = Offset(0f, 36f * scale))
    }) {
        // Dancing legs
        val legKick = sin(t * 7.2f) * 16f * scale
        drawLine(Color(0xFF64748B), Offset(-14f * scale, 22f * scale), Offset(-22f * scale + legKick * 0.6f, 64f * scale), 15f * scale, StrokeCap.Round)
        drawLine(Color(0xFF64748B), Offset(14f * scale, 22f * scale), Offset(22f * scale - legKick * 0.6f, 64f * scale), 15f * scale, StrokeCap.Round)
        // Flip-flops (always on vacation!)
        drawOval(Color(0xFFF59E0B), Offset(-34f * scale + legKick * 0.6f, 58f * scale), Size(24f * scale, 10f * scale))
        drawOval(Color(0xFFF59E0B), Offset(10f * scale - legKick * 0.6f, 58f * scale), Size(24f * scale, 10f * scale))

        // Left dancing arm holding tropical coconut drink
        val leftArmAngle = sin(t * 7.2f) * 24f - 28f
        rotate(leftArmAngle, pivot = Offset(-24f * scale, -8f * scale)) {
            drawLine(Color(0xFF94A3B8), Offset(-24f * scale, -8f * scale), Offset(-54f * scale, -32f * scale), 13f * scale, StrokeCap.Round)
            // Coconut drink!
            drawCircle(Color(0xFF78350F), radius = 10f * scale, center = Offset(-56f * scale, -38f * scale))
            drawLine(Color(0xFFF472B6), Offset(-56f * scale, -44f * scale), Offset(-48f * scale, -56f * scale), 3f * scale, StrokeCap.Round)
            drawArc(Color(0xFFFB7185), 180f, 180f, true, Offset(-60f * scale, -64f * scale), Size(20f * scale, 14f * scale))
        }

        // Right arm disco fist pump
        val rightArmAngle = -sin(t * 7.2f) * 32f + 22f
        rotate(rightArmAngle, pivot = Offset(24f * scale, -8f * scale)) {
            drawLine(Color(0xFF94A3B8), Offset(24f * scale, -8f * scale), Offset(56f * scale, -44f * scale), 13f * scale, StrokeCap.Round)
            drawCircle(Color(0xFFCBD5E1), radius = 8f * scale, center = Offset(58f * scale, -46f * scale))
        }

        // Plump torso in bright turquoise Hawaiian shirt
        drawRoundRect(
            color = Color(0xFF06B6D4),
            topLeft = Offset(-28f * scale, -22f * scale),
            size = Size(56f * scale, 54f * scale),
            cornerRadius = CornerRadius(22f * scale, 22f * scale)
        )
        // Coral floral shirt dots
        drawCircle(Color(0xFFFB7185), 5f * scale, Offset(-12f * scale, -4f * scale))
        drawCircle(Color(0xFFFDE047), 4.5f * scale, Offset(10f * scale, 8f * scale))
        drawCircle(Color(0xFFFB7185), 4f * scale, Offset(-8f * scale, 18f * scale))
        drawCircle(Color(0xFFFDE047), 5f * scale, Offset(14f * scale, -8f * scale))
        drawRoundRect(
            color = outline,
            topLeft = Offset(-28f * scale, -22f * scale),
            size = Size(56f * scale, 54f * scale),
            cornerRadius = CornerRadius(22f * scale, 22f * scale),
            style = Stroke(2.5f * scale)
        )

        // Head bobbing independently
        val headBob = sin(t * 7.2f + 0.6f) * 6f
        withTransform({
            translate(0f, -48f * scale)
            rotate(headBob)
        }) {
            // Fluffy big koala ears
            drawCircle(Color(0xFF94A3B8), 19f * scale, Offset(-29f * scale, -14f * scale))
            drawCircle(Color(0xFFF8FAFC), 11f * scale, Offset(-29f * scale, -13f * scale))
            drawCircle(Color(0xFF94A3B8), 19f * scale, Offset(29f * scale, -14f * scale))
            drawCircle(Color(0xFFF8FAFC), 11f * scale, Offset(29f * scale, -13f * scale))

            // Face oval
            drawOval(Color(0xFF94A3B8), Offset(-32f * scale, -28f * scale), Size(64f * scale, 56f * scale))
            drawOval(outline, Offset(-32f * scale, -28f * scale), Size(64f * scale, 56f * scale), style = Stroke(2.5f * scale))
            // Soft tummy/cheek patch
            drawOval(Color(0xFFE2E8F0), Offset(-20f * scale, 2f * scale), Size(40f * scale, 20f * scale))

            // Cool vacation sunglasses
            drawRoundRect(Color(0xFF0F172A), Offset(-24f * scale, -13f * scale), Size(20f * scale, 13f * scale), CornerRadius(5f * scale, 5f * scale))
            drawRoundRect(Color(0xFF0F172A), Offset(4f * scale, -13f * scale), Size(20f * scale, 13f * scale), CornerRadius(5f * scale, 5f * scale))
            drawLine(Color(0xFF0F172A), Offset(-4f * scale, -8f * scale), Offset(4f * scale, -8f * scale), 3f * scale)
            // Shine glint on shades
            drawLine(Color(0xFF22D3EE), Offset(-20f * scale, -10f * scale), Offset(-14f * scale, -4f * scale), 2f * scale)
            drawLine(Color(0xFF22D3EE), Offset(8f * scale, -10f * scale), Offset(14f * scale, -4f * scale), 2f * scale)

            // Big oval black koala nose
            drawOval(Color(0xFF0F172A), Offset(-9f * scale, -3f * scale), Size(18f * scale, 14f * scale))
            drawCircle(Color(0x99FFFFFF), 2.5f * scale, Offset(-3f * scale, 1f * scale))

            // Chill smile
            drawArc(Color(0xFF0F172A), 15f, 150f, false, Offset(-11f * scale, 9f * scale), Size(22f * scale, 10f * scale), style = Stroke(2.6f * scale, cap = StrokeCap.Round))
        }
    }
}

private fun DrawScope.drawDancingChristmasTree(anchor: Offset, scale: Float, t: Float, bounce: Float) {
    val sway = sin(t * 4.4f + 1.1f) * 16f * scale
    val hipY = anchor.y - 72f * scale - bounce * 24f * scale
    val tilt = -sin(t * 4.4f) * 12f

    // Contact shadow
    drawOval(
        color = Color(0x77000000),
        topLeft = Offset(anchor.x - 46f * scale, anchor.y - 9f * scale),
        size = Size(92f * scale, 20f * scale)
    )

    withTransform({
        translate(anchor.x + sway, hipY)
        rotate(tilt, pivot = Offset(0f, 52f * scale))
    }) {
        // Trunk legs & silly red sneakers
        val kick = sin(t * 8.8f) * 14f * scale
        drawRoundRect(Color(0xFF78350F), Offset(-18f * scale, 34f * scale), Size(14f * scale, 34f * scale), CornerRadius(4f * scale, 4f * scale))
        drawRoundRect(Color(0xFF78350F), Offset(4f * scale, 34f * scale), Size(14f * scale, 34f * scale), CornerRadius(4f * scale, 4f * scale))
        drawOval(Color(0xFFEF4444), Offset(-28f * scale + kick * 0.5f, 60f * scale), Size(26f * scale, 12f * scale))
        drawOval(Color(0xFFEF4444), Offset(2f * scale - kick * 0.5f, 60f * scale), Size(26f * scale, 12f * scale))

        // Twisty branch arms doing jazz hands!
        val wave = sin(t * 10.5f) * 28f
        rotate(wave - 24f, pivot = Offset(-30f * scale, -18f * scale)) {
            drawLine(Color(0xFF78350F), Offset(-28f * scale, -18f * scale), Offset(-64f * scale, -44f * scale), 7f * scale, StrokeCap.Round)
            drawLine(Color(0xFF78350F), Offset(-64f * scale, -44f * scale), Offset(-74f * scale, -58f * scale), 4f * scale, StrokeCap.Round)
            drawLine(Color(0xFF78350F), Offset(-64f * scale, -44f * scale), Offset(-56f * scale, -60f * scale), 4f * scale, StrokeCap.Round)
            drawLine(Color(0xFF78350F), Offset(-64f * scale, -44f * scale), Offset(-78f * scale, -42f * scale), 4f * scale, StrokeCap.Round)
        }
        rotate(-wave + 24f, pivot = Offset(30f * scale, -18f * scale)) {
            drawLine(Color(0xFF78350F), Offset(28f * scale, -18f * scale), Offset(64f * scale, -44f * scale), 7f * scale, StrokeCap.Round)
            drawLine(Color(0xFF78350F), Offset(64f * scale, -44f * scale), Offset(74f * scale, -58f * scale), 4f * scale, StrokeCap.Round)
            drawLine(Color(0xFF78350F), Offset(64f * scale, -44f * scale), Offset(56f * scale, -60f * scale), 4f * scale, StrokeCap.Round)
            drawLine(Color(0xFF78350F), Offset(64f * scale, -44f * scale), Offset(78f * scale, -42f * scale), 4f * scale, StrokeCap.Round)
        }

        // Three lush emerald pine tiers with independent shimmy
        val tierColors = listOf(Color(0xFF047857), Color(0xFF059669), Color(0xFF10B981))
        val tierSpecs = listOf(
            Triple(44f * scale, -28f * scale, 64f * scale),  // bottom
            Triple(6f * scale, -64f * scale, 52f * scale),   // middle
            Triple(-32f * scale, -104f * scale, 38f * scale) // top
        )
        tierSpecs.forEachIndexed { idx, (bottomY, topY, halfW) ->
            val shimmy = sin(t * 7.2f + idx * 0.9f) * 6f * scale
            val tri = Path().apply {
                moveTo(shimmy, topY)
                lineTo(halfW + shimmy * 0.4f, bottomY)
                quadraticTo(shimmy * 0.2f, bottomY + 12f * scale, -halfW + shimmy * 0.4f, bottomY)
                close()
            }
            drawPath(tri, color = tierColors[idx])
            drawPath(tri, color = Color(0xFF064E3B), style = Stroke(width = 2.5f * scale, join = StrokeJoin.Round))
        }

        // Glowing tinsel garland zig-zag
        drawLine(Color(0xFFFDE047), Offset(-42f * scale, 18f * scale), Offset(32f * scale, -6f * scale), 3.5f * scale, StrokeCap.Round)
        drawLine(Color(0xFFFDE047), Offset(-30f * scale, -20f * scale), Offset(22f * scale, -44f * scale), 3.5f * scale, StrokeCap.Round)

        // Blinking ornaments
        val ornColors = listOf(Color(0xFFEF4444), Color(0xFF22D3EE), Color(0xFFF59E0B), Color(0xFFA855F7), Color(0xFFFDE047))
        val ornPositions = listOf(
            Offset(-34f * scale, 26f * scale),
            Offset(0f, 34f * scale),
            Offset(36f * scale, 24f * scale),
            Offset(-24f * scale, -6f * scale),
            Offset(24f * scale, -4f * scale),
            Offset(-12f * scale, -46f * scale),
            Offset(14f * scale, -48f * scale)
        )
        ornPositions.forEachIndexed { idx, off ->
            val blink = 0.65f + 0.35f * sin(t * 9f + idx * 1.7f)
            val c = ornColors[(idx + (t * 2f).toInt()) % ornColors.size]
            drawCircle(c.copy(alpha = blink), radius = 6.5f * scale, center = off)
            drawCircle(Color.White.copy(alpha = blink * 0.8f), radius = 2f * scale, center = Offset(off.x - 2f * scale, off.y - 2f * scale))
        }

        // Pure evil & silly giggling face in the middle tier!
        drawOval(Color.White, Offset(-22f * scale, -34f * scale), Size(16f * scale, 15f * scale))
        drawOval(Color.White, Offset(6f * scale, -34f * scale), Size(16f * scale, 15f * scale))
        drawCircle(Color(0xFFEF4444), 4.5f * scale, Offset(-13f * scale, -26f * scale))
        drawCircle(Color(0xFFEF4444), 4.5f * scale, Offset(13f * scale, -26f * scale))
        // Angled silly evil brows
        drawLine(Color(0xFF0F172A), Offset(-24f * scale, -38f * scale), Offset(-6f * scale, -33f * scale), 3.5f * scale, StrokeCap.Round)
        drawLine(Color(0xFF0F172A), Offset(24f * scale, -38f * scale), Offset(6f * scale, -33f * scale), 3.5f * scale, StrokeCap.Round)
        // Evil giggling mouth
        val mouthOpen = 8f * scale + abs(sin(t * 11f)) * 7f * scale
        drawArc(Color(0xFF0F172A), 0f, 180f, true, Offset(-16f * scale, -18f * scale), Size(32f * scale, mouthOpen))
        drawLine(Color.White, Offset(-12f * scale, -15f * scale), Offset(12f * scale, -15f * scale), 2.5f * scale)

        // Spinning glowing Gold Star Topper!
        withTransform({
            translate(0f, -116f * scale)
            rotate(sin(t * 6f) * 24f)
        }) {
            drawCircle(Color(0x55FDE047), radius = 26f * scale)
            val star = Path().apply {
                for (i in 0 until 10) {
                    val r = if (i % 2 == 0) 19f * scale else 8f * scale
                    val a = i * (PI / 5.0) - PI / 2.0
                    val px = (cos(a) * r).toFloat()
                    val py = (sin(a) * r).toFloat()
                    if (i == 0) moveTo(px, py) else lineTo(px, py)
                }
                close()
            }
            drawPath(star, color = Color(0xFFFDE047))
            drawPath(star, color = Color(0xFFB45309), style = Stroke(2f * scale))
        }
    }
}

private fun DrawScope.drawTauntingLemonStickFigure(
    anchor: Offset,
    scale: Float,
    t: Float,
    beat: Float,
    bounce: Float
) {
    val sway = sin(t * 5.2f) * 14f * scale
    val hipY = anchor.y - 68f * scale - bounce * 22f * scale
    val stickColor = Color.White
    val stickGlow = Color(0xFF22D3EE)

    // Contact shadow
    drawOval(
        color = Color(0x66000000),
        topLeft = Offset(anchor.x - 32f * scale, anchor.y - 8f * scale),
        size = Size(64f * scale, 16f * scale)
    )

    withTransform({
        translate(anchor.x + sway, hipY)
    }) {
        val hip = Offset(0f, 12f * scale)
        val shoulder = Offset(beat * 6f * scale, -44f * scale)

        // Neon glow stroke behind stick figure so it pops cleanly!
        fun drawLimb(a: Offset, b: Offset, width: Float) {
            drawLine(stickGlow.copy(alpha = 0.45f), a, b, width + 6f * scale, StrokeCap.Round)
            drawLine(stickColor, a, b, width, StrokeCap.Round)
        }

        // Torso
        drawLimb(hip, shoulder, 7.5f * scale)

        // Sassy dancing legs (alternating kick-step)
        val leftKnee = Offset(-18f * scale + beat * 8f * scale, 38f * scale)
        val leftFoot = Offset(-28f * scale + beat * 18f * scale, 64f * scale - maxOf(0f, beat) * 14f * scale)
        val rightKnee = Offset(18f * scale + beat * 8f * scale, 38f * scale)
        val rightFoot = Offset(24f * scale - beat * 14f * scale, 64f * scale - maxOf(0f, -beat) * 14f * scale)
        drawLimb(hip, leftKnee, 6.5f * scale)
        drawLimb(leftKnee, leftFoot, 6.5f * scale)
        drawLimb(hip, rightKnee, 6.5f * scale)
        drawLimb(rightKnee, rightFoot, 6.5f * scale)

        // Left arm: POINTING & TAUNTING AT THE USER!
        val pointShake = sin(t * 14f) * 8f * scale
        val elbowL = Offset(shoulder.x - 28f * scale, shoulder.y + 4f * scale + pointShake * 0.4f)
        val handL = Offset(shoulder.x - 56f * scale, shoulder.y - 10f * scale + pointShake)
        drawLimb(shoulder, elbowL, 6f * scale)
        drawLimb(elbowL, handL, 6f * scale)
        // Pulsing pointing glove/finger
        drawCircle(Color(0xFFFDE047), radius = 7f * scale, center = handL)
        drawLine(Color(0xFFFDE047), handL, Offset(handL.x - 16f * scale, handL.y - 2f * scale), 4.5f * scale, StrokeCap.Round)

        // Right arm: Sassy hand-on-hip / wave taunt
        val waveR = sin(t * 9.5f) * 24f * scale
        val elbowR = Offset(shoulder.x + 26f * scale, shoulder.y - 4f * scale)
        val handR = if (t in 3.2f..6.3f) {
            Offset(shoulder.x + 42f * scale + waveR * 0.5f, shoulder.y - 42f * scale)
        } else {
            Offset(shoulder.x + 14f * scale, shoulder.y + 38f * scale)
        }
        drawLimb(shoulder, elbowR, 6f * scale)
        drawLimb(elbowR, handR, 6f * scale)
        drawCircle(Color(0xFFFDE047), radius = 6.5f * scale, center = handR)

        // BIG GLOSSY YELLOW LEMON HEAD!
        val headCenter = Offset(shoulder.x, shoulder.y - 34f * scale)
        withTransform({
            translate(headCenter.x, headCenter.y)
            rotate(sin(t * 7.2f) * 14f)
        }) {
            // Pointed lemon silhouette
            val lemonPath = Path().apply {
                moveTo(0f, -34f * scale) // top tip
                cubicTo(32f * scale, -28f * scale, 34f * scale, 22f * scale, 0f, 32f * scale) // right curve
                cubicTo(-34f * scale, 22f * scale, -32f * scale, -28f * scale, 0f, -34f * scale) // left curve
                close()
            }
            drawPath(
                path = lemonPath,
                brush = Brush.radialGradient(
                    colors = listOf(Color(0xFFFEF08A), Color(0xFFFACC15), Color(0xFFCA8A04)),
                    center = Offset(-8f * scale, -10f * scale),
                    radius = 44f * scale
                )
            )
            drawPath(lemonPath, color = Color(0xFF0F172A), style = Stroke(3f * scale))

            // Citrus highlight & dimples
            drawOval(Color(0x88FFFFFF), Offset(-16f * scale, -20f * scale), Size(9f * scale, 18f * scale))
            drawCircle(Color(0x66A16207), 1.8f * scale, Offset(14f * scale, -12f * scale))
            drawCircle(Color(0x66A16207), 1.8f * scale, Offset(17f * scale, 2f * scale))
            drawCircle(Color(0x66A16207), 1.8f * scale, Offset(-14f * scale, 10f * scale))

            // Green stem & bouncy leaves on top!
            drawLine(Color(0xFF15803D), Offset(0f, -34f * scale), Offset(4f * scale, -46f * scale), 4f * scale, StrokeCap.Round)
            drawOval(Color(0xFF22C55E), Offset(2f * scale, -52f * scale), Size(20f * scale, 10f * scale))
            drawOval(Color(0xFF16A34A), Offset(-18f * scale, -48f * scale), Size(18f * scale, 9f * scale))

            // Expressive taunting face (winks periodically!)
            val isWinking = ((t * 1.4f).toInt() % 3 == 0)
            drawLine(Color(0xFF0F172A), Offset(-17f * scale, -12f * scale), Offset(-4f * scale, -8f * scale), 3f * scale, StrokeCap.Round)
            drawLine(Color(0xFF0F172A), Offset(17f * scale, -12f * scale), Offset(4f * scale, -8f * scale), 3f * scale, StrokeCap.Round)

            if (isWinking) {
                drawArc(Color(0xFF0F172A), 200f, 140f, false, Offset(-16f * scale, -6f * scale), Size(11f * scale, 10f * scale), style = Stroke(3f * scale, cap = StrokeCap.Round))
            } else {
                drawCircle(Color(0xFF0F172A), 4.5f * scale, Offset(-10f * scale, -2f * scale))
            }
            drawCircle(Color(0xFF0F172A), 4.5f * scale, Offset(10f * scale, -2f * scale))
            drawCircle(Color.White, 1.6f * scale, Offset(11.5f * scale, -3.5f * scale))

            // Wide laughing / mocking smirk!
            val laughOpen = 10f * scale + abs(sin(t * 13f)) * 9f * scale
            drawArc(Color(0xFF0F172A), 0f, 180f, true, Offset(-15f * scale, 6f * scale), Size(30f * scale, laughOpen))
            drawArc(Color(0xFFEF4444), 10f, 160f, true, Offset(-8f * scale, 10f * scale), Size(16f * scale, laughOpen * 0.65f))
        }
    }
}

private fun DrawScope.drawIntroFinaleExplosion(w: Float, h: Float, p: Float) {
    val center = Offset(w * 0.5f, h * 0.52f)
    val maxR = maxOf(w, h) * 0.9f
    drawCircle(
        color = Color(0xFF22D3EE).copy(alpha = (1f - p) * 0.75f),
        radius = maxR * p,
        center = center,
        style = Stroke(width = 16f * (1f - p) + 2f)
    )
    drawCircle(
        color = Color(0xFFF59E0B).copy(alpha = (1f - p) * 0.65f),
        radius = maxR * p * 0.72f,
        center = center,
        style = Stroke(width = 10f * (1f - p) + 2f)
    )
    val confettiColors = listOf(Color(0xFFFDE047), Color(0xFF22D3EE), Color(0xFF10B981), Color(0xFFEF4444), Color(0xFFA855F7))
    for (i in 0 until 42) {
        val angle = (i * (360f / 42f)) * (PI / 180.0)
        val speed = 0.35f + (i % 6) * 0.14f
        val dist = maxR * p * speed
        val px = center.x + (cos(angle) * dist).toFloat()
        val py = center.y + (sin(angle) * dist).toFloat() + p * p * 90f
        drawRect(
            color = confettiColors[i % confettiColors.size].copy(alpha = (1f - p * 0.7f)),
            topLeft = Offset(px, py),
            size = Size(12f, 8f)
        )
    }
}
