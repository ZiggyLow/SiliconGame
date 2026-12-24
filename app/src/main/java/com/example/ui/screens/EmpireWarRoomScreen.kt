package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.example.model.GameState
import com.example.ui.components.AmdRedOrange
import com.example.ui.components.AppleSlate
import com.example.ui.components.FourWayDataCenterChart
import com.example.ui.components.HuaweiCrimson
import com.example.ui.components.IntelBlue
import com.example.ui.components.LegendDot
import com.example.ui.components.MediaTekGold
import com.example.ui.components.MultiSegmentShareBar
import com.example.ui.components.SamsungIndigo
import com.example.ui.components.StockBenchmarkChart
import com.example.ui.theme.LocalSiliconPalette
import com.example.ui.theme.MonoMetricMedium
import com.example.ui.theme.MonoMetricSmall
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EmpireWarRoomScreen(
    state: GameState,
    onPivotRatioChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSiliconPalette.current

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // War Room Hero Banner
        item(key = "dc_hero") {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
                    .clip(RoundedCornerShape(18.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_datacenter_banner_1798053710468),
                    contentDescription = stringResource(id = R.string.cd_datacenter_banner),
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
                                    MaterialTheme.colorScheme.background.copy(alpha = 0.92f)
                                )
                            )
                        )
                )
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Column {
                        Text(
                            text = "QUALCOMM MARKET CAP",
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.cyan
                        )
                        Text(
                            text = "$${state.valuationB}B",
                            style = MaterialTheme.typography.displaySmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (state.isNumberOneInDataCenter) palette.emeraldContainer else palette.cyanContainer,
                        border = BorderStroke(
                            1.dp,
                            if (state.isNumberOneInDataCenter) palette.emerald else palette.cyan
                        )
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.EmojiEvents,
                                contentDescription = null,
                                tint = if (state.isNumberOneInDataCenter) palette.emerald else palette.cyan,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (state.isNumberOneInDataCenter) "#1 OF 4 TITANS" else "4-WAY CHALLENGER",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (state.isNumberOneInDataCenter) palette.emerald else palette.cyan
                            )
                        }
                    }
                }
            }
        }

        // Stock Benchmark Chart: QCOM vs S&P 500 vs Nasdaq 100
        item(key = "stock_benchmarks") {
            StockBenchmarkChart(
                history = state.history,
                qcomIndex = state.qcomIndex,
                spxIndex = state.spxIndex,
                ndxIndex = state.ndxIndex
            )
        }

        // 4-Way Data Center War: Qualcomm vs Nvidia vs Intel vs AMD
        item(key = "four_way_dc") {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                border = BorderStroke(1.dp, palette.border)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "4-WAY DATA CENTER WAR",
                        style = MaterialTheme.typography.labelMedium,
                        color = palette.cyan
                    )
                    MultiSegmentShareBar(
                        segments = listOf(
                            state.qualcommDcShare to palette.cyan,
                            state.nvidiaDcShare to palette.emerald,
                            state.intelDcShare to IntelBlue,
                            state.amdDcShare to AmdRedOrange
                        )
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        LegendDot("Qualcomm ${fmt1(state.qualcommDcShare)}%", palette.cyan)
                        LegendDot("Nvidia ${fmt1(state.nvidiaDcShare)}%", palette.emerald)
                        LegendDot("Intel ${fmt1(state.intelDcShare)}%", IntelBlue)
                        LegendDot("AMD ${fmt1(state.amdDcShare)}%", AmdRedOrange)
                    }
                }
            }
        }

        item(key = "four_way_chart") {
            FourWayDataCenterChart(history = state.history)
        }

        // 5-Way Mobile Market (Apple, MediaTek, Samsung Exynos, Huawei China!)
        item(key = "mobile_five_way") {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                border = BorderStroke(1.dp, palette.border)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Smartphone, null, tint = palette.amber, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "MOBILE 5-WAY FRONT",
                                style = MaterialTheme.typography.labelMedium,
                                color = palette.amber
                            )
                        }
                        Surface(shape = RoundedCornerShape(6.dp), color = HuaweiCrimson.copy(alpha = 0.16f)) {
                            Text(
                                text = "Huawei China ${fmt1(state.huaweiChinaShare)}%",
                                style = MaterialTheme.typography.labelSmall,
                                color = HuaweiCrimson,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                            )
                        }
                    }
                    MultiSegmentShareBar(
                        segments = listOf(
                            state.mobileMarketShare to palette.cyan,
                            state.appleShare to AppleSlate,
                            state.mediatekShare to MediaTekGold,
                            state.samsungExynosShare to SamsungIndigo,
                            state.huaweiShare to HuaweiCrimson
                        )
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        LegendDot("Snapdragon ${fmt1(state.mobileMarketShare)}%", palette.cyan)
                        LegendDot("Apple iPhone ${fmt1(state.appleShare)}%", AppleSlate)
                        LegendDot("MediaTek ${fmt1(state.mediatekShare)}%", MediaTekGold)
                        LegendDot("Samsung Exynos ${fmt1(state.samsungExynosShare)}%", SamsungIndigo)
                        LegendDot("Huawei ${fmt1(state.huaweiShare)}%", HuaweiCrimson)
                    }
                }
            }
        }

        // Automotive & IoT vs BYD Verticalization
        item(key = "auto_iot_byd") {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                border = BorderStroke(1.dp, if (state.bydVerticalThreat >= 65) palette.crimson else palette.border)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.DirectionsCar, null, tint = palette.cyan, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "AUTO & IOT vs BYD VERTICALIZATION",
                                style = MaterialTheme.typography.labelMedium,
                                color = palette.cyan
                            )
                        }
                        Text(
                            text = "${fmt1(state.autoIotShare)}% Share",
                            style = MonoMetricSmall,
                            color = palette.cyan
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Snapdragon Chassis", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(modifier = Modifier.height(4.dp))
                            LinearProgressIndicator(
                                progress = { (state.autoIotShare / 75f).coerceIn(0f, 1f) },
                                modifier = Modifier.fillMaxWidth().height(7.dp).clip(RoundedCornerShape(4.dp)),
                                color = palette.cyan,
                                trackColor = palette.gridLine
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text("BYD Vertical Threat ${state.bydVerticalThreat}%", style = MaterialTheme.typography.labelSmall, color = palette.crimson)
                            Spacer(modifier = Modifier.height(4.dp))
                            LinearProgressIndicator(
                                progress = { (state.bydVerticalThreat / 100f).coerceIn(0f, 1f) },
                                modifier = Modifier.fillMaxWidth().height(7.dp).clip(RoundedCornerShape(4.dp)),
                                color = palette.crimson,
                                trackColor = palette.gridLine
                            )
                        }
                    }
                    Text(
                        text = "Chinese EV leaders like BYD are integrating cockpit, ADAS & PMIC silicon vertically—use Auto/IoT Chassis ops & upgrades to protect growth.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Mobile -> Data Center Pivot Control
        item(key = "pivot_control") {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                border = BorderStroke(1.dp, palette.border)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "MOBILE → DATA CENTER PIVOT",
                            style = MaterialTheme.typography.labelMedium,
                            color = palette.amber
                        )
                        Text(
                            text = "Pivot ${state.pivotProgress}%",
                            style = MonoMetricSmall,
                            color = palette.cyan
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Mobile ${100 - state.dataCenterPivotRatio}%", style = MonoMetricSmall, color = MaterialTheme.colorScheme.onSurface)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Data Center ${state.dataCenterPivotRatio}%", style = MonoMetricSmall, color = palette.cyan)
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(Icons.Filled.Storage, null, tint = palette.cyan, modifier = Modifier.size(16.dp))
                        }
                    }
                    Slider(
                        value = state.dataCenterPivotRatio.toFloat(),
                        onValueChange = { onPivotRatioChange(it.roundToInt()) },
                        valueRange = 10f..85f,
                        enabled = state.canEditPivotRatio,
                        modifier = Modifier.fillMaxWidth().testTag("pivot_ratio_slider"),
                        colors = SliderDefaults.colors(
                            thumbColor = palette.cyan,
                            activeTrackColor = palette.cyan,
                            inactiveTrackColor = palette.gridLine
                        )
                    )
                    if (!state.canEditPivotRatio) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Lock, "Locked", tint = palette.amber, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Reach VP (Rank 7 of 10) to control Qualcomm's Mobile vs Data Center R&D split.",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.amber
                            )
                        }
                    }
                }
            }
        }

        // Trade Policy, Tariffs, Spy Counter-Intel & San Diego HQ Risk
        item(key = "geo_and_intel") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, palette.border)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Public, null, tint = palette.amber, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("TARIFFS & CHINA", style = MaterialTheme.typography.labelSmall, color = palette.amber)
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text("${state.tariffRate}% Tariff · ${state.chinaChipRestriction}% CN", style = MonoMetricSmall, color = MaterialTheme.colorScheme.onSurface)
                                Text(
                                    text = if (state.trumpEndorsed) "Trump Endorsed ✓" else "Endorsement ${state.trumpEndorsementProgress}%",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (state.trumpEndorsed) palette.emerald else palette.amber
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text("SAN DIEGO HQ", style = MaterialTheme.typography.labelSmall, color = if (state.isHqCritical) palette.crimson else palette.cyan)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text("${state.sanDiegoHqIntegrity}% Ready", style = MonoMetricMedium, color = MaterialTheme.colorScheme.onSurface)
                                Text("Quake, fire & power risk", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("MEGASPEED SPY", style = MaterialTheme.typography.labelSmall, color = if (state.megaSpeedSpyThreat >= 65) palette.crimson else palette.amber)
                                Spacer(modifier = Modifier.height(4.dp))
                                LinearProgressIndicator(
                                    progress = { state.megaSpeedSpyThreat / 100f },
                                    modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                                    color = if (state.megaSpeedSpyThreat >= 65) palette.crimson else palette.amber,
                                    trackColor = palette.gridLine
                                )
                                Text("${state.megaSpeedSpyThreat}% Insider Leak Risk", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text("RUSSIAN SPY", style = MaterialTheme.typography.labelSmall, color = if (state.russianSpyThreat >= 65) palette.crimson else palette.violet)
                                Spacer(modifier = Modifier.height(4.dp))
                                LinearProgressIndicator(
                                    progress = { state.russianSpyThreat / 100f },
                                    modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                                    color = if (state.russianSpyThreat >= 65) palette.crimson else palette.violet,
                                    trackColor = palette.gridLine
                                )
                                Text("${state.russianSpyThreat}% Tech-Theft Risk", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = palette.emeraldContainer.copy(alpha = 0.45f),
                    border = BorderStroke(1.dp, palette.emerald.copy(alpha = 0.55f))
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Newspaper,
                            contentDescription = null,
                            tint = palette.emerald,
                            modifier = Modifier.padding(top = 2.dp).size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "COMPETITIVE INTEL · MULTI-FRONT WATCH",
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.emerald
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = state.latestRivalMove,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun fmt1(v: Float): String = String.format("%.1f", v)
