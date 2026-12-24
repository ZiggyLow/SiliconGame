package com.example.ui.components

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
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

fun DrawScope.drawTauntingKoalaFigure(
    anchor: Offset,
    scale: Float,
    t: Float,
    bounce: Float
) {
    val sway = sin(t * 4.2f) * 14f * scale
    val hipY = anchor.y - 68f * scale - bounce * 18f * scale
    val tilt = sin(t * 4.2f) * 11f
    val outline = Color(0xFF0F172A)

    drawOval(
        color = Color(0x66000000),
        topLeft = Offset(anchor.x - 38f * scale, anchor.y - 8f * scale),
        size = Size(76f * scale, 18f * scale)
    )

    withTransform({
        translate(anchor.x + sway, hipY)
        rotate(tilt, pivot = Offset(0f, 36f * scale))
    }) {
        val legKick = sin(t * 8.4f) * 16f * scale
        drawLine(Color(0xFF64748B), Offset(-14f * scale, 22f * scale), Offset(-22f * scale + legKick * 0.6f, 64f * scale), 15f * scale, StrokeCap.Round)
        drawLine(Color(0xFF64748B), Offset(14f * scale, 22f * scale), Offset(22f * scale - legKick * 0.6f, 64f * scale), 15f * scale, StrokeCap.Round)
        drawOval(Color(0xFFF59E0B), Offset(-34f * scale + legKick * 0.6f, 58f * scale), Size(24f * scale, 10f * scale))
        drawOval(Color(0xFFF59E0B), Offset(10f * scale - legKick * 0.6f, 58f * scale), Size(24f * scale, 10f * scale))

        // Left arm waving tropical coconut drink
        val leftArmAngle = sin(t * 8.4f) * 24f - 28f
        rotate(leftArmAngle, pivot = Offset(-24f * scale, -8f * scale)) {
            drawLine(Color(0xFF94A3B8), Offset(-24f * scale, -8f * scale), Offset(-54f * scale, -32f * scale), 13f * scale, StrokeCap.Round)
            drawCircle(Color(0xFF78350F), radius = 10f * scale, center = Offset(-56f * scale, -38f * scale))
            drawLine(Color(0xFFF472B6), Offset(-56f * scale, -44f * scale), Offset(-48f * scale, -56f * scale), 3f * scale, StrokeCap.Round)
            drawArc(Color(0xFFFB7185), 180f, 180f, true, Offset(-60f * scale, -64f * scale), Size(20f * scale, 14f * scale))
        }

        // Right arm taunting wave / fist pump
        val rightArmAngle = -sin(t * 9.2f) * 34f + 22f
        rotate(rightArmAngle, pivot = Offset(24f * scale, -8f * scale)) {
            drawLine(Color(0xFF94A3B8), Offset(24f * scale, -8f * scale), Offset(56f * scale, -44f * scale), 13f * scale, StrokeCap.Round)
            drawCircle(Color(0xFFCBD5E1), radius = 8.5f * scale, center = Offset(58f * scale, -46f * scale))
        }

        // Turquoise Hawaiian shirt
        drawRoundRect(Color(0xFF06B6D4), Offset(-28f * scale, -22f * scale), Size(56f * scale, 54f * scale), CornerRadius(22f * scale, 22f * scale))
        drawCircle(Color(0xFFFB7185), 5f * scale, Offset(-12f * scale, -4f * scale))
        drawCircle(Color(0xFFFDE047), 4.5f * scale, Offset(10f * scale, 8f * scale))
        drawCircle(Color(0xFFFB7185), 4f * scale, Offset(-8f * scale, 18f * scale))
        drawCircle(Color(0xFFFDE047), 5f * scale, Offset(14f * scale, -8f * scale))
        drawRoundRect(outline, Offset(-28f * scale, -22f * scale), Size(56f * scale, 54f * scale), CornerRadius(22f * scale, 22f * scale), Stroke(2.5f * scale))

        // Bobbing head
        withTransform({
            translate(0f, -48f * scale)
            rotate(sin(t * 8.4f + 0.6f) * 7f)
        }) {
            drawCircle(Color(0xFF94A3B8), 19f * scale, Offset(-29f * scale, -14f * scale))
            drawCircle(Color(0xFFF8FAFC), 11f * scale, Offset(-29f * scale, -13f * scale))
            drawCircle(Color(0xFF94A3B8), 19f * scale, Offset(29f * scale, -14f * scale))
            drawCircle(Color(0xFFF8FAFC), 11f * scale, Offset(29f * scale, -13f * scale))

            drawOval(Color(0xFF94A3B8), Offset(-32f * scale, -28f * scale), Size(64f * scale, 56f * scale))
            drawOval(outline, Offset(-32f * scale, -28f * scale), Size(64f * scale, 56f * scale), style = Stroke(2.5f * scale))
            drawOval(Color(0xFFE2E8F0), Offset(-20f * scale, 2f * scale), Size(40f * scale, 20f * scale))

            // Vacation shades
            drawRoundRect(Color(0xFF0F172A), Offset(-24f * scale, -13f * scale), Size(20f * scale, 13f * scale), CornerRadius(5f * scale, 5f * scale))
            drawRoundRect(Color(0xFF0F172A), Offset(4f * scale, -13f * scale), Size(20f * scale, 13f * scale), CornerRadius(5f * scale, 5f * scale))
            drawLine(Color(0xFF0F172A), Offset(-4f * scale, -8f * scale), Offset(4f * scale, -8f * scale), 3f * scale)
            drawLine(Color(0xFF22D3EE), Offset(-20f * scale, -10f * scale), Offset(-14f * scale, -4f * scale), 2f * scale)
            drawLine(Color(0xFF22D3EE), Offset(8f * scale, -10f * scale), Offset(14f * scale, -4f * scale), 2f * scale)

            drawOval(Color(0xFF0F172A), Offset(-9f * scale, -3f * scale), Size(18f * scale, 14f * scale))
            drawCircle(Color(0x99FFFFFF), 2.5f * scale, Offset(-3f * scale, 1f * scale))
            drawArc(Color(0xFF0F172A), 15f, 150f, false, Offset(-11f * scale, 9f * scale), Size(22f * scale, 10f * scale), style = Stroke(2.6f * scale, cap = StrokeCap.Round))
        }
    }
}

fun DrawScope.drawTauntingTreeFigure(
    anchor: Offset,
    scale: Float,
    t: Float,
    bounce: Float
) {
    val sway = sin(t * 5.0f + 1.1f) * 16f * scale
    val hipY = anchor.y - 72f * scale - bounce * 24f * scale
    val tilt = -sin(t * 5.0f) * 12f

    drawOval(
        color = Color(0x77000000),
        topLeft = Offset(anchor.x - 46f * scale, anchor.y - 9f * scale),
        size = Size(92f * scale, 20f * scale)
    )

    withTransform({
        translate(anchor.x + sway, hipY)
        rotate(tilt, pivot = Offset(0f, 52f * scale))
    }) {
        val kick = sin(t * 10f) * 14f * scale
        drawRoundRect(Color(0xFF78350F), Offset(-18f * scale, 34f * scale), Size(14f * scale, 34f * scale), CornerRadius(4f * scale, 4f * scale))
        drawRoundRect(Color(0xFF78350F), Offset(4f * scale, 34f * scale), Size(14f * scale, 34f * scale), CornerRadius(4f * scale, 4f * scale))
        drawOval(Color(0xFFEF4444), Offset(-28f * scale + kick * 0.5f, 60f * scale), Size(26f * scale, 12f * scale))
        drawOval(Color(0xFFEF4444), Offset(2f * scale - kick * 0.5f, 60f * scale), Size(26f * scale, 12f * scale))

        // Jazz hands branches
        val wave = sin(t * 11.5f) * 30f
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

        val tierColors = listOf(Color(0xFF047857), Color(0xFF059669), Color(0xFF10B981))
        val tierSpecs = listOf(
            Triple(44f * scale, -28f * scale, 64f * scale),
            Triple(6f * scale, -64f * scale, 52f * scale),
            Triple(-32f * scale, -104f * scale, 38f * scale)
        )
        tierSpecs.forEachIndexed { idx, (bottomY, topY, halfW) ->
            val shimmy = sin(t * 8.2f + idx * 0.9f) * 6f * scale
            val tri = Path().apply {
                moveTo(shimmy, topY)
                lineTo(halfW + shimmy * 0.4f, bottomY)
                quadraticTo(shimmy * 0.2f, bottomY + 12f * scale, -halfW + shimmy * 0.4f, bottomY)
                close()
            }
            drawPath(tri, color = tierColors[idx])
            drawPath(tri, color = Color(0xFF064E3B), style = Stroke(width = 2.5f * scale, join = StrokeJoin.Round))
        }

        drawLine(Color(0xFFFDE047), Offset(-42f * scale, 18f * scale), Offset(32f * scale, -6f * scale), 3.5f * scale, StrokeCap.Round)
        drawLine(Color(0xFFFDE047), Offset(-30f * scale, -20f * scale), Offset(22f * scale, -44f * scale), 3.5f * scale, StrokeCap.Round)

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
            val blink = 0.65f + 0.35f * sin(t * 10f + idx * 1.7f)
            val c = ornColors[(idx + (t * 2.5f).toInt()) % ornColors.size]
            drawCircle(c.copy(alpha = blink), radius = 6.5f * scale, center = off)
            drawCircle(Color.White.copy(alpha = blink * 0.8f), radius = 2f * scale, center = Offset(off.x - 2f * scale, off.y - 2f * scale))
        }

        // Evil & silly laughing face
        drawOval(Color.White, Offset(-22f * scale, -34f * scale), Size(16f * scale, 15f * scale))
        drawOval(Color.White, Offset(6f * scale, -34f * scale), Size(16f * scale, 15f * scale))
        drawCircle(Color(0xFFEF4444), 4.5f * scale, Offset(-13f * scale, -26f * scale))
        drawCircle(Color(0xFFEF4444), 4.5f * scale, Offset(13f * scale, -26f * scale))
        drawLine(Color(0xFF0F172A), Offset(-24f * scale, -38f * scale), Offset(-6f * scale, -33f * scale), 3.5f * scale, StrokeCap.Round)
        drawLine(Color(0xFF0F172A), Offset(24f * scale, -38f * scale), Offset(6f * scale, -33f * scale), 3.5f * scale, StrokeCap.Round)
        val mouthOpen = 8f * scale + abs(sin(t * 12f)) * 7f * scale
        drawArc(Color(0xFF0F172A), 0f, 180f, true, Offset(-16f * scale, -18f * scale), Size(32f * scale, mouthOpen))
        drawLine(Color.White, Offset(-12f * scale, -15f * scale), Offset(12f * scale, -15f * scale), 2.5f * scale)

        withTransform({
            translate(0f, -116f * scale)
            rotate(sin(t * 7f) * 26f)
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

/**
 * Sleek futuristic satirical corporate-espionage agent: MegaSpeed Spy Alice Huang!
 * Styled in an obsidian & crimson trench coat, glowing cyber-visor, sleek bob hair,
 * sneaking playfully while waving a glowing stolen-blueprint briefcase & laser scanner.
 */
fun DrawScope.drawSpyAliceHuangFigure(
    anchor: Offset,
    scale: Float,
    t: Float,
    bounce: Float
) {
    val sneak = sin(t * 5.6f) * 14f * scale
    val hipY = anchor.y - 68f * scale - bounce * 16f * scale
    val tilt = sin(t * 5.6f) * 7f
    val outline = Color(0xFF090D16)

    // Contact shadow
    drawOval(
        color = Color(0x77000000),
        topLeft = Offset(anchor.x - 36f * scale, anchor.y - 8f * scale),
        size = Size(72f * scale, 16f * scale)
    )

    withTransform({
        translate(anchor.x + sneak, hipY)
        rotate(tilt, pivot = Offset(0f, 36f * scale))
    }) {
        // Spy tip-toe boots
        val step = sin(t * 9.5f) * 12f * scale
        drawLine(Color(0xFF1E293B), Offset(-12f * scale, 22f * scale), Offset(-18f * scale + step * 0.6f, 62f * scale), 11f * scale, StrokeCap.Round)
        drawLine(Color(0xFF1E293B), Offset(12f * scale, 22f * scale), Offset(18f * scale - step * 0.6f, 62f * scale), 11f * scale, StrokeCap.Round)
        drawOval(Color(0xFFEF4444), Offset(-28f * scale + step * 0.6f, 58f * scale), Size(20f * scale, 9f * scale))
        drawOval(Color(0xFFEF4444), Offset(8f * scale - step * 0.6f, 58f * scale), Size(20f * scale, 9f * scale))

        // Left arm holding glowing "MEGASPEED IP" blueprint briefcase!
        val caseSwing = sin(t * 7.8f) * 16f - 18f
        rotate(caseSwing, pivot = Offset(-22f * scale, -10f * scale)) {
            drawLine(Color(0xFF1E293B), Offset(-22f * scale, -10f * scale), Offset(-52f * scale, 8f * scale), 10f * scale, StrokeCap.Round)
            // Briefcase handle & body
            drawRoundRect(Color(0xFF0F172A), Offset(-74f * scale, 4f * scale), Size(40f * scale, 28f * scale), CornerRadius(5f * scale, 5f * scale))
            drawRoundRect(Color(0xFFEF4444), Offset(-74f * scale, 4f * scale), Size(40f * scale, 28f * scale), CornerRadius(5f * scale, 5f * scale), Stroke(2.2f * scale))
            // Glowing blueprint peeking out!
            drawRect(Color(0xFF22D3EE).copy(alpha = 0.85f), Offset(-68f * scale, -4f * scale), Size(24f * scale, 10f * scale))
            drawLine(Color(0xFFEF4444), Offset(-64f * scale, 18f * scale), Offset(-44f * scale, 18f * scale), 3f * scale, StrokeCap.Round)
        }

        // Right arm waving glowing spy chip / waving playfully!
        val waveAngle = -sin(t * 10.5f) * 28f + 16f
        rotate(waveAngle, pivot = Offset(22f * scale, -10f * scale)) {
            drawLine(Color(0xFF1E293B), Offset(22f * scale, -10f * scale), Offset(52f * scale, -34f * scale), 10f * scale, StrokeCap.Round)
            // Glowing stolen microchip / USB beacon pulsing!
            val glow = 0.65f + 0.35f * sin(t * 16f)
            drawCircle(Color(0xFF22D3EE).copy(alpha = glow * 0.45f), 14f * scale, Offset(56f * scale, -40f * scale))
            drawRoundRect(Color(0xFF22D3EE), Offset(48f * scale, -46f * scale), Size(16f * scale, 12f * scale), CornerRadius(3f * scale, 3f * scale))
        }

        // Sleek flared spy trench coat (obsidian with crimson lining & popped collar)
        val coatPath = Path().apply {
            moveTo(-22f * scale, -22f * scale)
            lineTo(22f * scale, -22f * scale)
            lineTo(34f * scale, 36f * scale)
            lineTo(-34f * scale, 36f * scale)
            close()
        }
        drawPath(
            path = coatPath,
            brush = Brush.verticalGradient(listOf(Color(0xFF1E293B), Color(0xFF0F172A)))
        )
        // Crimson lapel V & belt
        drawLine(Color(0xFFEF4444), Offset(-14f * scale, -20f * scale), Offset(0f, 4f * scale), 4f * scale, StrokeCap.Round)
        drawLine(Color(0xFFEF4444), Offset(14f * scale, -20f * scale), Offset(0f, 4f * scale), 4f * scale, StrokeCap.Round)
        drawRect(Color(0xFFEF4444), Offset(-27f * scale, 8f * scale), Size(54f * scale, 6f * scale))
        drawRect(Color(0xFFFDE047), Offset(-6f * scale, 7f * scale), Size(12f * scale, 8f * scale))
        drawPath(coatPath, outline, style = Stroke(2.4f * scale, join = StrokeJoin.Round))

        // Tiny glowing "MS" spy badge on chest
        drawCircle(Color(0xFF22D3EE), 4.5f * scale, Offset(12f * scale, -8f * scale))

        // Head with sleek bob haircut & glowing cyber-visor!
        withTransform({
            translate(0f, -48f * scale)
            rotate(sin(t * 7f) * 8f)
        }) {
            // Back bob hair silhouette
            val hairBack = Path().apply {
                moveTo(-28f * scale, -8f * scale)
                quadraticTo(-30f * scale, -34f * scale, 0f, -34f * scale)
                quadraticTo(30f * scale, -34f * scale, 28f * scale, -8f * scale)
                lineTo(31f * scale, 18f * scale)
                lineTo(-31f * scale, 18f * scale)
                close()
            }
            drawPath(hairBack, Color(0xFF0F172A))

            // Face oval (clean stylized cartoon palette)
            drawOval(Color(0xFFFDE6D2), Offset(-20f * scale, -20f * scale), Size(40f * scale, 42f * scale))
            drawOval(outline, Offset(-20f * scale, -20f * scale), Size(40f * scale, 42f * scale), style = Stroke(2f * scale))

            // Sleek angled side-swept bangs
            val bangs = Path().apply {
                moveTo(-23f * scale, -8f * scale)
                quadraticTo(-18f * scale, -32f * scale, 4f * scale, -30f * scale)
                quadraticTo(22f * scale, -28f * scale, 23f * scale, -12f * scale)
                lineTo(8f * scale, -15f * scale)
                lineTo(-10f * scale, -10f * scale)
                close()
            }
            drawPath(bangs, Color(0xFF1E293B))
            // Subtle crimson highlight streak
            drawLine(Color(0xFFEF4444), Offset(8f * scale, -26f * scale), Offset(18f * scale, -14f * scale), 3f * scale, StrokeCap.Round)

            // Futuristic glowing cyber-spy visor with scanning gleam!
            val visorGlow = 0.8f + 0.2f * sin(t * 14f)
            drawRoundRect(Color(0xFF0F172A), Offset(-20f * scale, -8f * scale), Size(40f * scale, 13f * scale), CornerRadius(5f * scale, 5f * scale))
            drawRoundRect(
                brush = Brush.horizontalGradient(
                    listOf(Color(0xFF22D3EE).copy(alpha = visorGlow), Color(0xFFA855F7).copy(alpha = visorGlow), Color(0xFFEF4444).copy(alpha = visorGlow))
                ),
                topLeft = Offset(-17f * scale, -5f * scale),
                size = Size(34f * scale, 7f * scale),
                cornerRadius = CornerRadius(3f * scale, 3f * scale)
            )
            // Moving scanner glint across visor
            val scanX = -14f * scale + ((t * 36f) % 28f) * scale
            drawLine(Color.White, Offset(scanX, -5f * scale), Offset(scanX + 4f * scale, 2f * scale), 2f * scale)

            // Mischievous playful spy smirk
            drawArc(outline, 10f, 155f, false, Offset(-9f * scale, 9f * scale), Size(18f * scale, 9f * scale), style = Stroke(2.4f * scale, cap = StrokeCap.Round))
        }
    }
}

fun DrawScope.drawMegaSpeedJetSprite(
    center: Offset,
    scale: Float,
    goingRight: Boolean,
    angleDeg: Float,
    t: Float,
    labelText: String = "MEGASPEED"
) {
    val unit = (size.width / 420f).coerceIn(0.75f, 1.3f) * scale
    val dir = if (goingRight) 1f else -1f

    withTransform({
        translate(center.x, center.y)
        rotate(angleDeg)
    }) {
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

        val ringPhase = (t * 4f) % 1f
        drawOval(
            color = Color(0xFF22D3EE).copy(alpha = (1f - ringPhase) * 0.7f),
            topLeft = Offset(-dir * 22f * unit - 10f * unit, -28f * unit - ringPhase * 16f * unit),
            size = Size(20f * unit, 56f * unit + ringPhase * 32f * unit),
            style = Stroke(width = 3f * unit)
        )

        val bodyPath = Path().apply {
            moveTo(dir * 68f * unit, 0f)
            quadraticTo(dir * 45f * unit, -16f * unit, -dir * 48f * unit, -12f * unit)
            lineTo(-dir * 60f * unit, -26f * unit)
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
        drawLine(Color(0xFFEF4444), Offset(-dir * 48f * unit, 2f * unit), Offset(dir * 48f * unit, 2f * unit), 5f * unit, StrokeCap.Round)
        val wingPath = Path().apply {
            moveTo(dir * 6f * unit, 3f * unit)
            lineTo(-dir * 32f * unit, 24f * unit)
            lineTo(-dir * 44f * unit, 18f * unit)
            lineTo(-dir * 16f * unit, 2f * unit)
            close()
        }
        drawPath(wingPath, color = Color(0xFFDC2626))
        drawOval(Color(0xFF22D3EE), Offset(if (goingRight) 20f * unit else -44f * unit, -10f * unit), Size(24f * unit, 9f * unit))

        drawContext.canvas.nativeCanvas.apply {
            val paint = android.graphics.Paint().apply {
                color = android.graphics.Color.WHITE
                textSize = 11.5f * unit
                typeface = android.graphics.Typeface.create(android.graphics.Typeface.DEFAULT, android.graphics.Typeface.BOLD)
                textAlign = android.graphics.Paint.Align.CENTER
                setShadowLayer(4f, 0f, 0f, android.graphics.Color.BLACK)
            }
            drawText(labelText, -dir * 4f * unit, -1f * unit, paint)
        }
    }
}
