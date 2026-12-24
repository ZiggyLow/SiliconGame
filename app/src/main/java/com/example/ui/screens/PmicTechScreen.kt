package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ScenarioRepository
import com.example.model.GameState
import com.example.model.PowerRailMode
import com.example.model.TechUpgrade
import com.example.model.UpgradeTrack
import com.example.ui.components.PmicOscilloscopeCard
import com.example.ui.theme.LocalSiliconPalette
import com.example.ui.theme.MonoMetricMedium
import com.example.ui.theme.MonoMetricSmall

@Composable
fun PmicTechScreen(
    state: GameState,
    onSelectPowerMode: (PowerRailMode) -> Unit,
    onPurchaseUpgrade: (TechUpgrade) -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSiliconPalette.current
    var selectedTrack by remember { mutableStateOf<UpgradeTrack?>(null) }

    val filteredUpgrades = remember(selectedTrack) {
        if (selectedTrack == null) {
            ScenarioRepository.upgrades
        } else {
            ScenarioRepository.upgrades.filter { it.track == selectedTrack }
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Live PMIC Oscilloscope
        item(key = "pmic_scope_lab") {
            PmicOscilloscopeCard(
                pmicHealth = state.pmicHealth,
                junctionTempC = state.junctionTempC,
                powerRailMode = state.powerRailMode
            )
        }

        // Power Rail Voltage Mode Selector
        item(key = "rail_mode_selector") {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                border = BorderStroke(1.dp, palette.border)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Bolt,
                                contentDescription = null,
                                tint = palette.amber,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "PMIC POWER RAIL OPERATING MODE",
                                style = MaterialTheme.typography.labelMedium,
                                color = palette.amber
                            )
                        }
                        Text(
                            text = "PMIC ${state.pmicHealth}%",
                            style = MonoMetricSmall,
                            color = if (state.isPmicCritical) palette.crimson else palette.cyan
                        )
                    }

                    PowerRailMode.entries.forEach { mode ->
                        val isSelected = mode == state.powerRailMode
                        val modeAccent = when (mode) {
                            PowerRailMode.CONSERVATIVE -> palette.emerald
                            PowerRailMode.NOMINAL -> palette.cyan
                            PowerRailMode.OVERDRIVE -> palette.crimson
                        }
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { onSelectPowerMode(mode) }
                                .testTag("rail_mode_${mode.name.lowercase()}"),
                            shape = RoundedCornerShape(12.dp),
                            color = if (isSelected) modeAccent.copy(alpha = 0.14f) else MaterialTheme.colorScheme.surface,
                            border = BorderStroke(
                                width = if (isSelected) 1.5.dp else 1.dp,
                                color = if (isSelected) modeAccent else palette.border
                            )
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = mode.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = if (isSelected) modeAccent else MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = mode.voltageSpec,
                                        style = MonoMetricSmall,
                                        color = modeAccent
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = mode.summary,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }

        // Singularity Containment Visual Card
        item(key = "singularity_containment") {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(148.dp)
                    .clip(RoundedCornerShape(16.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_singularity_art_1798053711440),
                    contentDescription = stringResource(id = R.string.cd_singularity_art),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    MaterialTheme.colorScheme.background.copy(alpha = 0.92f),
                                    MaterialTheme.colorScheme.background.copy(alpha = 0.55f)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Psychology,
                            contentDescription = null,
                            tint = palette.violet,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "SINGULARITY CONTAINMENT",
                            style = MaterialTheme.typography.labelMedium,
                            color = palette.violet
                        )
                    }
                    Text(
                        text = "${state.singularityIndex}% Autonomy Pressure",
                        style = MonoMetricMedium,
                        color = if (state.isSingularityCritical) palette.crimson else MaterialTheme.colorScheme.onBackground
                    )
                    LinearProgressIndicator(
                        progress = { state.singularityIndex / 100f },
                        modifier = Modifier
                            .fillMaxWidth(0.75f)
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = if (state.isSingularityCritical) palette.crimson else palette.violet,
                        trackColor = palette.gridLine
                    )
                    Text(
                        text = "Deploy Human Guardrail upgrades below to keep humanity irreplaceable.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Upgrade Track Filter Chips
        item(key = "track_filters") {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "R&D SILICON ARCHITECTURE TREE",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Budget: $${state.budgetM}M",
                        style = MonoMetricSmall,
                        color = palette.amber
                    )
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedTrack == null,
                            onClick = { selectedTrack = null },
                            label = { Text("All (${ScenarioRepository.upgrades.size})") },
                            modifier = Modifier.testTag("filter_all"),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = palette.cyanContainer,
                                selectedLabelColor = palette.cyan
                            )
                        )
                    }
                    items(UpgradeTrack.entries) { track ->
                        FilterChip(
                            selected = selectedTrack == track,
                            onClick = { selectedTrack = track },
                            label = { Text(track.label) },
                            modifier = Modifier.testTag("filter_${track.name.lowercase()}"),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = palette.cyanContainer,
                                selectedLabelColor = palette.cyan
                            )
                        )
                    }
                }
            }
        }

        // Upgrade Cards
        items(filteredUpgrades, key = { it.id }) { upgrade ->
            val owned = upgrade.id in state.purchasedUpgradeIds
            val rankUnlocked = state.rank.level >= upgrade.minRank.level
            val affordable = state.budgetM >= upgrade.costM

            val trackAccent = when (upgrade.track) {
                UpgradeTrack.PMIC_HARDWARE -> palette.amber
                UpgradeTrack.DATACENTER_PIVOT -> palette.cyan
                UpgradeTrack.AI_GUARDRAILS -> palette.violet
                UpgradeTrack.HQ_RESILIENCE -> palette.emerald
            }
            val trackIcon = when (upgrade.track) {
                UpgradeTrack.PMIC_HARDWARE -> Icons.Filled.Bolt
                UpgradeTrack.DATACENTER_PIVOT -> Icons.Filled.Memory
                UpgradeTrack.AI_GUARDRAILS -> Icons.Filled.Shield
                UpgradeTrack.HQ_RESILIENCE -> Icons.Filled.Shield
            }

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = if (owned) trackAccent.copy(alpha = 0.12f) else MaterialTheme.colorScheme.surfaceVariant,
                border = BorderStroke(
                    width = 1.dp,
                    color = if (owned) trackAccent else palette.border
                )
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = trackIcon,
                                contentDescription = null,
                                tint = trackAccent,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = upgrade.name,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        if (owned) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = "Deployed",
                                tint = palette.emerald,
                                modifier = Modifier.size(20.dp)
                            )
                        } else {
                            Text(
                                text = "$${upgrade.costM}M",
                                style = MonoMetricSmall,
                                color = if (affordable && rankUnlocked) palette.amber else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Text(
                        text = upgrade.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = trackAccent.copy(alpha = 0.16f)
                        ) {
                            Text(
                                text = upgrade.effectLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = trackAccent,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }

                        if (!owned) {
                            if (!rankUnlocked) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Filled.Lock,
                                        contentDescription = "Locked",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "Needs ${upgrade.minRank.shortTitle}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            } else {
                                Button(
                                    onClick = { onPurchaseUpgrade(upgrade) },
                                    enabled = affordable,
                                    modifier = Modifier.testTag("upgrade_${upgrade.id}"),
                                    shape = RoundedCornerShape(10.dp),
                                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = trackAccent,
                                        contentColor = MaterialTheme.colorScheme.onPrimary
                                    )
                                ) {
                                    Text("Deploy", style = MaterialTheme.typography.labelLarge)
                                }
                            }
                        } else {
                            Text(
                                text = "ACTIVE IN SILICON",
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.emerald
                            )
                        }
                    }
                }
            }
        }
    }
}
