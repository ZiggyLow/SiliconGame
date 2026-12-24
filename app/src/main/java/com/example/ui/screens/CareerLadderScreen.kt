package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.model.CareerRank
import com.example.model.GameState
import com.example.ui.theme.LocalSiliconPalette
import com.example.ui.theme.MonoMetricSmall

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CareerLadderScreen(
    state: GameState,
    onClaimPromotion: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSiliconPalette.current

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 10-Rung Corporate Ladder Header + 3-Year Promotion Cooldown
        item(key = "ladder_header") {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "LADDER · RANK ${state.rank.level} / ${CareerRank.entries.size}",
                        style = MaterialTheme.typography.labelMedium,
                        color = palette.cyan
                    )
                    Text(
                        text = "${state.yearsRemaining}y (${state.totalHalfYearsRemaining} terms) left to 65",
                        style = MonoMetricSmall,
                        color = if (state.yearsRemaining <= 8) palette.crimson else palette.amber
                    )
                }
                LinearProgressIndicator(
                    progress = { state.rank.level.toFloat() / CareerRank.entries.size.toFloat() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = palette.cyan,
                    trackColor = palette.gridLine
                )

                // Progressive Tenure Rule + Cristy Lamon Status Card
                val nextRank = state.rank.nextRank()
                val isFreeForAllNext = nextRank != null && nextRank.minTenureYears == 0
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, if (state.isPromoTenureLocked) palette.amber.copy(alpha = 0.6f) else palette.emerald.copy(alpha = 0.6f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = when {
                                    state.rank == CareerRank.CEO -> "TOP RANK REACHED"
                                    isFreeForAllNext -> "FREE-FOR-ALL TRACK"
                                    else -> "TENURE GATE · ${nextRank!!.minTenureYears} YR MIN"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = if (state.isPromoTenureLocked) palette.amber else palette.emerald
                            )
                            Text(
                                text = when {
                                    state.rank == CareerRank.CEO -> "CEO of Qualcomm"
                                    isFreeForAllNext -> "No wait time after Principal — promote as fast as gates pass!"
                                    state.isPromoTenureLocked -> "${state.halfYearsUntilPromoEligible} half-year(s) left before ${nextRank!!.title}"
                                    else -> "Tenure met! Clear rank gates to promote."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (state.cristyEliminated) palette.emeraldContainer else palette.crimsonContainer
                        ) {
                            Text(
                                text = if (state.cristyEliminated) "Cristy: OUSTED" else "Cristy Grip ${state.cristyBoardGrip}%",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (state.cristyEliminated) palette.emerald else palette.crimson,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }

        items(CareerRank.entries, key = { it.name }) { rank ->
            val isCompleted = state.rank.level > rank.level
            val isCurrent = state.rank == rank
            val isNextTarget = state.rank.nextRank() == rank
            val canPromoteNow = state.pendingPromotionTo == rank

            val borderColor = when {
                canPromoteNow -> palette.amber
                isCurrent -> palette.cyan
                isCompleted -> palette.emerald.copy(alpha = 0.6f)
                else -> palette.border
            }

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = when {
                    isCurrent -> palette.cyanContainer.copy(alpha = 0.5f)
                    canPromoteNow -> palette.amberContainer.copy(alpha = 0.45f)
                    else -> MaterialTheme.colorScheme.surfaceVariant
                },
                border = BorderStroke(if (isCurrent || canPromoteNow) 1.5.dp else 1.dp, borderColor)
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
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            Icon(
                                imageVector = when {
                                    isCompleted -> Icons.Filled.CheckCircle
                                    isCurrent -> Icons.Filled.WorkspacePremium
                                    else -> Icons.Filled.RadioButtonUnchecked
                                },
                                contentDescription = null,
                                tint = when {
                                    isCompleted -> palette.emerald
                                    isCurrent -> palette.cyan
                                    canPromoteNow -> palette.amber
                                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                                },
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = "${rank.level}. ${rank.title}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${rank.division} · $${rank.halfYearBudgetM}M/6mo · ${if (rank.minTenureYears > 0) "${rank.minTenureYears}yr min" else "Free-for-all"}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        if (isCurrent) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = palette.cyanContainer
                            ) {
                                Text(
                                    text = "CURRENT",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = palette.cyan,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }

                    Text(
                        text = rank.summary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    if (isNextTarget) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            ReqPill(
                                text = when {
                                    rank.minTenureYears == 0 -> "Free-for-all ✓"
                                    state.halfYearsUntilPromoEligible == 0 -> "${rank.minTenureYears}yr Tenure ✓"
                                    else -> "Wait ${state.halfYearsUntilPromoEligible}×6mo"
                                },
                                met = state.halfYearsUntilPromoEligible == 0
                            )
                            ReqPill(
                                text = "XP ${state.careerXp}/${rank.minXp}",
                                met = state.careerXp >= rank.minXp
                            )
                            ReqPill(
                                text = "Clout ${state.politicalClout}/${rank.minPolitics}%",
                                met = state.politicalClout >= rank.minPolitics
                            )
                            ReqPill(
                                text = "PMIC ${state.pmicHealth}/${rank.minPmicHealth}%",
                                met = state.pmicHealth >= rank.minPmicHealth
                            )
                            if (rank.minPivotProgress > 0) {
                                ReqPill(
                                    text = "Pivot ${state.pivotProgress}/${rank.minPivotProgress}%",
                                    met = state.pivotProgress >= rank.minPivotProgress
                                )
                            }
                            if (rank.requiresCristyOusted) {
                                ReqPill(
                                    text = if (state.cristyEliminated) "Cristy Ousted ✓" else "Oust Cristy (${state.cristyBoardGrip}%)",
                                    met = state.cristyEliminated || state.cristyBoardGrip <= 0
                                )
                            }
                        }

                        if (canPromoteNow) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Button(
                                onClick = onClaimPromotion,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("ladder_promote_button"),
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = palette.amber,
                                    contentColor = MaterialTheme.colorScheme.onSecondary
                                )
                            ) {
                                Text("Accept Promotion to ${rank.title}")
                            }
                        }
                    }
                }
            }
        }

        // Satirical Characters & Star Founders Cast Board
        item(key = "stakeholders_header") {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 6.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Groups,
                    contentDescription = null,
                    tint = palette.amber,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "QUALCOMM CAST & FOUNDERS",
                    style = MaterialTheme.typography.labelMedium,
                    color = palette.amber
                )
            }
        }

        items(state.stakeholders, key = { it.id }) { person ->
            val badgeColor = when (person.id) {
                "christmas_tree" -> palette.violet
                "cristy_lamon" -> palette.crimson
                "irvin_jacobs", "paul_jacobs" -> palette.amber
                "president_trump" -> palette.emerald
                "intern_ak47" -> palette.cyan
                else -> palette.emerald
            }
            val metricText = when (person.id) {
                "cristy_lamon" -> if (state.cristyEliminated) "OUSTED" else "Grip ${state.cristyBoardGrip}%"
                "irvin_jacobs" -> if (state.irvinPowerUnlocked) "POWER READY" else "Mission ${state.irvinMissionProgress}%"
                "paul_jacobs" -> if (state.paulPowerUnlocked) "POWER READY" else "Mission ${state.paulMissionProgress}%"
                "president_trump" -> if (state.trumpEndorsed) "ENDORSED ✓" else "Endorse ${state.trumpEndorsementProgress}%"
                else -> "${person.loyalty}% Trust"
            }
            val metricProgress = when (person.id) {
                "cristy_lamon" -> state.cristyBoardGrip / 100f
                "irvin_jacobs" -> state.irvinMissionProgress / 100f
                "paul_jacobs" -> state.paulMissionProgress / 100f
                "president_trump" -> state.trumpEndorsementProgress / 100f
                else -> person.loyalty / 100f
            }

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, if (person.id == "cristy_lamon" && !state.cristyEliminated) palette.crimson.copy(alpha = 0.6f) else palette.border)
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
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = person.name,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${person.role} · ${person.faction}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = badgeColor.copy(alpha = 0.16f)
                        ) {
                            Text(
                                text = person.traitTag,
                                style = MaterialTheme.typography.labelSmall,
                                color = badgeColor,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        LinearProgressIndicator(
                            progress = { metricProgress.coerceIn(0f, 1f) },
                            modifier = Modifier
                                .weight(1f)
                                .height(5.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = badgeColor,
                            trackColor = palette.gridLine
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = metricText,
                            style = MonoMetricSmall,
                            color = badgeColor
                        )
                    }
                    Text(
                        text = person.bio,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Career Event Chronicle
        item(key = "chronicle_header") {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 6.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.History,
                    contentDescription = null,
                    tint = palette.cyan,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "SEMI-ANNUAL CHRONICLE",
                    style = MaterialTheme.typography.labelMedium,
                    color = palette.cyan
                )
            }
        }

        items(state.logs, key = { it.id }) { entry ->
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                border = BorderStroke(1.dp, palette.gridLine)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "AGE ${entry.age} · H${entry.halfYear}",
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.amber
                        )
                        Text(
                            text = entry.category.tag,
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.cyan
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = entry.headline,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = entry.detail,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun ReqPill(text: String, met: Boolean) {
    val palette = LocalSiliconPalette.current
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = if (met) palette.emeraldContainer else palette.gridLine
    ) {
        Text(
            text = if (met) "✓ $text" else text,
            style = MaterialTheme.typography.labelSmall,
            color = if (met) palette.emerald else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}
