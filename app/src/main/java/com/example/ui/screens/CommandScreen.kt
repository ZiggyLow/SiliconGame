package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.model.DilemmaChoice
import com.example.model.EventCategory
import com.example.model.FounderPower
import com.example.model.GameState
import com.example.model.QuickOperation
import com.example.ui.components.ImpactTagChip
import com.example.ui.components.PmicOscilloscopeCard
import com.example.ui.components.VitalMetricCard
import com.example.ui.theme.LocalSiliconPalette
import com.example.ui.theme.MonoMetricSmall

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CommandScreen(
    state: GameState,
    onSelectChoice: (String) -> Unit,
    onQuickOp: (QuickOperation) -> Unit,
    onActivateFounderPower: (FounderPower) -> Unit,
    onClaimPromotion: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSiliconPalette.current

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Promotion Ready Banner
        item(key = "promo_banner") {
            AnimatedVisibility(visible = state.pendingPromotionTo != null) {
                state.pendingPromotionTo?.let { nextRank ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = palette.amberContainer,
                        border = BorderStroke(1.5.dp, palette.amber)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.WorkspacePremium,
                                    contentDescription = null,
                                    tint = palette.amber,
                                    modifier = Modifier.size(28.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = "PROMOTION APPROVED",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = palette.amber
                                    )
                                    Text(
                                        text = "Advance to ${nextRank.title}",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(
                                onClick = onClaimPromotion,
                                modifier = Modifier.testTag("claim_promotion_button"),
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = palette.amber,
                                    contentColor = MaterialTheme.colorScheme.onSecondary
                                )
                            ) {
                                Text("Promote", style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }
            }
        }

        // Last Quarter Outcome Banner
        if (!state.lastOutcomeBanner.isNullOrBlank()) {
            item(key = "last_outcome") {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = palette.cyanContainer.copy(alpha = 0.65f),
                    border = BorderStroke(1.dp, palette.cyan.copy(alpha = 0.45f))
                ) {
                    Text(
                        text = state.lastOutcomeBanner,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp)
                    )
                }
            }
        }

        // 2x2 Core Telemetry Grid
        item(key = "vitals_grid") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    VitalMetricCard(
                        label = "PMIC HEALTH",
                        valueText = "${state.pmicHealth}%",
                        subText = "Temp ${state.junctionTempC}°C · ${state.powerRailMode.title}",
                        progress = state.pmicHealth / 100f,
                        accentColor = if (state.isPmicCritical) palette.crimson else palette.amber,
                        icon = Icons.Filled.Bolt,
                        isCritical = state.isPmicCritical,
                        modifier = Modifier.weight(1f)
                    )
                    VitalMetricCard(
                        label = "POLITICAL CLOUT",
                        valueText = "${state.politicalClout}%",
                        subText = if (state.cristyEliminated) "Cristy Ousted!" else "Cristy Grip ${state.cristyBoardGrip}%",
                        progress = state.politicalClout / 100f,
                        accentColor = if (state.isPoliticsCritical) palette.crimson else palette.cyan,
                        icon = Icons.Filled.Groups,
                        isCritical = state.isPoliticsCritical,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    VitalMetricCard(
                        label = "4-WAY DC SHARE",
                        valueText = "${String.format("%.1f", state.qualcommDcShare)}%",
                        subText = "NV ${String.format("%.0f", state.nvidiaDcShare)}% · IN ${String.format("%.0f", state.intelDcShare)}% · AMD ${String.format("%.0f", state.amdDcShare)}%",
                        progress = state.qualcommDcShare / 100f,
                        accentColor = if (state.isNumberOneInDataCenter) palette.emerald else palette.cyan,
                        icon = Icons.Filled.TrendingUp,
                        isCritical = false,
                        modifier = Modifier.weight(1f)
                    )
                    VitalMetricCard(
                        label = "SINGULARITY",
                        valueText = "${state.singularityIndex}%",
                        subText = "SD HQ ${state.sanDiegoHqIntegrity}% · Geo ${state.geopoliticalTension}%",
                        progress = state.singularityIndex / 100f,
                        accentColor = if (state.isSingularityCritical) palette.crimson else palette.violet,
                        icon = Icons.Filled.Psychology,
                        isCritical = state.isSingularityCritical,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Compact Status Pills: Stock vs SPX/NDX & SD HQ + Spy/Trade Strip
        item(key = "macro_strip") {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    MiniStatusBadge(
                        icon = Icons.Filled.TrendingUp,
                        label = "QCOM ${String.format("%.0f", state.qcomIndex)}",
                        sub = "SPX ${String.format("%.0f", state.spxIndex)} · NDX ${String.format("%.0f", state.ndxIndex)}",
                        accent = if (state.qcomIndex >= state.ndxIndex) palette.emerald else palette.amber,
                        modifier = Modifier.weight(1f)
                    )
                    MiniStatusBadge(
                        icon = if (state.isHqCritical || state.geopoliticalTension > 65) Icons.Filled.Warning else Icons.Filled.Public,
                        label = "SD HQ ${state.sanDiegoHqIntegrity}%",
                        sub = if (state.activeDisasterTag != null) "Disaster!" else "Tariff ${state.tariffRate}% · CN ${state.chinaChipRestriction}%",
                        accent = if (state.isHqCritical || state.tariffRate >= 35) palette.crimson else palette.cyan,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    MiniStatusBadge(
                        icon = if (state.megaSpeedSpyThreat >= 65) Icons.Filled.Warning else Icons.Filled.Shield,
                        label = "Alice · MegaSpeed",
                        sub = "${state.megaSpeedSpyThreat}% Leak Risk",
                        accent = if (state.megaSpeedSpyThreat >= 65) palette.crimson else palette.amber,
                        modifier = Modifier.weight(1f)
                    )
                    MiniStatusBadge(
                        icon = if (state.russianSpyThreat >= 65) Icons.Filled.Warning else Icons.Filled.Shield,
                        label = "Russian Spy",
                        sub = "${state.russianSpyThreat}% Theft Risk",
                        accent = if (state.russianSpyThreat >= 65) palette.crimson else palette.violet,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Live Oscilloscope Waveform
        item(key = "pmic_scope") {
            PmicOscilloscopeCard(
                pmicHealth = state.pmicHealth,
                junctionTempC = state.junctionTempC,
                powerRailMode = state.powerRailMode
            )
        }

        // Active Quarterly Dilemma Card
        state.currentEvent?.let { event ->
            item(key = "event_${event.id}_${state.turn}") {
                val categoryColor = when (event.category) {
                    EventCategory.PMIC_CRISIS -> palette.amber
                    EventCategory.OFFICE_POLITICS -> palette.cyan
                    EventCategory.DATACENTER_WAR -> palette.emerald
                    EventCategory.MOBILE_AUTO_WAR -> palette.cyan
                    EventCategory.GEOPOLITICS -> palette.amber
                    EventCategory.ESPIONAGE -> palette.crimson
                    EventCategory.SAN_DIEGO_DISASTER -> palette.crimson
                    EventCategory.SINGULARITY_DILEMMA -> palette.violet
                    EventCategory.FOUNDER_MISSION -> palette.amber
                    EventCategory.CAREER_MILESTONE -> palette.cyan
                }

                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    border = BorderStroke(1.2.dp, categoryColor.copy(alpha = 0.72f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = categoryColor.copy(alpha = 0.16f)
                            ) {
                                Text(
                                    text = "${event.category.tag} · ${event.contextBadge}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = categoryColor,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            Text(
                                text = "AGE ${state.age} · H${state.halfYear}",
                                style = MonoMetricSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Text(
                            text = event.title,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = event.narrative,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            event.choices.forEach { choice ->
                                ChoiceOptionCard(
                                    choice = choice,
                                    isSelected = choice.id == state.selectedChoiceId,
                                    onClick = { onSelectChoice(choice.id) }
                                )
                            }
                        }

                        val hintText = if (state.selectedChoice != null) {
                            "Decision queued. Adjust ops or tap End 6 Mo below to advance."
                        } else {
                            "Pick one decision above, then tap End 6 Mo below to advance."
                        }
                        Text(
                            text = hintText,
                            style = MaterialTheme.typography.bodySmall,
                            color = if (state.selectedChoice != null) palette.cyan else palette.amber
                        )
                    }
                }
            }
        }

        // Special Founder Powers & President Trump Endorsement
        item(key = "founder_powers") {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "SPECIAL POWERS & ENDORSEMENTS",
                    style = MaterialTheme.typography.labelMedium,
                    color = palette.amber
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    FounderPowerCard(
                        name = "Irvin Jacobs",
                        powerTitle = "Founder's Shield",
                        effect = "+22 PMIC · -16°C · +15 HQ",
                        progress = state.irvinMissionProgress,
                        unlocked = state.irvinPowerUnlocked,
                        cooldown = state.irvinPowerCooldown,
                        accent = palette.cyan,
                        icon = Icons.Filled.Shield,
                        onActivate = { onActivateFounderPower(FounderPower.IRVIN_JACOBS) },
                        tag = "power_irvin",
                        modifier = Modifier.weight(1f)
                    )
                    FounderPowerCard(
                        name = "Paul Jacobs",
                        powerTitle = "Gala Catalyst",
                        effect = "+$140M · +7% Stock · -15 Cristy",
                        progress = state.paulMissionProgress,
                        unlocked = state.paulPowerUnlocked,
                        cooldown = state.paulPowerCooldown,
                        accent = palette.amber,
                        icon = Icons.Filled.AutoAwesome,
                        onActivate = { onActivateFounderPower(FounderPower.PAUL_JACOBS) },
                        tag = "power_paul",
                        modifier = Modifier.weight(1f)
                    )
                }
                FounderPowerCard(
                    name = "President Trump Endorsement",
                    powerTitle = "Tariff Shield · Make America Great Again",
                    effect = "-12% Tariffs · -14% China Limits · +$110M · +5% Stock",
                    progress = state.trumpEndorsementProgress,
                    unlocked = state.trumpEndorsed,
                    cooldown = state.trumpPowerCooldown,
                    accent = palette.emerald,
                    icon = Icons.Filled.Public,
                    onActivate = { onActivateFounderPower(FounderPower.TRUMP_ENDORSEMENT) },
                    tag = "power_trump",
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        // Quick Operations Strip (Action Points)
        item(key = "quick_ops") {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "6-MONTH OPERATIONS",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "AP ${state.actionPointsLeft}/${state.maxActionPoints} · Budget $${state.budgetM}M",
                        style = MonoMetricSmall,
                        color = palette.cyan
                    )
                }

                QuickOperation.entries.chunked(2).forEach { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        pair.forEach { op ->
                            val enabled = state.actionPointsLeft > 0 && state.budgetM >= op.costM
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable(enabled = enabled) { onQuickOp(op) }
                                    .testTag("quick_op_${op.name.lowercase()}"),
                                shape = RoundedCornerShape(14.dp),
                                color = if (enabled) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surface.copy(alpha = 0.45f),
                                border = BorderStroke(
                                    1.dp,
                                    if (enabled) palette.border else palette.gridLine
                                )
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = op.title,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = if (enabled) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        Text(
                                            text = "$${op.costM}M",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (enabled) palette.amber else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = op.effectTag,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (enabled) palette.cyan else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MiniStatusBadge(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    sub: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    val palette = LocalSiliconPalette.current
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, palette.gridLine)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = accent, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(text = label, style = MonoMetricSmall, color = MaterialTheme.colorScheme.onSurface)
                Text(text = sub, style = MaterialTheme.typography.labelSmall, color = accent, maxLines = 1)
            }
        }
    }
}

@Composable
private fun FounderPowerCard(
    name: String,
    powerTitle: String,
    effect: String,
    progress: Int,
    unlocked: Boolean,
    cooldown: Int,
    accent: Color,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onActivate: () -> Unit,
    tag: String,
    modifier: Modifier = Modifier
) {
    val palette = LocalSiliconPalette.current
    val ready = unlocked && cooldown == 0
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = if (ready) accent.copy(alpha = 0.14f) else MaterialTheme.colorScheme.surface,
        border = BorderStroke(if (ready) 1.5.dp else 1.dp, if (ready) accent else palette.border)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = icon, contentDescription = null, tint = accent, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = name, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface)
            }
            Text(text = powerTitle, style = MaterialTheme.typography.labelSmall, color = accent)
            Text(text = effect, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)

            if (ready) {
                Button(
                    onClick = onActivate,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag(tag),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = accent,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text("Activate", style = MaterialTheme.typography.labelLarge)
                }
            } else if (unlocked) {
                Text(
                    text = "Cooldown: $cooldown terms",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                LinearProgressIndicator(
                    progress = { progress / 100f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = accent,
                    trackColor = palette.gridLine
                )
                Text(
                    text = "Mission $progress%",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ChoiceOptionCard(
    choice: DilemmaChoice,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val palette = LocalSiliconPalette.current
    val cardScale by animateFloatAsState(
        targetValue = if (isSelected) 1.022f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "choice_scale"
    )
    val bgColor by animateColorAsState(
        targetValue = if (isSelected) palette.cyanContainer.copy(alpha = 0.85f) else MaterialTheme.colorScheme.surface,
        label = "choice_bg"
    )
    val borderColor by animateColorAsState(
        targetValue = if (isSelected) palette.cyan else palette.border,
        label = "choice_border"
    )
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .scale(cardScale)
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .testTag("choice_${choice.id}"),
        shape = RoundedCornerShape(14.dp),
        color = bgColor,
        border = BorderStroke(
            width = if (isSelected) 2.5.dp else 1.dp,
            color = borderColor
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = choice.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = if (isSelected) palette.cyan else MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = if (isSelected) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
                    contentDescription = if (isSelected) "Selected decision" else "Unselected decision",
                    tint = if (isSelected) palette.cyan else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp)
                )
            }
            Text(
                text = choice.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                choice.impactTags.forEach { tag ->
                    ImpactTagChip(tag = tag)
                }
            }
        }
    }
}
