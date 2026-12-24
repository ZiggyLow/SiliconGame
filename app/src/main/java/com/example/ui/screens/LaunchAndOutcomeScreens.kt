package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.Difficulty
import com.example.model.GameOutcome
import com.example.ui.theme.LocalSiliconPalette
import com.example.ui.theme.MonoMetricLarge
import com.example.ui.theme.MonoMetricMedium

@Composable
fun LaunchBriefingScreen(
    selectedDifficulty: Difficulty,
    onSelectDifficulty: (Difficulty) -> Unit,
    onStartCareer: () -> Unit,
    onReplayIntro: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val palette = LocalSiliconPalette.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 600.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .clip(RoundedCornerShape(20.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_lab_banner_1798053709727),
                    contentDescription = stringResource(id = R.string.cd_lab_banner),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    MaterialTheme.colorScheme.background.copy(alpha = 0.88f)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(18.dp)
                ) {
                    Surface(shape = RoundedCornerShape(6.dp), color = palette.cyanContainer) {
                        Text(
                            text = stringResource(id = R.string.launch_tagline),
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.cyan,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = stringResource(id = R.string.app_name),
                        style = MaterialTheme.typography.displaySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Qualcomm PMIC · 4-Way DC · SPX/NDX · San Diego HQ",
                        style = MaterialTheme.typography.titleSmall,
                        color = palette.amber
                    )
                }
            }

            Text(
                text = stringResource(id = R.string.launch_subtitle),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.9f),
                border = BorderStroke(1.dp, palette.border)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "6-MONTH MANDATE (AGE 24 H1 → AGE 65)",
                        style = MaterialTheme.typography.labelMedium,
                        color = palette.cyan
                    )
                    MissionBullet(
                        icon = Icons.Filled.Groups,
                        color = palette.amber,
                        title = "10 Ranks + Progressive Tenure",
                        detail = "Wait 1 yr → Sr, 2 yrs → Staff, 3 yrs → Sr Staff, 4 yrs → Principal—then it's a free-for-all to unseat CEO Cristy Lamon while surviving Dr Christmas Tree, Koala Walker & AK47."
                    )
                    MissionBullet(
                        icon = Icons.Filled.Bolt,
                        color = palette.cyan,
                        title = "Founders & President Trump Endorsement",
                        detail = "Unlock Irvin Jacobs, Paul Jacobs (gala model intros), and President Trump's Tariff Shield to ease tariffs and China chip limits."
                    )
                    MissionBullet(
                        icon = Icons.Filled.TrendingUp,
                        color = palette.emerald,
                        title = "4-Way DC, 5-Way Mobile & BYD Auto/IoT",
                        detail = "Battle Nvidia/Intel/AMD in Data Centers, Apple/MediaTek/Samsung/Huawei in Mobile, and BYD in vertical EVs—tracked against S&P 500 & Nasdaq 100."
                    )
                    MissionBullet(
                        icon = Icons.Filled.Public,
                        color = palette.crimson,
                        title = "Espionage, SD Disasters & Singularity",
                        detail = "Stop MegaSpeed insiders and Russian tech-theft rings, weather San Diego quakes/wildfires, and contain AI before humanity is obsolete."
                    )
                }
            }

            Text(
                text = "SELECT SIMULATION TRACK",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Difficulty.entries.forEach { diff ->
                    val selected = diff == selectedDifficulty
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { onSelectDifficulty(diff) }
                            .testTag("difficulty_${diff.name.lowercase()}"),
                        shape = RoundedCornerShape(14.dp),
                        color = if (selected) palette.cyanContainer else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(
                            width = if (selected) 2.dp else 1.dp,
                            color = if (selected) palette.cyan else palette.border
                        )
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = diff.label,
                                style = MaterialTheme.typography.titleMedium,
                                color = if (selected) palette.cyan else MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = diff.subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            Button(
                onClick = onStartCareer,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .testTag("start_career_button"),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = palette.cyan,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Icon(imageVector = Icons.Filled.PlayArrow, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(id = R.string.btn_start_career),
                    style = MaterialTheme.typography.titleMedium
                )
            }

            OutlinedButton(
                onClick = onReplayIntro,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("watch_intro_button"),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, palette.amber.copy(alpha = 0.7f))
            ) {
                Icon(imageVector = Icons.Filled.Refresh, contentDescription = null, tint = palette.amber)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Watch Intro · Koala, Tree & Lemon Dance",
                    style = MaterialTheme.typography.labelLarge,
                    color = palette.amber
                )
            }
        }
    }
}

@Composable
private fun MissionBullet(
    icon: ImageVector,
    color: Color,
    title: String,
    detail: String
) {
    Row(verticalAlignment = Alignment.Top) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = color,
            modifier = Modifier.padding(top = 2.dp).size(18.dp)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Column {
            Text(text = title, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface)
            Text(text = detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun OutcomeScreen(
    outcome: GameOutcome,
    onRestart: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSiliconPalette.current

    val (bannerRes, badge, headline, body, accent, gradeText, stats) = when (outcome) {
        is GameOutcome.VictorySiliconEmperor -> OutcomeDisplay(
            bannerRes = R.drawable.img_datacenter_banner_1798053710468,
            badge = "VICTORY · SILICON EMPEROR",
            headline = "Qualcomm Claims #1 of 4 Before Age 65!",
            body = "You climbed all 10 ranks, ousted CEO Cristy Lamon, beat Nvidia (${String.format("%.1f", outcome.nvidiaShare)}%), Intel (${String.format("%.1f", outcome.intelShare)}%), and AMD (${String.format("%.1f", outcome.amdShare)}%) in Data Centers, and kept humanity relevant at Age ${outcome.finalAge} H${outcome.finalHalfYear}.",
            accent = palette.cyan,
            gradeText = outcome.grade,
            stats = listOf(
                "Victory" to "Age ${outcome.finalAge} H${outcome.finalHalfYear}",
                "Qualcomm DC" to "${String.format("%.1f", outcome.qualcommShare)}%",
                "QCOM vs NDX" to "${String.format("%.0f", outcome.qcomIndex)} vs ${String.format("%.0f", outcome.ndxIndex)}",
                "QCOM vs SPX" to "${String.format("%.0f", outcome.qcomIndex)} vs ${String.format("%.0f", outcome.spxIndex)}"
            )
        )

        is GameOutcome.DefeatPmicBlowup -> OutcomeDisplay(
            bannerRes = R.drawable.img_lab_banner_1798053709727,
            badge = "PMIC CATASTROPHE · MAGIC SMOKE",
            headline = "Silicon Blow-Up Ended Your Run",
            body = outcome.reason,
            accent = palette.crimson,
            gradeText = "F",
            stats = listOf(
                "Final Time" to "Age ${outcome.finalAge} H${outcome.finalHalfYear}",
                "Final Rank" to outcome.rankTitle,
                "Peak Temp" to "${outcome.peakTempC}°C",
                "Cause" to "PMIC Failure"
            )
        )

        is GameOutcome.DefeatPoliticsOusted -> OutcomeDisplay(
            bannerRes = R.drawable.img_lab_banner_1798053709727,
            badge = "BOARDROOM COUP · OUSTED",
            headline = "Outmaneuvered in Office Politics",
            body = outcome.reason,
            accent = palette.amber,
            gradeText = "D",
            stats = listOf(
                "Final Age" to "${outcome.finalAge} yrs",
                "Final Rank" to outcome.rankTitle,
                "Clout" to "0%",
                "Cause" to "Cristy Coup"
            )
        )

        is GameOutcome.DefeatSingularity -> OutcomeDisplay(
            bannerRes = R.drawable.img_singularity_art_1798053711440,
            badge = "SINGULARITY EVENT · HUMANITY OBSOLETE",
            headline = "Autonomous Silicon Replaced Humanity",
            body = outcome.reason,
            accent = palette.violet,
            gradeText = "Ω",
            stats = listOf(
                "Final Time" to "Age ${outcome.finalAge} H${outcome.finalHalfYear}",
                "Final Rank" to outcome.rankTitle,
                "Singularity" to "100%",
                "Status" to "Obsolete"
            )
        )

        is GameOutcome.DefeatMandatoryRetirement -> OutcomeDisplay(
            bannerRes = R.drawable.img_datacenter_banner_1798053710468,
            badge = "MANDATORY RETIREMENT · AGE 65",
            headline = "The Clock Ran Out at Age 65",
            body = "You retired as ${outcome.rankTitle} with Qualcomm at ${String.format("%.1f", outcome.qualcommShare)}% Data Center share (Nvidia ${String.format("%.1f", outcome.nvidiaShare)}%). QCOM finished at ${String.format("%.0f", outcome.qcomIndex)} vs S&P 500 ${String.format("%.0f", outcome.spxIndex)} & Nasdaq 100 ${String.format("%.0f", outcome.ndxIndex)}.",
            accent = palette.amber,
            gradeText = outcome.grade,
            stats = listOf(
                "Final Rank" to outcome.rankTitle,
                "Qualcomm DC" to "${String.format("%.1f", outcome.qualcommShare)}%",
                "QCOM Index" to String.format("%.0f", outcome.qcomIndex),
                "Valuation" to "$${outcome.valuationB}B"
            )
        )

        GameOutcome.Ongoing -> return
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 600.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .clip(RoundedCornerShape(20.dp))
            ) {
                Image(
                    painter = painterResource(id = bannerRes),
                    contentDescription = headline,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, MaterialTheme.colorScheme.background)
                            )
                        )
                )
                Surface(
                    modifier = Modifier.align(Alignment.TopEnd).padding(14.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                    border = BorderStroke(1.5.dp, accent)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        Text("GRADE", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(gradeText, style = MonoMetricLarge, color = accent)
                    }
                }
                Column(modifier = Modifier.align(Alignment.BottomStart).padding(16.dp)) {
                    Text(badge, style = MaterialTheme.typography.labelMedium, color = accent)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(headline, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onBackground)
                }
            }

            Text(body, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                stats.chunked(2).forEach { rowItems ->
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        rowItems.forEach { (k, v) ->
                            Surface(
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                border = BorderStroke(1.dp, palette.border)
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(k, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(v, style = MonoMetricMedium, color = MaterialTheme.colorScheme.onSurface)
                                }
                            }
                        }
                    }
                }
            }

            Button(
                onClick = onRestart,
                modifier = Modifier.fillMaxWidth().height(54.dp).testTag("play_again_button"),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = accent,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Icon(Icons.Filled.Refresh, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(id = R.string.btn_new_career), style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

private data class OutcomeDisplay(
    val bannerRes: Int,
    val badge: String,
    val headline: String,
    val body: String,
    val accent: Color,
    val gradeText: String,
    val stats: List<Pair<String, String>>
)

@Composable
fun EngineeringGuideDialog(onDismiss: () -> Unit) {
    val palette = LocalSiliconPalette.current
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Memory, contentDescription = null, tint = palette.cyan)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Silicon Ascent Briefing", style = MaterialTheme.typography.titleLarge)
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("6-MONTH CLIMB & TENURE", style = MaterialTheme.typography.labelMedium, color = palette.cyan)
                Text(
                    text = "Each turn is 6 Months (H1 / H2, Age 24 → 65). Tenure gates: Sr Engineer 1 yr, Staff 2 yrs, Sr Staff 3 yrs, Principal 4 yrs. After Principal, promotions are a free-for-all—just hit stats & drop CEO Cristy Lamon to 0% Board Grip.",
                    style = MaterialTheme.typography.bodySmall
                )
                Text("CAST, TRADE & ESPIONAGE", style = MaterialTheme.typography.labelMedium, color = palette.amber)
                Text(
                    text = "• Sr Dr Christmas Tree: Pure evil & silly saboteur.\n• VP Koala Walker & Intern AK47: Vacation king & report-only intern.\n• Irvin & Paul Jacobs + President Trump: Complete clean PMIC, VIP gala & U.S. manufacturing missions to unlock shields and cut tariffs/China chip limits.\n• Espionage: Audit MegaSpeed insider leaks and Russian tech-theft rings before they hit 100%.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text("MULTI-FRONT WARS", style = MaterialTheme.typography.labelMedium, color = palette.emerald)
                Text(
                    text = "Beat Nvidia, Intel & AMD in Data Centers, defend Mobile against Apple/MediaTek/Samsung Exynos/Huawei (China), hold Auto/IoT against BYD, and outperform S&P 500 & Nasdaq 100.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss, modifier = Modifier.testTag("guide_dismiss_button")) {
                Text("Got It", color = palette.cyan)
            }
        }
    )
}
