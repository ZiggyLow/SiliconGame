package com.example.viewmodel

import androidx.lifecycle.ViewModel
import com.example.data.ScenarioRepository
import com.example.model.ActionBurst
import com.example.model.BurstStyle
import com.example.model.CareerLogEntry
import com.example.model.CareerRank
import com.example.model.Difficulty
import com.example.model.EventCategory
import com.example.model.FounderPower
import com.example.model.GameOutcome
import com.example.model.GameState
import com.example.model.HistoryPoint
import com.example.model.MainTab
import com.example.model.PowerRailMode
import com.example.model.QuarterlyEvent
import com.example.model.QuickOperation
import com.example.model.TauntCharacter
import com.example.model.TechUpgrade
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.math.roundToInt
import kotlin.random.Random

class EmpireViewModel : ViewModel() {

    private val _state = MutableStateFlow(GameState())
    val state: StateFlow<GameState> = _state.asStateFlow()

    private val seenRecentEventIds = ArrayDeque<String>()
    private var nextLogId = 1
    private var nextBurstId = 1L

    fun dismissIntro() {
        _state.update { it.copy(showIntro = false) }
    }

    fun replayIntro() {
        _state.update { it.copy(showIntro = true, activeBurst = null) }
    }

    fun clearBurst(burstId: Long) {
        _state.update { current ->
            if (current.activeBurst?.id == burstId) current.copy(activeBurst = null) else current
        }
    }

    private val koalaTaunts = listOf(
        "Nice move! Still on PTO!",
        "Cool spreadsheet. BRB Byron Bay!",
        "You work, I sip coconuts!",
        "Wake me up when you hit VP!"
    )
    private val treeTaunts = listOf(
        "HEH HEH! Needs more chaos!",
        "Oops, I nudged your power rail!",
        "Shedding pine on your bonus!",
        "Pure evil, totally silly!"
    )
    private val aliceTaunts = listOf(
        "Cute schematics—thanks!",
        "MegaSpeed sends regards!",
        "Catch me if you can!",
        "Nice lock... too bad I copied it!"
    )
    private val trioTaunts = listOf(
        "ALL THREE OF US? GOOD LUCK!",
        "PTO + CHAOS + MEGASPEED!"
    )

    private fun pickTauntCharacter(id: Long, hint: TauntCharacter? = null): TauntCharacter {
        if (hint != null) return hint
        return when ((id % 4).toInt()) {
            0 -> TauntCharacter.KOALA_WALKER
            1 -> TauntCharacter.CHRISTMAS_TREE
            2 -> TauntCharacter.ALICE_HUANG_SPY
            else -> TauntCharacter.CHRISTMAS_TREE
        }
    }

    private fun pickTauntLine(char: TauntCharacter, id: Long, override: String? = null): String {
        if (!override.isNullOrBlank()) return override
        return when (char) {
            TauntCharacter.KOALA_WALKER -> koalaTaunts[(id % koalaTaunts.size).toInt()]
            TauntCharacter.CHRISTMAS_TREE -> treeTaunts[(id % treeTaunts.size).toInt()]
            TauntCharacter.ALICE_HUANG_SPY -> aliceTaunts[(id % aliceTaunts.size).toInt()]
            TauntCharacter.TRIO_CHAOS -> trioTaunts[(id % trioTaunts.size).toInt()]
            TauntCharacter.NONE -> ""
        }
    }

    private fun makeBurst(
        style: BurstStyle,
        headline: String,
        subline: String,
        chips: List<String> = emptyList(),
        intensity: Float = 1.0f,
        shakeMagnitude: Float = 1.0f,
        includeMegaSpeedFlyby: Boolean = false,
        tauntCharacter: TauntCharacter? = null,
        tauntLine: String? = null
    ): ActionBurst {
        val id = nextBurstId++
        val chosen = pickTauntCharacter(id, tauntCharacter)
        val line = pickTauntLine(chosen, id, tauntLine)
        return ActionBurst(
            id = id,
            style = style,
            headline = headline,
            subline = subline,
            chips = chips,
            intensity = intensity,
            shakeMagnitude = shakeMagnitude,
            includeMegaSpeedFlyby = includeMegaSpeedFlyby || chosen == TauntCharacter.ALICE_HUANG_SPY || chosen == TauntCharacter.TRIO_CHAOS,
            tauntCharacter = chosen,
            tauntLine = line
        )
    }

    fun selectDifficulty(difficulty: Difficulty) {
        _state.update { it.copy(difficulty = difficulty) }
    }

    fun startNewGame(difficulty: Difficulty = _state.value.difficulty) {
        seenRecentEventIds.clear()
        nextLogId = 1
        val initialEvent = ScenarioRepository.events.firstOrNull { it.id == "trump_trade_summit" }
            ?: pickEventForRank(CareerRank.ENGINEER, 1)
        seenRecentEventIds.addLast(initialEvent.id)

        val initialHistory = listOf(
            HistoryPoint(
                turn = 1,
                age = 24,
                halfYear = 1,
                qualcommDcShare = 3.5f,
                nvidiaDcShare = 66.0f,
                intelDcShare = 16.5f,
                amdDcShare = 14.0f,
                qcomIndex = 100.0f,
                spxIndex = 100.0f,
                ndxIndex = 100.0f,
                valuationB = 152,
                singularity = 6
            )
        )
        val startLog = CareerLogEntry(
            id = nextLogId++,
            age = 24,
            halfYear = 1,
            headline = "Joined Qualcomm PMIC Team · Age 24 H1",
            detail = "6-month turns! Tenure: 1y→Sr, 2y→Staff, 3y→Sr Staff, 4y→Principal, then free-for-all to CEO. Earn Trump's endorsement & stop MegaSpeed/Russian spies.",
            category = EventCategory.CAREER_MILESTONE
        )

        _state.value = GameState(
            showIntro = false,
            isStarted = true,
            difficulty = difficulty,
            selectedTab = MainTab.COMMAND,
            turn = 1,
            year = 1,
            halfYear = 1,
            age = 24,
            lastPromotionTurn = 1,
            rank = CareerRank.ENGINEER,
            careerXp = 20,
            budgetM = 70,
            valuationB = 152,
            pmicHealth = 86,
            junctionTempC = 64,
            politicalClout = 58,
            singularityIndex = 6,
            sanDiegoHqIntegrity = 90,
            geopoliticalTension = 28,
            tariffRate = 22,
            chinaChipRestriction = 35,
            trumpEndorsementProgress = 0,
            trumpEndorsed = false,
            trumpPowerCooldown = 0,
            megaSpeedSpyThreat = 18,
            russianSpyThreat = 15,
            cristyBoardGrip = 100,
            cristyEliminated = false,
            irvinMissionProgress = 0,
            irvinPowerUnlocked = false,
            irvinPowerCooldown = 0,
            paulMissionProgress = 0,
            paulDatesMatched = 0,
            paulPowerUnlocked = false,
            paulPowerCooldown = 0,
            dataCenterPivotRatio = 15,
            pivotProgress = 5,
            qualcommDcShare = 3.5f,
            nvidiaDcShare = 66.0f,
            intelDcShare = 16.5f,
            amdDcShare = 14.0f,
            mobileMarketShare = 26.0f,
            appleShare = 24.0f,
            mediatekShare = 25.0f,
            samsungExynosShare = 11.0f,
            huaweiShare = 14.0f,
            huaweiChinaShare = 44.0f,
            autoIotShare = 36.0f,
            bydVerticalThreat = 34,
            qcomIndex = 100.0f,
            spxIndex = 100.0f,
            ndxIndex = 100.0f,
            powerRailMode = PowerRailMode.NOMINAL,
            actionPointsLeft = 2,
            maxActionPoints = 2,
            stakeholders = ScenarioRepository.initialStakeholders(),
            currentEvent = initialEvent,
            selectedChoiceId = null,
            history = initialHistory,
            logs = listOf(startLog),
            outcome = GameOutcome.Ongoing
        )
    }

    fun selectTab(tab: MainTab) {
        _state.update { it.copy(selectedTab = tab) }
    }

    fun setGuideDialogVisible(visible: Boolean) {
        _state.update { it.copy(showGuideDialog = visible) }
    }

    fun dismissPromotionAnnouncement() {
        _state.update { it.copy(promotionAnnouncement = null) }
    }

    fun setPowerRailMode(mode: PowerRailMode) {
        _state.update { current ->
            if (current.outcome != GameOutcome.Ongoing) return@update current
            current.copy(powerRailMode = mode)
        }
    }

    fun setDataCenterPivotRatio(ratio: Int) {
        _state.update { current ->
            if (!current.canEditPivotRatio || current.outcome != GameOutcome.Ongoing) return@update current
            current.copy(dataCenterPivotRatio = ratio.coerceIn(10, 85))
        }
    }

    fun selectEventChoice(choiceId: String) {
        _state.update { current ->
            if (current.outcome != GameOutcome.Ongoing) return@update current
            val event = current.currentEvent ?: return@update current
            if (event.choices.none { it.id == choiceId }) return@update current
            current.copy(selectedChoiceId = choiceId)
        }
    }

    fun activateFounderPower(power: FounderPower) {
        _state.update { current ->
            if (current.outcome != GameOutcome.Ongoing) return@update current
            when (power) {
                FounderPower.IRVIN_JACOBS -> {
                    if (!current.irvinPowerUnlocked || current.irvinPowerCooldown > 0) return@update current
                    val log = CareerLogEntry(
                        id = nextLogId++,
                        age = current.age,
                        halfYear = current.halfYear,
                        headline = "Activated Irvin Jacobs: Founder's Shield!",
                        detail = "+22% PMIC, -16°C, +15 HQ, +12 Clout, -8% Singularity.",
                        category = EventCategory.FOUNDER_MISSION
                    )
                    val updated = current.copy(
                        pmicHealth = (current.pmicHealth + 22).coerceIn(0, 100),
                        junctionTempC = (current.junctionTempC - 16).coerceIn(44, 130),
                        sanDiegoHqIntegrity = (current.sanDiegoHqIntegrity + 15).coerceIn(0, 100),
                        politicalClout = (current.politicalClout + 12).coerceIn(0, 100),
                        singularityIndex = (current.singularityIndex - 8).coerceIn(0, 100),
                        irvinPowerCooldown = 5,
                        lastOutcomeBanner = "Irvin Jacobs' Founder's Shield activated! Cleanroom stabilized & board inspired.",
                        activeBurst = makeBurst(
                            style = BurstStyle.FOUNDER_ULTIMATE,
                            headline = "IRVIN JACOBS: SHIELD!",
                            subline = "Cleanroom stabilized & board inspired",
                            chips = listOf("+22% PMIC", "-16°C", "+15 HQ", "-8% Sing"),
                            intensity = 1.45f,
                            shakeMagnitude = 1.35f
                        ),
                        logs = (listOf(log) + current.logs).take(35)
                    )
                    evaluateProgressionAndOutcome(updated)
                }

                FounderPower.PAUL_JACOBS -> {
                    if (!current.paulPowerUnlocked || current.paulPowerCooldown > 0) return@update current
                    val log = CareerLogEntry(
                        id = nextLogId++,
                        age = current.age,
                        halfYear = current.halfYear,
                        headline = "Activated Paul Jacobs: Gala Catalyst!",
                        detail = "+$140M, +10 Clout, -15% Cristy Grip, +3.0% DC, +7% QCOM Stock.",
                        category = EventCategory.FOUNDER_MISSION
                    )
                    val nextCristy = (current.cristyBoardGrip - 15).coerceIn(0, 100)
                    val updated = current.copy(
                        budgetM = current.budgetM + 140,
                        politicalClout = (current.politicalClout + 10).coerceIn(0, 100),
                        cristyBoardGrip = nextCristy,
                        cristyEliminated = current.cristyEliminated || nextCristy <= 0,
                        qualcommDcShare = (current.qualcommDcShare + 3.0f).coerceAtMost(90f),
                        nvidiaDcShare = (current.nvidiaDcShare - 1.5f).coerceAtLeast(5f),
                        intelDcShare = (current.intelDcShare - 0.8f).coerceAtLeast(2f),
                        amdDcShare = (current.amdDcShare - 0.7f).coerceAtLeast(2f),
                        qcomIndex = current.qcomIndex * 1.07f,
                        paulPowerCooldown = 5,
                        lastOutcomeBanner = "Paul Jacobs' Gala Catalyst ignited investors! +$140M & +7% QCOM stock pop.",
                        activeBurst = makeBurst(
                            style = BurstStyle.GALA_FIREWORKS,
                            headline = "PAUL JACOBS: GALA BLAST!",
                            subline = "Investors dazzled across San Diego",
                            chips = listOf("+$140M", "+3.0% DC", "+7% QCOM", "-15% Cristy"),
                            intensity = 1.45f,
                            shakeMagnitude = 1.25f
                        ),
                        logs = (listOf(log) + current.logs).take(35)
                    )
                    evaluateProgressionAndOutcome(updated)
                }

                FounderPower.TRUMP_ENDORSEMENT -> {
                    if (!current.trumpEndorsed || current.trumpPowerCooldown > 0) return@update current
                    val log = CareerLogEntry(
                        id = nextLogId++,
                        age = current.age,
                        halfYear = current.halfYear,
                        headline = "Activated President Trump: Tariff Shield!",
                        detail = "-12% Tariffs, -14 China Chip Limits, +$110M, +10 Clout, +5% QCOM Stock.",
                        category = EventCategory.GEOPOLITICS
                    )
                    val updated = current.copy(
                        tariffRate = (current.tariffRate - 12).coerceIn(0, 60),
                        chinaChipRestriction = (current.chinaChipRestriction - 14).coerceIn(5, 100),
                        budgetM = current.budgetM + 110,
                        politicalClout = (current.politicalClout + 10).coerceIn(0, 100),
                        qcomIndex = current.qcomIndex * 1.05f,
                        trumpPowerCooldown = 5,
                        lastOutcomeBanner = "Presidential Trade Exemption enacted! -12% Tariffs, -14% China Limits & +$110M boost.",
                        activeBurst = makeBurst(
                            style = BurstStyle.TRADE_SHIELD,
                            headline = "TARIFF SHIELD ENACTED!",
                            subline = "Presidential exemption ignites QCOM",
                            chips = listOf("-12% Tariff", "-14% CN Lim", "+$110M", "+5% QCOM"),
                            intensity = 1.45f,
                            shakeMagnitude = 1.3f
                        ),
                        logs = (listOf(log) + current.logs).take(35)
                    )
                    evaluateProgressionAndOutcome(updated)
                }
            }
        }
    }

    fun performQuickOperation(op: QuickOperation) {
        _state.update { current ->
            if (current.outcome != GameOutcome.Ongoing) return@update current
            if (current.actionPointsLeft <= 0) return@update current
            if (current.budgetM < op.costM) return@update current

            var pmic = current.pmicHealth
            var temp = current.junctionTempC
            var hq = current.sanDiegoHqIntegrity
            var politics = current.politicalClout
            var cristy = current.cristyBoardGrip
            var xp = current.careerXp
            var pivot = current.pivotProgress
            var qcDc = current.qualcommDcShare
            var nvDc = current.nvidiaDcShare
            var inDc = current.intelDcShare
            var amdDc = current.amdDcShare
            var autoIot = current.autoIotShare
            var byd = current.bydVerticalThreat
            var singularity = current.singularityIndex
            var paulProg = current.paulMissionProgress
            var paulDates = current.paulDatesMatched
            var paulUnlocked = current.paulPowerUnlocked
            var irvinProg = current.irvinMissionProgress
            var irvinUnlocked = current.irvinPowerUnlocked
            var trumpProg = current.trumpEndorsementProgress
            var trumpEndorsed = current.trumpEndorsed
            var tariff = current.tariffRate
            var chinaLim = current.chinaChipRestriction
            var megaSpy = current.megaSpeedSpyThreat
            var rusSpy = current.russianSpyThreat
            var qcomIdx = current.qcomIndex
            val banner: String

            when (op) {
                QuickOperation.VI_STRESS_SWEEP -> {
                    pmic = (pmic + 12).coerceIn(0, 100)
                    temp = (temp - 10).coerceIn(42, 130)
                    hq = (hq + 6).coerceIn(0, 100)
                    xp += 32
                    irvinProg = (irvinProg + 16).coerceIn(0, 100)
                    if (!irvinUnlocked && irvinProg >= 100) irvinUnlocked = true
                    banner = "VI Thermal Sweep stabilized rails (+12% PMIC, -10°C, +6 HQ, +16% Irvin)."
                }

                QuickOperation.EXEC_COALITION -> {
                    politics = (politics + 10).coerceIn(0, 100)
                    cristy = (cristy - 10).coerceIn(0, 100)
                    xp += 45
                    banner = "Exec coalition chipped at CEO Cristy Lamon's grip (-10% Grip, +10 Clout, +45 XP)."
                }

                QuickOperation.DATACENTER_SPRINT -> {
                    val gain = 1.8f + current.rank.level * 0.3f
                    pivot = (pivot + 7).coerceIn(0, 100)
                    qcDc = (qcDc + gain).coerceAtMost(90f)
                    nvDc = (nvDc - gain * 0.5f).coerceAtLeast(5f)
                    inDc = (inDc - gain * 0.28f).coerceAtLeast(2f)
                    amdDc = (amdDc - gain * 0.22f).coerceAtLeast(2f)
                    temp = (temp + 5).coerceIn(42, 130)
                    singularity = (singularity + 2).coerceIn(0, 100)
                    qcomIdx *= 1.022f
                    xp += 38
                    banner = "Data Center sprint gained +${String.format("%.1f", gain)}% share vs Nvidia, Intel & AMD!"
                }

                QuickOperation.HUMAN_GUARDRAIL -> {
                    singularity = (singularity - 12).coerceIn(0, 100)
                    politics = (politics + 4).coerceIn(0, 100)
                    banner = "Installed hardware human-in-the-loop compute fuse (-12% Singularity)."
                }

                QuickOperation.AUTO_IOT_DEFENSE -> {
                    autoIot = (autoIot + 3.5f).coerceAtMost(75f)
                    byd = (byd - 8).coerceIn(5, 100)
                    qcomIdx *= 1.015f
                    xp += 32
                    banner = "Expanded Snapdragon Auto & IoT Chassis (+3.5% share, -8 BYD Threat)."
                }

                QuickOperation.PAUL_GALA_SCOUT -> {
                    paulDates += 1
                    paulProg = (paulProg + 34).coerceIn(0, 100)
                    politics = (politics + 5).coerceIn(0, 100)
                    qcomIdx *= 1.018f
                    val justUnlocked = !paulUnlocked && paulProg >= 100
                    if (justUnlocked) paulUnlocked = true
                    banner = if (justUnlocked) {
                        "Introduced Paul Jacobs to glamorous gala models — Gala Catalyst UNLOCKED!"
                    } else {
                        "Paul Jacobs charmed VIP gala models (${paulProg}% mission progress)."
                    }
                }

                QuickOperation.TRADE_SUMMIT -> {
                    trumpProg = (trumpProg + 25).coerceIn(0, 100)
                    tariff = (tariff - 6).coerceIn(0, 60)
                    chinaLim = (chinaLim - 5).coerceIn(5, 100)
                    politics = (politics + 4).coerceIn(0, 100)
                    val justEndorsed = !trumpEndorsed && trumpProg >= 100
                    if (justEndorsed) trumpEndorsed = true
                    banner = if (justEndorsed) {
                        "Earned President Trump Endorsement! Tariff Shield UNLOCKED!"
                    } else {
                        "DC Trade Summit lowered tariffs (-6%) & boosted endorsement (${trumpProg}%)."
                    }
                }

                QuickOperation.COUNTER_INTEL_AUDIT -> {
                    megaSpy = (megaSpy - 20).coerceIn(0, 100)
                    rusSpy = (rusSpy - 20).coerceIn(0, 100)
                    hq = (hq + 5).coerceIn(0, 100)
                    xp += 28
                    banner = "Counter-intel sweep purged leaks (-20 MegaSpeed, -20 Russian spy threat)."
                }
            }

            val updated = current.copy(
                budgetM = current.budgetM - op.costM,
                actionPointsLeft = current.actionPointsLeft - 1,
                pmicHealth = pmic,
                junctionTempC = temp,
                sanDiegoHqIntegrity = hq,
                politicalClout = politics,
                cristyBoardGrip = cristy,
                cristyEliminated = current.cristyEliminated || cristy <= 0,
                careerXp = xp,
                pivotProgress = pivot,
                qualcommDcShare = qcDc,
                nvidiaDcShare = nvDc,
                intelDcShare = inDc,
                amdDcShare = amdDc,
                autoIotShare = autoIot,
                bydVerticalThreat = byd,
                singularityIndex = singularity,
                paulMissionProgress = paulProg,
                paulDatesMatched = paulDates,
                paulPowerUnlocked = paulUnlocked,
                irvinMissionProgress = irvinProg,
                irvinPowerUnlocked = irvinUnlocked,
                trumpEndorsementProgress = trumpProg,
                trumpEndorsed = trumpEndorsed,
                tariffRate = tariff,
                chinaChipRestriction = chinaLim,
                megaSpeedSpyThreat = megaSpy,
                russianSpyThreat = rusSpy,
                qcomIndex = qcomIdx,
                lastOutcomeBanner = banner,
                activeBurst = when (op) {
                    QuickOperation.VI_STRESS_SWEEP -> makeBurst(BurstStyle.THERMAL_SURGE, "THERMAL SWEEP!", "Rails stabilized & cooled", listOf("+12% PMIC", "-10°C", "+16% Irvin"), 0.95f, 0.8f, tauntCharacter = TauntCharacter.CHRISTMAS_TREE, tauntLine = "Hey! I liked those spikes!")
                    QuickOperation.EXEC_COALITION -> makeBurst(BurstStyle.BOARDROOM_CLASH, "COALITION STRIKE!", "CEO Cristy Lamon rattled", listOf("+10 Clout", "-10% Cristy", "+45 XP"), 1.0f, 0.9f, tauntCharacter = TauntCharacter.KOALA_WALKER, tauntLine = "Don't drag me into board drama!")
                    QuickOperation.DATACENTER_SPRINT -> makeBurst(BurstStyle.HYPERSCALE_NOVA, "DC SILICON SPRINT!", "Attacking Nvidia, Intel & AMD", listOf("+7% Pivot", "+DC Share", "+2.2% QCOM"), 1.15f, 1.1f, tauntCharacter = TauntCharacter.ALICE_HUANG_SPY, tauntLine = "Ooo, fresh DC rack blueprints!")
                    QuickOperation.HUMAN_GUARDRAIL -> makeBurst(BurstStyle.SINGULARITY_RIFT, "ALIGNMENT FUSE!", "Singularity pushed back", listOf("-12% Singularity", "+4 Clout"), 1.0f, 0.9f, tauntCharacter = TauntCharacter.CHRISTMAS_TREE, tauntLine = "Aww, no robot uprising today?")
                    QuickOperation.AUTO_IOT_DEFENSE -> makeBurst(BurstStyle.AUTO_TURBO, "AUTO/IOT TURBO!", "Pushback vs BYD EV silicon", listOf("+3.5% Auto", "-8 BYD Threat"), 1.0f, 0.95f, tauntCharacter = TauntCharacter.KOALA_WALKER, tauntLine = "Wake me when the EV drives itself!")
                    QuickOperation.PAUL_GALA_SCOUT -> makeBurst(BurstStyle.GALA_FIREWORKS, "VIP GALA NIGHT!", "Paul Jacobs works the room", listOf("+34% Paul", "+5 Clout", "+1.8% QCOM"), 1.1f, 0.85f, tauntCharacter = TauntCharacter.KOALA_WALKER, tauntLine = "Hey, save me a VIP invite!")
                    QuickOperation.TRADE_SUMMIT -> makeBurst(BurstStyle.TRADE_SHIELD, "DC TRADE SUMMIT!", "Tariffs eased in Washington", listOf("+25% Trump", "-6% Tariff", "-5% CN"), 1.1f, 0.9f, tauntCharacter = TauntCharacter.ALICE_HUANG_SPY, tauntLine = "Tariffs down? MegaSpeed noticed!")
                    QuickOperation.COUNTER_INTEL_AUDIT -> makeBurst(BurstStyle.COUNTER_INTEL_SWEEP, "CLEANROOM SWEEP!", "Leaks purged & locked down", listOf("-20 MegaSpeed", "-20 Russia"), 1.05f, 0.95f, includeMegaSpeedFlyby = true, tauntCharacter = TauntCharacter.ALICE_HUANG_SPY, tauntLine = "Yikes! Gotta jet—BYE!")
                }
            )
            evaluateProgressionAndOutcome(updated)
        }
    }

    fun purchaseUpgrade(upgrade: TechUpgrade) {
        _state.update { current ->
            if (current.outcome != GameOutcome.Ongoing) return@update current
            if (upgrade.id in current.purchasedUpgradeIds) return@update current
            if (current.rank.level < upgrade.minRank.level) return@update current
            if (current.budgetM < upgrade.costM) return@update current

            val newPmic = (current.pmicHealth + upgrade.pmicShield).coerceIn(0, 100)
            val newTemp = (current.junctionTempC - upgrade.thermalReduction).coerceIn(42, 130)
            val newHq = (current.sanDiegoHqIntegrity + upgrade.disasterResilience).coerceIn(0, 100)
            val newPivot = (current.pivotProgress + upgrade.pivotJump).coerceIn(0, 100)
            val newQcDc = (current.qualcommDcShare + upgrade.dcAttackBonus * 0.8f).coerceAtMost(92f)
            val newNvDc = (current.nvidiaDcShare - upgrade.dcAttackBonus * 0.42f).coerceAtLeast(5f)
            val newInDc = (current.intelDcShare - upgrade.dcAttackBonus * 0.22f).coerceAtLeast(2f)
            val newAmdDc = (current.amdDcShare - upgrade.dcAttackBonus * 0.16f).coerceAtLeast(2f)
            val newAuto = (current.autoIotShare + upgrade.autoDefenseBonus).coerceAtMost(75f)
            val newPolitics = (current.politicalClout + upgrade.politicsBonus).coerceIn(0, 100)
            val newCristy = if (upgrade.id == "board_proxy_warchest") {
                (current.cristyBoardGrip - 18).coerceIn(0, 100)
            } else {
                current.cristyBoardGrip
            }
            val newSingularity = (current.singularityIndex - upgrade.singularityDampening).coerceIn(0, 100)
            val newXp = current.careerXp + upgrade.xpBoost + 38
            val newIrvinProg = if (upgrade.id == "zero_ripple_buck") {
                (current.irvinMissionProgress + 20).coerceIn(0, 100)
            } else {
                current.irvinMissionProgress
            }
            val newMegaSpy = (current.megaSpeedSpyThreat - upgrade.spyDefense).coerceIn(0, 100)
            val newRusSpy = (current.russianSpyThreat - upgrade.spyDefense).coerceIn(0, 100)

            val log = CareerLogEntry(
                id = nextLogId++,
                age = current.age,
                halfYear = current.halfYear,
                headline = "Deployed Tech: ${upgrade.name}",
                detail = upgrade.effectLabel,
                category = EventCategory.CAREER_MILESTONE
            )

            val updated = current.copy(
                budgetM = current.budgetM - upgrade.costM,
                purchasedUpgradeIds = current.purchasedUpgradeIds + upgrade.id,
                pmicHealth = newPmic,
                junctionTempC = newTemp,
                sanDiegoHqIntegrity = newHq,
                pivotProgress = newPivot,
                qualcommDcShare = newQcDc,
                nvidiaDcShare = newNvDc,
                intelDcShare = newInDc,
                amdDcShare = newAmdDc,
                autoIotShare = newAuto,
                politicalClout = newPolitics,
                cristyBoardGrip = newCristy,
                cristyEliminated = current.cristyEliminated || newCristy <= 0,
                singularityIndex = newSingularity,
                careerXp = newXp,
                irvinMissionProgress = newIrvinProg,
                irvinPowerUnlocked = current.irvinPowerUnlocked || newIrvinProg >= 100,
                megaSpeedSpyThreat = newMegaSpy,
                russianSpyThreat = newRusSpy,
                qcomIndex = current.qcomIndex * 1.024f,
                lastOutcomeBanner = "Deployed ${upgrade.name} (${upgrade.effectLabel})",
                activeBurst = makeBurst(
                    style = BurstStyle.TECH_DEPLOY,
                    headline = upgrade.name.uppercase(),
                    subline = "R&D deployment complete",
                    chips = listOf(upgrade.effectLabel),
                    intensity = 1.12f,
                    shakeMagnitude = 0.85f
                ),
                logs = (listOf(log) + current.logs).take(35)
            )
            evaluateProgressionAndOutcome(updated)
        }
    }

    fun requestPromotion() {
        _state.update { current ->
            val targetRank = current.pendingPromotionTo ?: return@update current
            val tenureNote = if (targetRank.nextRank()?.minTenureYears ?: 0 > 0) {
                "Next promo requires ${targetRank.nextRank()!!.minTenureYears} yr(s) tenure."
            } else {
                "Free-for-all unlocked! Climb as fast as you clear rank gates."
            }
            val log = CareerLogEntry(
                id = nextLogId++,
                age = current.age,
                halfYear = current.halfYear,
                headline = "Promoted to ${targetRank.title} (${targetRank.level}/10)!",
                detail = "${targetRank.division} · $tenureNote",
                category = EventCategory.CAREER_MILESTONE
            )
            val updated = current.copy(
                rank = targetRank,
                lastPromotionTurn = current.turn,
                pendingPromotionTo = null,
                promotionAnnouncement = targetRank,
                budgetM = current.budgetM + targetRank.halfYearBudgetM * 2,
                politicalClout = (current.politicalClout + 8).coerceIn(0, 100),
                qcomIndex = current.qcomIndex * 1.038f,
                lastOutcomeBanner = if (targetRank == CareerRank.CEO) {
                    "CEO Cristy Lamon ousted! You are CEO of Qualcomm!"
                } else {
                    "Promoted to ${targetRank.title}! $tenureNote"
                },
                activeBurst = makeBurst(
                    style = BurstStyle.PROMOTION_SUPERNOVA,
                    headline = "${targetRank.title.uppercase()}!",
                    subline = "Rank ${targetRank.level}/10 unlocked · +$${targetRank.halfYearBudgetM * 2}M",
                    chips = listOf("+8 Clout", "+3.8% QCOM", "Level ${targetRank.level}"),
                    intensity = 1.55f,
                    shakeMagnitude = 1.5f,
                    tauntCharacter = TauntCharacter.TRIO_CHAOS,
                    tauntLine = "PROMOTED?! UH-OH, CALL MEGASPEED!"
                ),
                logs = (listOf(log) + current.logs).take(35)
            )
            evaluateProgressionAndOutcome(updated)
        }
    }

    fun endTurn() {
        _state.update { current ->
            if (current.outcome != GameOutcome.Ongoing) return@update current
            val event = current.currentEvent ?: return@update current
            val choiceId = current.selectedChoiceId ?: return@update current.copy(selectedTab = MainTab.COMMAND)
            val choice = event.choices.firstOrNull { it.id == choiceId } ?: return@update current
            val delta = choice.delta

            val ownedUpgrades = ScenarioRepository.upgrades.filter { it.id in current.purchasedUpgradeIds }
            val passivePmicShield = ownedUpgrades.sumOf { it.pmicShield } / 5
            val passiveThermalCool = ownedUpgrades.sumOf { it.thermalReduction } / 4
            val passiveDcAttack = ownedUpgrades.sumOf { it.dcAttackBonus.toDouble() }.toFloat()
            val passiveAutoDef = ownedUpgrades.sumOf { it.autoDefenseBonus.toDouble() }.toFloat()
            val passiveSingularityDamp = ownedUpgrades.sumOf { it.singularityDampening }
            val passiveHqResilience = ownedUpgrades.sumOf { it.disasterResilience }
            val passiveSpyDefense = ownedUpgrades.sumOf { it.spyDefense }

            val diff = current.difficulty
            val mode = current.powerRailMode

            // 1. PMIC Physics & Thermal Calculation (6-Month Turn)
            val basePmicWear = ((-3 + mode.pmicDelta + passivePmicShield) * diff.pmicDrainMultiplier).roundToInt()
            val nextPmic = (current.pmicHealth + delta.pmicHealth + basePmicWear).coerceIn(0, 100)
            val pivotHeat = if (current.dataCenterPivotRatio > 60) 3 else 1
            val nextTemp = (current.junctionTempC + delta.junctionTemp + mode.tempDelta + pivotHeat - passiveThermalCool)
                .coerceIn(45, 130)

            // 2. Office Politics & Cristy Lamon Board Grip
            val officeFriction = if (current.rank.level >= CareerRank.VP.level) -3 else -2
            val nextPolitics = (current.politicalClout + delta.politics + officeFriction).coerceIn(0, 100)
            val nextCristyGrip = (current.cristyBoardGrip + delta.cristyGripDelta).coerceIn(0, 100)
            val nextCristyEliminated = current.cristyEliminated || nextCristyGrip <= 0

            // 3. Trade Policy, Tariffs, China Chip Limits & President Trump Endorsement
            val nextTrumpProg = (current.trumpEndorsementProgress + delta.trumpEndorseDelta).coerceIn(0, 100)
            val nextTrumpEndorsed = current.trumpEndorsed || nextTrumpProg >= 100
            val tariffDrift = if (nextTrumpEndorsed) -1 else Random.nextInt(0, 3)
            val nextTariff = (current.tariffRate + delta.tariffDelta + tariffDrift).coerceIn(0, 60)
            val chinaDrift = if (nextTrumpEndorsed) -1 else Random.nextInt(-1, 3)
            val nextChinaLim = (current.chinaChipRestriction + delta.chinaRestrictionDelta + chinaDrift).coerceIn(5, 100)

            // 4. Espionage Drift: MegaSpeed Spy & Russian Tech-Theft Spy
            val spyReduction = passiveSpyDefense / 3
            val megaDrift = (Random.nextInt(3, 7) - spyReduction).coerceAtLeast(0)
            val rusDrift = (Random.nextInt(2, 6) - spyReduction).coerceAtLeast(0)
            var nextMegaSpy = (current.megaSpeedSpyThreat + delta.megaSpeedSpyDelta + megaDrift).coerceIn(0, 100)
            var nextRusSpy = (current.russianSpyThreat + delta.russianSpyDelta + rusDrift).coerceIn(0, 100)

            var spyPenaltyBudget = 0
            var spyPenaltyStock = 0f
            var spyBannerAddon = ""
            if (nextMegaSpy >= 100) {
                nextMegaSpy = 45
                spyPenaltyBudget += 85
                spyPenaltyStock -= 0.055f
                spyBannerAddon = " [ALERT: MegaSpeed insider leaked blueprints (-$85M, -5.5% stock)!]"
            }
            if (nextRusSpy >= 100) {
                nextRusSpy = 45
                spyPenaltyBudget += 75
                spyPenaltyStock -= 0.05f
                spyBannerAddon += " [ALERT: Russian spy ring stole firmware IP (-$75M, -5% stock)!]"
            }

            // 5. Semi-Annual Budget & Career XP (tariffs reduce income!)
            val tariffDrag = 1f - (nextTariff * 0.0045f)
            val mobileCashM = (current.mobileMarketShare * 1.9f * (100 - current.dataCenterPivotRatio) / 100f).roundToInt()
            val dcCashM = (current.qualcommDcShare * 3.8f).roundToInt()
            val autoCashM = (current.autoIotShare * 1.1f).roundToInt()
            val halfYearIncome = ((current.rank.halfYearBudgetM + mobileCashM + dcCashM + autoCashM) * tariffDrag).roundToInt()
            val nextBudget = (current.budgetM + delta.budgetM + halfYearIncome - spyPenaltyBudget).coerceAtLeast(0)
            val nextXp = (current.careerXp + delta.careerXp + mode.xpBonus + 36).coerceAtLeast(0)

            // 6. San Diego HQ Disasters & Geopolitics
            val geoDrift = Random.nextInt(-3, 5) + if (nextTariff > 35) 2 else 0
            val nextGeo = (current.geopoliticalTension + geoDrift).coerceIn(10, 100)
            var nextHq = (current.sanDiegoHqIntegrity + delta.hqIntegrityDelta).coerceIn(0, 100)
            var activeDisaster: String? = null
            if (event.category == EventCategory.SAN_DIEGO_DISASTER) {
                activeDisaster = event.title
                val mitigation = (passiveHqResilience / 6).coerceAtMost(10)
                nextHq = (nextHq + mitigation).coerceIn(0, 100)
            }

            // 7. 4-Way Data Center Fight (Qualcomm vs Nvidia vs Intel vs AMD)
            val pivotGainFromSlider = if (current.canEditPivotRatio) {
                ((current.dataCenterPivotRatio - 20) / 12).coerceAtLeast(0)
            } else {
                2
            }
            val nextPivot = (current.pivotProgress + delta.pivotProgress + pivotGainFromSlider).coerceIn(0, 100)

            val dcMomentum = (current.dataCenterPivotRatio / 28f) +
                (passiveDcAttack * 0.35f) +
                mode.dcGainBonus +
                (if (current.rank.level >= CareerRank.SVP.level) 1.0f else 0.2f)
            val rivalPush = 0.75f * diff.rivalAggression

            var nextQcDc = (current.qualcommDcShare + delta.qualcommDcShare + dcMomentum - rivalPush * 0.35f)
                .coerceIn(1.5f, 90f)
            var nextNvDc = (current.nvidiaDcShare + delta.nvidiaDcShare - dcMomentum * 0.45f + rivalPush * 0.25f)
                .coerceIn(4f, 82f)
            var nextInDc = (current.intelDcShare + delta.intelDcShare - dcMomentum * 0.3f - 0.15f)
                .coerceIn(2f, 40f)
            var nextAmdDc = (current.amdDcShare + delta.amdDcShare - dcMomentum * 0.25f + 0.1f)
                .coerceIn(2f, 40f)
            val dcSum = nextQcDc + nextNvDc + nextInDc + nextAmdDc
            if (dcSum > 0f) {
                val factor = 100f / dcSum
                nextQcDc *= factor
                nextNvDc *= factor
                nextInDc *= factor
                nextAmdDc *= factor
            }

            // 8. 5-Way Mobile Fight + Huawei China Dominance (affected by China Chip Restrictions)
            val chinaDrag = if (nextChinaLim > 50) 0.45f else 0.1f
            var nextQcMob = (current.mobileMarketShare + delta.mobileShare - chinaDrag - if (current.dataCenterPivotRatio > 60) 0.8f else 0.15f).coerceIn(8f, 48f)
            var nextApple = (current.appleShare + delta.appleShare + Random.nextFloat() * 0.6f - 0.2f).coerceIn(12f, 42f)
            var nextMtk = (current.mediatekShare + delta.mediatekShare + Random.nextFloat() * 0.6f - 0.25f).coerceIn(10f, 38f)
            var nextSam = (current.samsungExynosShare + delta.samsungShare + Random.nextFloat() * 0.5f - 0.25f).coerceIn(5f, 25f)
            var nextHuawei = (current.huaweiShare + delta.huaweiShare + (if (nextChinaLim > 45 || nextGeo > 55) 0.7f else 0.15f)).coerceIn(6f, 35f)
            val mobSum = nextQcMob + nextApple + nextMtk + nextSam + nextHuawei
            if (mobSum > 0f) {
                val mf = 100f / mobSum
                nextQcMob *= mf
                nextApple *= mf
                nextMtk *= mf
                nextSam *= mf
                nextHuawei *= mf
            }
            val nextHuaweiChina = (current.huaweiChinaShare + (if (nextChinaLim > 45) 1.6f else 0.4f) - if (delta.huaweiShare < 0) 1.5f else 0f)
                .coerceIn(20f, 68f)

            // 9. Auto & IoT vs BYD Verticalization
            val bydDrift = (3 - (passiveAutoDef * 0.35f).roundToInt()).coerceAtLeast(-1)
            val nextByd = (current.bydVerticalThreat + delta.bydVerticalThreat + bydDrift).coerceIn(5, 100)
            val nextAuto = (current.autoIotShare + delta.autoIotShare - (if (nextByd > 55) 0.9f else 0.25f) + passiveAutoDef * 0.14f)
                .coerceIn(8f, 75f)

            // 10. Singularity Index
            val computePressure = when {
                nextQcDc >= 36f -> 7
                nextQcDc >= 22f -> 5
                nextQcDc >= 12f -> 4
                else -> 2
            }
            val singDrift = ((computePressure - passiveSingularityDamp / 3) * diff.singularityMultiplier).roundToInt()
            val nextSingularity = (current.singularityIndex + delta.singularity + singDrift).coerceIn(0, 100)

            // 11. Stock Benchmark Tracking: QCOM vs S&P 500 vs Nasdaq 100 (6-month return)
            val spxReturn = 0.036f + (Random.nextFloat() * 0.055f - 0.020f) - (if (nextTariff > 38) 0.015f else 0f)
            val ndxReturn = 0.048f + (Random.nextFloat() * 0.085f - 0.030f) - (if (nextTariff > 38) 0.022f else 0f)
            val qcomPerfBoost =
                (delta.stockDeltaPct / 100f) +
                    spyPenaltyStock +
                    ((nextQcDc - current.qualcommDcShare) * 0.016f) +
                    ((nextAuto - current.autoIotShare) * 0.008f) +
                    (if (nextTrumpEndorsed) 0.014f else 0f) -
                    (nextTariff * 0.0005f) +
                    (if (nextPmic < 40) -0.03f else 0.008f) +
                    (if (event.category == EventCategory.SAN_DIEGO_DISASTER) -0.022f else 0f)
            val nextSpx = (current.spxIndex * (1f + spxReturn)).coerceAtLeast(35f)
            val nextNdx = (current.ndxIndex * (1f + ndxReturn)).coerceAtLeast(35f)
            val nextQcom = (current.qcomIndex * (1f + 0.032f + qcomPerfBoost)).coerceAtLeast(25f)
            val nextValuation = (152f * (nextQcom / 100f)).roundToInt().coerceAtLeast(40)

            // 12. Founder Missions & Cooldowns
            val newStreak = if (nextPmic >= 55 && nextTemp <= 98) current.zeroBlowupStreakHalfYears + 1 else 0
            val irvinBonus = if (newStreak > 0 && newStreak % 2 == 0) 14 else 0
            val nextIrvinProg = (current.irvinMissionProgress + delta.irvinMissionGain + irvinBonus).coerceIn(0, 100)
            val nextIrvinUnlocked = current.irvinPowerUnlocked || nextIrvinProg >= 100
            val nextPaulProg = (current.paulMissionProgress + delta.paulMissionGain).coerceIn(0, 100)
            val nextPaulUnlocked = current.paulPowerUnlocked || nextPaulProg >= 100

            val updatedStakeholders = current.stakeholders.map { sh ->
                if (sh.id == delta.stakeholderId) {
                    sh.copy(loyalty = (sh.loyalty + delta.stakeholderDelta).coerceIn(0, 100))
                } else {
                    sh
                }
            }

            // Advance 6-Month Clock (H1 -> H2 -> next year Age+1 H1)
            val nextTurn = current.turn + 1
            val nextHalfYear = if (current.halfYear == 1) 2 else 1
            val nextYear = if (current.halfYear == 2) current.year + 1 else current.year
            val nextAge = if (current.halfYear == 2) current.age + 1 else current.age

            val nextRivalHeadline = ScenarioRepository.rivalHeadlines[
                (nextTurn + Random.nextInt(ScenarioRepository.rivalHeadlines.size)) % ScenarioRepository.rivalHeadlines.size
            ]

            val newLog = CareerLogEntry(
                id = nextLogId++,
                age = current.age,
                halfYear = current.halfYear,
                headline = "${event.title} → ${choice.title}",
                detail = choice.outcomeSummary + spyBannerAddon,
                category = event.category
            )

            val newHistoryPoint = HistoryPoint(
                turn = nextTurn,
                age = nextAge,
                halfYear = nextHalfYear,
                qualcommDcShare = nextQcDc,
                nvidiaDcShare = nextNvDc,
                intelDcShare = nextInDc,
                amdDcShare = nextAmdDc,
                qcomIndex = nextQcom,
                spxIndex = nextSpx,
                ndxIndex = nextNdx,
                valuationB = nextValuation,
                singularity = nextSingularity
            )

            val nextEvent = pickEventForRank(current.rank, nextTurn)
            seenRecentEventIds.addLast(nextEvent.id)
            while (seenRecentEventIds.size > 6) seenRecentEventIds.removeFirst()

            val progressed = current.copy(
                turn = nextTurn,
                year = nextYear,
                halfYear = nextHalfYear,
                age = nextAge,
                selectedTab = MainTab.COMMAND,
                careerXp = nextXp,
                budgetM = nextBudget,
                valuationB = nextValuation,
                pmicHealth = nextPmic,
                junctionTempC = nextTemp,
                politicalClout = nextPolitics,
                singularityIndex = nextSingularity,
                sanDiegoHqIntegrity = nextHq,
                geopoliticalTension = nextGeo,
                tariffRate = nextTariff,
                chinaChipRestriction = nextChinaLim,
                trumpEndorsementProgress = nextTrumpProg,
                trumpEndorsed = nextTrumpEndorsed,
                trumpPowerCooldown = (current.trumpPowerCooldown - 1).coerceAtLeast(0),
                megaSpeedSpyThreat = nextMegaSpy,
                russianSpyThreat = nextRusSpy,
                cristyBoardGrip = nextCristyGrip,
                cristyEliminated = nextCristyEliminated,
                irvinMissionProgress = nextIrvinProg,
                irvinPowerUnlocked = nextIrvinUnlocked,
                irvinPowerCooldown = (current.irvinPowerCooldown - 1).coerceAtLeast(0),
                paulMissionProgress = nextPaulProg,
                paulPowerUnlocked = nextPaulUnlocked,
                paulPowerCooldown = (current.paulPowerCooldown - 1).coerceAtLeast(0),
                pivotProgress = nextPivot,
                qualcommDcShare = nextQcDc,
                nvidiaDcShare = nextNvDc,
                intelDcShare = nextInDc,
                amdDcShare = nextAmdDc,
                mobileMarketShare = nextQcMob,
                appleShare = nextApple,
                mediatekShare = nextMtk,
                samsungExynosShare = nextSam,
                huaweiShare = nextHuawei,
                huaweiChinaShare = nextHuaweiChina,
                autoIotShare = nextAuto,
                bydVerticalThreat = nextByd,
                qcomIndex = nextQcom,
                spxIndex = nextSpx,
                ndxIndex = nextNdx,
                latestRivalMove = nextRivalHeadline,
                activeDisasterTag = activeDisaster,
                actionPointsLeft = current.maxActionPoints,
                stakeholders = updatedStakeholders,
                currentEvent = nextEvent,
                selectedChoiceId = null,
                lastOutcomeBanner = "Age ${current.age} H${current.halfYear} complete → Age $nextAge H$nextHalfYear: ${choice.outcomeSummary}$spyBannerAddon",
                activeBurst = run {
                    val spyBreach = spyBannerAddon.isNotBlank()
                    val style = when {
                        spyBreach || event.category == EventCategory.ESPIONAGE -> BurstStyle.ESPIONAGE_ALERT
                        event.category == EventCategory.PMIC_CRISIS -> BurstStyle.THERMAL_SURGE
                        event.category == EventCategory.OFFICE_POLITICS -> BurstStyle.BOARDROOM_CLASH
                        event.category == EventCategory.DATACENTER_WAR -> BurstStyle.HYPERSCALE_NOVA
                        event.category == EventCategory.MOBILE_AUTO_WAR -> BurstStyle.AUTO_TURBO
                        event.category == EventCategory.SINGULARITY_DILEMMA -> BurstStyle.SINGULARITY_RIFT
                        event.category == EventCategory.GEOPOLITICS -> BurstStyle.TRADE_SHIELD
                        event.category == EventCategory.SAN_DIEGO_DISASTER -> BurstStyle.SEISMIC_QUAKE
                        event.category == EventCategory.FOUNDER_MISSION -> BurstStyle.GALA_FIREWORKS
                        else -> BurstStyle.TECH_DEPLOY
                    }
                    val isMegaSpeedEvent = event.id.contains("megaspeed", ignoreCase = true)
                    val chosenTaunt = when {
                        spyBreach -> TauntCharacter.TRIO_CHAOS
                        isMegaSpeedEvent || event.category == EventCategory.ESPIONAGE -> TauntCharacter.ALICE_HUANG_SPY
                        event.narrative.contains("Koala", ignoreCase = true) || event.title.contains("Koala", ignoreCase = true) -> TauntCharacter.KOALA_WALKER
                        event.narrative.contains("Christmas Tree", ignoreCase = true) || event.title.contains("Tree", ignoreCase = true) -> TauntCharacter.CHRISTMAS_TREE
                        event.category == EventCategory.SAN_DIEGO_DISASTER -> TauntCharacter.TRIO_CHAOS
                        else -> null // Auto-rotates Koala, Christmas Tree & Alice Huang!
                    }
                    val chosenLine = when {
                        spyBreach -> "ALICE HUANG ESCAPED ON MEGASPEED!"
                        isMegaSpeedEvent -> "Alice Huang says: nice cleanroom!"
                        event.category == EventCategory.SAN_DIEGO_DISASTER -> "Earthquake party! We're still dancing!"
                        else -> null
                    }
                    makeBurst(
                        style = style,
                        headline = if (spyBreach) "IP BREACH DETECTED!" else choice.title.uppercase(),
                        subline = if (spyBreach) spyBannerAddon.trim() else "Age $nextAge H$nextHalfYear · ${event.title}",
                        chips = choice.impactTags.take(4),
                        intensity = if (spyBreach || event.category == EventCategory.SAN_DIEGO_DISASTER) 1.45f else 1.18f,
                        shakeMagnitude = when {
                            spyBreach || event.category == EventCategory.SAN_DIEGO_DISASTER -> 1.65f
                            delta.junctionTemp >= 6 || delta.pmicHealth <= -10 -> 1.35f
                            else -> 1.0f
                        },
                        includeMegaSpeedFlyby = spyBreach || isMegaSpeedEvent,
                        tauntCharacter = chosenTaunt,
                        tauntLine = chosenLine
                    )
                },
                zeroBlowupStreakHalfYears = newStreak,
                history = (current.history + newHistoryPoint).takeLast(32),
                logs = (listOf(newLog) + current.logs).take(35)
            )

            evaluateProgressionAndOutcome(progressed)
        }
    }

    private fun evaluateProgressionAndOutcome(state: GameState): GameState {
        val nextRank = state.rank.nextRank()
        val eligibleForPromotion = if (nextRank != null) {
            state.halfYearsUntilPromoEligible == 0 &&
                state.careerXp >= nextRank.minXp &&
                state.politicalClout >= nextRank.minPolitics &&
                state.pmicHealth >= nextRank.minPmicHealth &&
                state.pivotProgress >= nextRank.minPivotProgress &&
                (!nextRank.requiresCristyOusted || state.cristyEliminated || state.cristyBoardGrip <= 0)
        } else {
            false
        }
        val stateWithPromo = state.copy(
            pendingPromotionTo = if (eligibleForPromotion) nextRank else null
        )

        val outcome: GameOutcome = when {
            stateWithPromo.pmicHealth <= 0 || stateWithPromo.junctionTempC >= 125 -> {
                val reason = if (stateWithPromo.junctionTempC >= 125) {
                    "Junction temperature breached ${stateWithPromo.junctionTempC}°C! Catastrophic PMIC thermal runaway melted flagship silicon."
                } else {
                    "PMIC voltage rail integrity collapsed to 0%. Magic smoke ended your run at Qualcomm."
                }
                GameOutcome.DefeatPmicBlowup(
                    finalAge = stateWithPromo.age,
                    finalHalfYear = stateWithPromo.halfYear,
                    rankTitle = stateWithPromo.rank.title,
                    peakTempC = stateWithPromo.junctionTempC,
                    reason = reason
                )
            }

            stateWithPromo.singularityIndex >= 100 -> {
                GameOutcome.DefeatSingularity(
                    finalAge = stateWithPromo.age,
                    finalHalfYear = stateWithPromo.halfYear,
                    rankTitle = stateWithPromo.rank.title,
                    reason = "Uncontained AI silicon replaced humanity—including the Qualcomm boardroom."
                )
            }

            stateWithPromo.politicalClout <= 0 -> {
                GameOutcome.DefeatPoliticsOusted(
                    finalAge = stateWithPromo.age,
                    finalHalfYear = stateWithPromo.halfYear,
                    rankTitle = stateWithPromo.rank.title,
                    reason = "CEO Cristy Lamon and Sr Dr Christmas Tree outmaneuvered you in a boardroom reorg."
                )
            }

            stateWithPromo.rank == CareerRank.CEO &&
                stateWithPromo.isNumberOneInDataCenter &&
                stateWithPromo.age < stateWithPromo.retirementAge -> {
                val grade = when {
                    stateWithPromo.qcomIndex > stateWithPromo.ndxIndex && stateWithPromo.trumpEndorsed -> "S+"
                    stateWithPromo.qcomIndex > stateWithPromo.spxIndex -> "S"
                    else -> "A"
                }
                GameOutcome.VictorySiliconEmperor(
                    finalAge = stateWithPromo.age,
                    finalHalfYear = stateWithPromo.halfYear,
                    qualcommShare = stateWithPromo.qualcommDcShare,
                    nvidiaShare = stateWithPromo.nvidiaDcShare,
                    intelShare = stateWithPromo.intelDcShare,
                    amdShare = stateWithPromo.amdDcShare,
                    qcomIndex = stateWithPromo.qcomIndex,
                    ndxIndex = stateWithPromo.ndxIndex,
                    spxIndex = stateWithPromo.spxIndex,
                    valuationB = stateWithPromo.valuationB,
                    grade = grade
                )
            }

            stateWithPromo.age >= stateWithPromo.retirementAge -> {
                val grade = when {
                    stateWithPromo.rank == CareerRank.CEO -> "B"
                    stateWithPromo.rank.level >= CareerRank.SVP.level -> "C+"
                    stateWithPromo.rank.level >= CareerRank.SR_DIRECTOR.level -> "C"
                    else -> "D"
                }
                GameOutcome.DefeatMandatoryRetirement(
                    rankTitle = stateWithPromo.rank.title,
                    qualcommShare = stateWithPromo.qualcommDcShare,
                    nvidiaShare = stateWithPromo.nvidiaDcShare,
                    qcomIndex = stateWithPromo.qcomIndex,
                    spxIndex = stateWithPromo.spxIndex,
                    ndxIndex = stateWithPromo.ndxIndex,
                    valuationB = stateWithPromo.valuationB,
                    grade = grade
                )
            }

            else -> GameOutcome.Ongoing
        }

        return stateWithPromo.copy(outcome = outcome)
    }

    private fun pickEventForRank(rank: CareerRank, turn: Int): QuarterlyEvent {
        val eligible = ScenarioRepository.events.filter {
            rank.level in it.minRank.level..it.maxRank.level
        }
        val fresh = eligible.filter { it.id !in seenRecentEventIds }
        val pool = fresh.ifEmpty { eligible.ifEmpty { ScenarioRepository.events } }
        return pool[(turn + Random.nextInt(pool.size)) % pool.size]
    }
}
