package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.model.CareerRank
import com.example.model.GameOutcome
import com.example.model.GameState
import com.example.model.MainTab
import com.example.ui.components.CleanroomGridBackground
import com.example.ui.components.DecisionExplosionOverlay
import com.example.ui.components.IntroDanceScreen
import com.example.ui.components.rememberBurstShakeOffset
import com.example.ui.screens.CareerLadderScreen
import com.example.ui.screens.CommandScreen
import com.example.ui.screens.EmpireWarRoomScreen
import com.example.ui.screens.EngineeringGuideDialog
import com.example.ui.screens.LaunchBriefingScreen
import com.example.ui.screens.OutcomeScreen
import com.example.ui.screens.PmicTechScreen
import com.example.ui.theme.LocalSiliconPalette
import com.example.ui.theme.MonoMetricSmall
import com.example.viewmodel.EmpireViewModel

@Composable
fun SiliconAscentApp(
    viewModel: EmpireViewModel = viewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val shakeOffset = rememberBurstShakeOffset(state.activeBurst)

    Box(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .offset { shakeOffset }
        ) {
            CleanroomGridBackground()

            when {
                state.showIntro -> {
                    IntroDanceScreen(
                        onFinished = viewModel::dismissIntro
                    )
                }

                !state.isStarted -> {
                    LaunchBriefingScreen(
                        selectedDifficulty = state.difficulty,
                        onSelectDifficulty = viewModel::selectDifficulty,
                        onStartCareer = { viewModel.startNewGame(state.difficulty) },
                        onReplayIntro = viewModel::replayIntro
                    )
                }

                state.outcome != GameOutcome.Ongoing -> {
                    OutcomeScreen(
                        outcome = state.outcome,
                        onRestart = { viewModel.startNewGame(state.difficulty) }
                    )
                }

                else -> {
                    if (state.selectedTab != MainTab.COMMAND) {
                        BackHandler {
                            viewModel.selectTab(MainTab.COMMAND)
                        }
                    }
                    ActiveSimulationShell(
                        state = state,
                        viewModel = viewModel
                    )
                }
            }
        }

        // Explosive non-blocking decision reaction VFX overlay
        DecisionExplosionOverlay(
            burst = state.activeBurst,
            onBurstFinished = viewModel::clearBurst
        )

        if (state.showGuideDialog) {
            EngineeringGuideDialog(
                onDismiss = { viewModel.setGuideDialogVisible(false) }
            )
        }

        state.promotionAnnouncement?.let { promotedRank ->
            val palette = LocalSiliconPalette.current
            AlertDialog(
                onDismissRequest = viewModel::dismissPromotionAnnouncement,
                containerColor = MaterialTheme.colorScheme.surface,
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.WorkspacePremium,
                            contentDescription = null,
                            tint = palette.amber
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Promoted: ${promotedRank.title}")
                    }
                },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = promotedRank.division,
                            style = MaterialTheme.typography.labelMedium,
                            color = palette.cyan
                        )
                        Text(
                            text = promotedRank.summary,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        val nextRank = CareerRank.entries.getOrNull(promotedRank.ordinal + 1)
                        val tenureNote = when {
                            nextRank == null -> "You now hold the CEO seat. Take Qualcomm to #1 in Data Centers!"
                            nextRank.minTenureYears > 0 -> "Next rank (${nextRank.title}) requires ${nextRank.minTenureYears} yr${if (nextRank.minTenureYears > 1) "s" else ""} (${nextRank.minTenureYears * 2} terms)."
                            else -> "Free-for-all track unlocked: ${nextRank.title} has NO tenure wait!"
                        }
                        Text(
                            text = "Semi-annual R&D Budget expanded to $${promotedRank.halfYearBudgetM}M / 6 mo. $tenureNote",
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.amber
                        )
                    }
                },
                confirmButton = {
                    TextButton(
                        onClick = viewModel::dismissPromotionAnnouncement,
                        modifier = Modifier.testTag("promo_dialog_ok")
                    ) {
                        Text("Lead Qualcomm", color = palette.amber)
                    }
                }
            )
        }
    }
}

private data class NavDest(
    val tab: MainTab,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val tag: String
)

private val Destinations = listOf(
    NavDest(MainTab.COMMAND, R.string.nav_command, Icons.Filled.Dashboard, Icons.Outlined.Dashboard, "nav_command"),
    NavDest(MainTab.PMIC_TECH, R.string.nav_pmic_tech, Icons.Filled.Bolt, Icons.Outlined.Bolt, "nav_pmic_tech"),
    NavDest(MainTab.EMPIRE, R.string.nav_empire, Icons.Filled.Public, Icons.Outlined.Public, "nav_empire"),
    NavDest(MainTab.LADDER, R.string.nav_ladder, Icons.Filled.WorkspacePremium, Icons.Outlined.WorkspacePremium, "nav_ladder")
)

@Composable
private fun ActiveSimulationShell(
    state: GameState,
    viewModel: EmpireViewModel
) {
    val palette = LocalSiliconPalette.current

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 680.dp

        if (useRail) {
            Row(modifier = Modifier.fillMaxSize()) {
                NavigationRail(
                    containerColor = MaterialTheme.colorScheme.surface,
                    modifier = Modifier
                        .fillMaxHeight()
                        .statusBarsPadding()
                ) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Destinations.forEach { dest ->
                        val selected = state.selectedTab == dest.tab
                        NavigationRailItem(
                            selected = selected,
                            onClick = { viewModel.selectTab(dest.tab) },
                            modifier = Modifier.testTag(dest.tag),
                            icon = {
                                Icon(
                                    imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                    contentDescription = stringResource(id = dest.labelRes)
                                )
                            },
                            label = { Text(stringResource(id = dest.labelRes)) },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = palette.cyan,
                                selectedTextColor = palette.cyan,
                                indicatorColor = palette.cyanContainer
                            )
                        )
                    }
                }

                Scaffold(
                    containerColor = androidx.compose.ui.graphics.Color.Transparent,
                    contentWindowInsets = WindowInsets.safeDrawing,
                    topBar = {
                        ExecutiveHudTopBar(
                            state = state,
                            onHelp = { viewModel.setGuideDialogVisible(true) },
                            onRestart = { viewModel.startNewGame(state.difficulty) }
                        )
                    },
                    bottomBar = {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            EndTurnActionBar(
                                state = state,
                                onEndTurn = viewModel::endTurn,
                                modifier = Modifier.widthIn(max = 680.dp)
                            )
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        TabScreenContent(
                            state = state,
                            viewModel = viewModel,
                            modifier = Modifier.widthIn(max = 680.dp)
                        )
                    }
                }
            }
        } else {
            Scaffold(
                containerColor = androidx.compose.ui.graphics.Color.Transparent,
                contentWindowInsets = WindowInsets.safeDrawing,
                topBar = {
                    ExecutiveHudTopBar(
                        state = state,
                        onHelp = { viewModel.setGuideDialogVisible(true) },
                        onRestart = { viewModel.startNewGame(state.difficulty) }
                    )
                },
                bottomBar = {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        EndTurnActionBar(
                            state = state,
                            onEndTurn = viewModel::endTurn
                        )
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            tonalElevation = 0.dp
                        ) {
                            Destinations.forEach { dest ->
                                val selected = state.selectedTab == dest.tab
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(dest.tab) },
                                    modifier = Modifier.testTag(dest.tag),
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = stringResource(id = dest.labelRes)
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(id = dest.labelRes),
                                            style = MaterialTheme.typography.labelSmall,
                                            maxLines = 1
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = palette.cyan,
                                        selectedTextColor = palette.cyan,
                                        indicatorColor = palette.cyanContainer,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                TabScreenContent(
                    state = state,
                    viewModel = viewModel,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                )
            }
        }
    }
}

@Composable
private fun EndTurnActionBar(
    state: GameState,
    onEndTurn: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSiliconPalette.current
    val ready = state.selectedChoice != null
    val subtitleText = state.selectedChoice?.title
        ?: "Pick a dilemma decision on Command first"

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.98f),
        border = BorderStroke(1.dp, if (ready) palette.cyan.copy(alpha = 0.65f) else palette.gridLine)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (ready) "H${state.halfYear} READY · TURN ${state.turn}" else "AGE ${state.age} · H${state.halfYear}",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (ready) palette.cyan else palette.amber
                )
                Text(
                    text = subtitleText,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Button(
                onClick = onEndTurn,
                modifier = Modifier
                    .height(48.dp)
                    .testTag("end_turn_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (ready) palette.cyan else palette.amberContainer,
                    contentColor = if (ready) MaterialTheme.colorScheme.onPrimary else palette.amber
                )
            ) {
                val nextLabel = if (state.halfYear == 2) "Age ${state.age + 1} H1" else "H2"
                Text(
                    text = if (ready) {
                        "${stringResource(id = R.string.btn_end_turn)} → $nextLabel"
                    } else {
                        stringResource(id = R.string.btn_choose_decision)
                    },
                    style = MaterialTheme.typography.labelLarge
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun ExecutiveHudTopBar(
    state: GameState,
    onHelp: () -> Unit,
    onRestart: () -> Unit
) {
    val palette = LocalSiliconPalette.current
    Surface(
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
        border = BorderStroke(1.dp, palette.gridLine)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "QUALCOMM",
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.cyan
                    )
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = if (state.yearsRemaining <= 8) palette.crimsonContainer else palette.amberContainer
                    ) {
                        Text(
                            text = "AGE ${state.age} H${state.halfYear} / 65",
                            style = MonoMetricSmall,
                            color = if (state.yearsRemaining <= 8) palette.crimson else palette.amber,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "${state.rank.title} (${state.rank.level}/10) · $${state.budgetM}M",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onHelp,
                    modifier = Modifier.testTag("hud_help_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.HelpOutline,
                        contentDescription = stringResource(id = R.string.cd_guide_help),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(22.dp)
                    )
                }
                IconButton(
                    onClick = onRestart,
                    modifier = Modifier.testTag("hud_restart_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Refresh,
                        contentDescription = stringResource(id = R.string.cd_reset_run),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun TabScreenContent(
    state: GameState,
    viewModel: EmpireViewModel,
    modifier: Modifier = Modifier
) {
    when (state.selectedTab) {
        MainTab.COMMAND -> CommandScreen(
            state = state,
            onSelectChoice = viewModel::selectEventChoice,
            onQuickOp = viewModel::performQuickOperation,
            onActivateFounderPower = viewModel::activateFounderPower,
            onClaimPromotion = viewModel::requestPromotion,
            modifier = modifier
        )

        MainTab.PMIC_TECH -> PmicTechScreen(
            state = state,
            onSelectPowerMode = viewModel::setPowerRailMode,
            onPurchaseUpgrade = viewModel::purchaseUpgrade,
            modifier = modifier
        )

        MainTab.EMPIRE -> EmpireWarRoomScreen(
            state = state,
            onPivotRatioChange = viewModel::setDataCenterPivotRatio,
            modifier = modifier
        )

        MainTab.LADDER -> CareerLadderScreen(
            state = state,
            onClaimPromotion = viewModel::requestPromotion,
            modifier = modifier
        )
    }
}
