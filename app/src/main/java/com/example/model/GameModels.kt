package com.example.model

enum class Difficulty(
    val label: String,
    val subtitle: String,
    val pmicDrainMultiplier: Float,
    val rivalAggression: Float,
    val singularityMultiplier: Float
) {
    STANDARD(
        label = "Standard Track",
        subtitle = "6-month turns, balanced trade tariffs, spy threats, and boardroom mischief.",
        pmicDrainMultiplier = 1.0f,
        rivalAggression = 1.0f,
        singularityMultiplier = 1.0f
    ),
    HARDCORE(
        label = "Hardcore Silicon",
        subtitle = "Tighter thermal decay, harsher tariffs, sharper spies, and ruthless DC wars.",
        pmicDrainMultiplier = 1.32f,
        rivalAggression = 1.28f,
        singularityMultiplier = 1.22f
    )
}

enum class CareerRank(
    val level: Int,
    val title: String,
    val shortTitle: String,
    val division: String,
    val minTenureYears: Int, // Progressive: 1, 2, 3, 4 yrs through Principal, then 0 (free-for-all!)
    val minXp: Int,
    val minPolitics: Int,
    val minPmicHealth: Int,
    val minPivotProgress: Int,
    val halfYearBudgetM: Int,
    val requiresCristyOusted: Boolean = false,
    val summary: String
) {
    ENGINEER(
        level = 1,
        title = "Engineer",
        shortTitle = "Eng",
        division = "PMIC Validation Lab · San Diego",
        minTenureYears = 0,
        minXp = 0,
        minPolitics = 0,
        minPmicHealth = 0,
        minPivotProgress = 0,
        halfYearBudgetM = 35,
        summary = "Run VI bench sweeps, dodge Sr Dr Christmas Tree's pranks, and prevent EVB magic smoke."
    ),
    SENIOR_ENGINEER(
        level = 2,
        title = "Senior Engineer",
        shortTitle = "Sr Eng",
        division = "PMIC Systems Validation",
        minTenureYears = 1,
        minXp = 100,
        minPolitics = 38,
        minPmicHealth = 48,
        minPivotProgress = 0,
        halfYearBudgetM = 55,
        summary = "Requires 1 yr tenure. Cover for VP Koala Walker's endless PTO while stabilizing rails."
    ),
    STAFF_ENGINEER(
        level = 3,
        title = "Staff Engineer",
        shortTitle = "Staff Eng",
        division = "Mobile SoC Power Architecture",
        minTenureYears = 2,
        minXp = 240,
        minPolitics = 44,
        minPmicHealth = 52,
        minPivotProgress = 6,
        halfYearBudgetM = 85,
        summary = "Requires 2 yrs tenure. Fight Apple, MediaTek, Samsung Exynos, and Huawei."
    ),
    SENIOR_STAFF_ENGINEER(
        level = 4,
        title = "Senior Staff Engineer",
        shortTitle = "Sr Staff",
        division = "Cross-Chip Power Integration",
        minTenureYears = 3,
        minXp = 430,
        minPolitics = 50,
        minPmicHealth = 55,
        minPivotProgress = 14,
        halfYearBudgetM = 120,
        summary = "Requires 3 yrs tenure. Guard IP from MegaSpeed & Russian spies during tape-outs."
    ),
    PRINCIPAL_ENGINEER(
        level = 5,
        title = "Principal Engineer",
        shortTitle = "Principal",
        division = "Silicon Architecture Fellows",
        minTenureYears = 4,
        minXp = 690,
        minPolitics = 56,
        minPmicHealth = 58,
        minPivotProgress = 24,
        halfYearBudgetM = 170,
        summary = "Requires 4 yrs tenure. Final gated rank—after Principal, promotions are free-for-all!"
    ),
    SR_DIRECTOR(
        level = 6,
        title = "Sr Director",
        shortTitle = "Sr Dir",
        division = "Power & Compute Engineering",
        minTenureYears = 0,
        minXp = 980,
        minPolitics = 61,
        minPmicHealth = 60,
        minPivotProgress = 35,
        halfYearBudgetM = 230,
        summary = "Free-for-all track! Shield San Diego HQ from disasters & defend Auto/IoT vs BYD."
    ),
    VP(
        level = 7,
        title = "VP",
        shortTitle = "VP",
        division = "VP of Silicon Engineering",
        minTenureYears = 0,
        minXp = 1320,
        minPolitics = 66,
        minPmicHealth = 62,
        minPivotProgress = 46,
        halfYearBudgetM = 310,
        summary = "Free-for-all! Unlocks the Mobile→Data Center pivot slider & direct campaign vs Cristy Lamon."
    ),
    SVP(
        level = 8,
        title = "SVP",
        shortTitle = "SVP",
        division = "SVP of Compute & Data Center",
        minTenureYears = 0,
        minXp = 1720,
        minPolitics = 71,
        minPmicHealth = 64,
        minPivotProgress = 58,
        halfYearBudgetM = 420,
        summary = "Free-for-all! Wage 4-way Data Center war vs Nvidia, Intel & AMD while easing tariffs."
    ),
    CTO(
        level = 9,
        title = "CTO",
        shortTitle = "CTO",
        division = "Qualcomm Office of the CTO",
        minTenureYears = 0,
        minXp = 2180,
        minPolitics = 76,
        minPmicHealth = 66,
        minPivotProgress = 70,
        halfYearBudgetM = 560,
        summary = "Free-for-all! Contain the Singularity and eliminate Cristy Lamon's remaining board grip."
    ),
    CEO(
        level = 10,
        title = "CEO",
        shortTitle = "CEO",
        division = "Qualcomm Board & Global Empire",
        minTenureYears = 0,
        minXp = 2720,
        minPolitics = 80,
        minPmicHealth = 68,
        minPivotProgress = 80,
        halfYearBudgetM = 800,
        requiresCristyOusted = true,
        summary = "Free-for-all! Oust CEO Cristy Lamon (0% grip) & claim #1 of 4 in Data Centers before age 65!"
    );

    val minTenureHalfYears: Int get() = minTenureYears * 2
    fun nextRank(): CareerRank? = entries.getOrNull(ordinal + 1)
}

enum class PowerRailMode(
    val title: String,
    val voltageSpec: String,
    val tempDelta: Int,
    val pmicDelta: Int,
    val xpBonus: Int,
    val dcGainBonus: Float,
    val summary: String
) {
    CONSERVATIVE(
        title = "Safe Margin",
        voltageSpec = "0.85V · Low Ripple",
        tempDelta = -6,
        pmicDelta = +5,
        xpBonus = 0,
        dcGainBonus = -0.4f,
        summary = "Cools junction temperature and restores PMIC integrity every 6 months."
    ),
    NOMINAL(
        title = "Nominal Spec",
        voltageSpec = "1.05V · Spec Rail",
        tempDelta = 0,
        pmicDelta = 0,
        xpBonus = +14,
        dcGainBonus = 0.0f,
        summary = "Balanced silicon margins for steady 6-month career growth."
    ),
    OVERDRIVE(
        title = "Overdrive Turbo",
        voltageSpec = "1.32V · High Load",
        tempDelta = +9,
        pmicDelta = -7,
        xpBonus = +36,
        dcGainBonus = +1.5f,
        summary = "Massive semi-annual XP and Data Center push, but high PMIC blow-up risk!"
    )
}

enum class UpgradeTrack(val label: String) {
    PMIC_HARDWARE("PMIC Hardware"),
    DATACENTER_PIVOT("Data Center & Auto"),
    AI_GUARDRAILS("Human Guardrails"),
    HQ_RESILIENCE("SD HQ & Security")
}

data class TechUpgrade(
    val id: String,
    val name: String,
    val track: UpgradeTrack,
    val minRank: CareerRank,
    val costM: Int,
    val description: String,
    val effectLabel: String,
    val pmicShield: Int = 0,
    val thermalReduction: Int = 0,
    val dcAttackBonus: Float = 0f,
    val autoDefenseBonus: Float = 0f,
    val pivotJump: Int = 0,
    val singularityDampening: Int = 0,
    val politicsBonus: Int = 0,
    val disasterResilience: Int = 0,
    val spyDefense: Int = 0,
    val xpBoost: Int = 0
)

enum class EventCategory(val tag: String) {
    PMIC_CRISIS("PMIC LAB ALERT"),
    OFFICE_POLITICS("CAST & POLITICS"),
    DATACENTER_WAR("4-WAY DC WAR"),
    MOBILE_AUTO_WAR("MOBILE / AUTO / IOT"),
    GEOPOLITICS("TRADE & TARIFFS"),
    ESPIONAGE("SPY ALERT"),
    SAN_DIEGO_DISASTER("SAN DIEGO DISASTER"),
    SINGULARITY_DILEMMA("SINGULARITY RISK"),
    FOUNDER_MISSION("FOUNDER MISSION"),
    CAREER_MILESTONE("STRATEGIC PIVOT")
}

data class StatDelta(
    val pmicHealth: Int = 0,
    val junctionTemp: Int = 0,
    val politics: Int = 0,
    val careerXp: Int = 0,
    val budgetM: Int = 0,
    val pivotProgress: Int = 0,
    val qualcommDcShare: Float = 0f,
    val nvidiaDcShare: Float = 0f,
    val intelDcShare: Float = 0f,
    val amdDcShare: Float = 0f,
    val mobileShare: Float = 0f,
    val appleShare: Float = 0f,
    val mediatekShare: Float = 0f,
    val samsungShare: Float = 0f,
    val huaweiShare: Float = 0f,
    val autoIotShare: Float = 0f,
    val bydVerticalThreat: Int = 0,
    val cristyGripDelta: Int = 0,
    val singularity: Int = 0,
    val stockDeltaPct: Float = 0f,
    val hqIntegrityDelta: Int = 0,
    val tariffDelta: Int = 0,
    val chinaRestrictionDelta: Int = 0,
    val trumpEndorseDelta: Int = 0,
    val megaSpeedSpyDelta: Int = 0,
    val russianSpyDelta: Int = 0,
    val stakeholderId: String? = null,
    val stakeholderDelta: Int = 0,
    val irvinMissionGain: Int = 0,
    val paulMissionGain: Int = 0
)

data class DilemmaChoice(
    val id: String,
    val title: String,
    val subtitle: String,
    val impactTags: List<String>,
    val delta: StatDelta,
    val outcomeSummary: String
)

data class QuarterlyEvent(
    val id: String,
    val category: EventCategory,
    val title: String,
    val contextBadge: String,
    val narrative: String,
    val minRank: CareerRank,
    val maxRank: CareerRank = CareerRank.CEO,
    val choices: List<DilemmaChoice>
)

data class Stakeholder(
    val id: String,
    val name: String,
    val role: String,
    val faction: String,
    val loyalty: Int, // 0..100
    val traitTag: String,
    val bio: String
)

enum class QuickOperation(
    val title: String,
    val subtitle: String,
    val costM: Int,
    val effectTag: String
) {
    VI_STRESS_SWEEP(
        title = "VI Thermal Sweep",
        subtitle = "Stabilize PMIC rails & patch SD cleanroom benches.",
        costM = 15,
        effectTag = "+12% PMIC · -10°C · +6 HQ"
    ),
    EXEC_COALITION(
        title = "Exec Alignment",
        subtitle = "Outmaneuver Christmas Tree & chip at Cristy's grip.",
        costM = 20,
        effectTag = "+10 Clout · -10 Cristy · +45 XP"
    ),
    DATACENTER_SPRINT(
        title = "DC Silicon Sprint",
        subtitle = "Attack Nvidia, Intel & AMD in rack AI compute.",
        costM = 45,
        effectTag = "+Pivot · +DC Share"
    ),
    HUMAN_GUARDRAIL(
        title = "Alignment Fuse",
        subtitle = "Install hardware human-in-the-loop compute caps.",
        costM = 35,
        effectTag = "-12% Singularity"
    ),
    AUTO_IOT_DEFENSE(
        title = "Auto/IoT Chassis",
        subtitle = "Defend Snapdragon Digital Chassis against BYD.",
        costM = 30,
        effectTag = "+Auto/IoT · -8 BYD"
    ),
    PAUL_GALA_SCOUT(
        title = "VIP Gala Network",
        subtitle = "Introduce Paul Jacobs to glamorous San Diego models.",
        costM = 25,
        effectTag = "+34% Paul Mission · +Clout"
    ),
    TRADE_SUMMIT(
        title = "DC Trade Summit",
        subtitle = "Seek President Trump endorsement, cut tariffs & China limits.",
        costM = 30,
        effectTag = "+25% Trump · -6% Tariff"
    ),
    COUNTER_INTEL_AUDIT(
        title = "Security Sweep",
        subtitle = "Audit cleanroom access vs MegaSpeed & Russian spies.",
        costM = 25,
        effectTag = "-20 MegaSpeed · -20 Russia"
    )
}

enum class FounderPower {
    IRVIN_JACOBS,
    PAUL_JACOBS,
    TRUMP_ENDORSEMENT
}

data class HistoryPoint(
    val turn: Int,
    val age: Int,
    val halfYear: Int, // 1 = H1, 2 = H2
    val qualcommDcShare: Float,
    val nvidiaDcShare: Float,
    val intelDcShare: Float,
    val amdDcShare: Float,
    val qcomIndex: Float,
    val spxIndex: Float,
    val ndxIndex: Float,
    val valuationB: Int,
    val singularity: Int
)

data class CareerLogEntry(
    val id: Int,
    val age: Int,
    val halfYear: Int,
    val headline: String,
    val detail: String,
    val category: EventCategory
)

sealed class GameOutcome {
    data object Ongoing : GameOutcome()
    data class VictorySiliconEmperor(
        val finalAge: Int,
        val finalHalfYear: Int,
        val qualcommShare: Float,
        val nvidiaShare: Float,
        val intelShare: Float,
        val amdShare: Float,
        val qcomIndex: Float,
        val ndxIndex: Float,
        val spxIndex: Float,
        val valuationB: Int,
        val grade: String
    ) : GameOutcome()

    data class DefeatPmicBlowup(
        val finalAge: Int,
        val finalHalfYear: Int,
        val rankTitle: String,
        val peakTempC: Int,
        val reason: String
    ) : GameOutcome()

    data class DefeatPoliticsOusted(
        val finalAge: Int,
        val finalHalfYear: Int,
        val rankTitle: String,
        val reason: String
    ) : GameOutcome()

    data class DefeatMandatoryRetirement(
        val rankTitle: String,
        val qualcommShare: Float,
        val nvidiaShare: Float,
        val qcomIndex: Float,
        val spxIndex: Float,
        val ndxIndex: Float,
        val valuationB: Int,
        val grade: String
    ) : GameOutcome()

    data class DefeatSingularity(
        val finalAge: Int,
        val finalHalfYear: Int,
        val rankTitle: String,
        val reason: String
    ) : GameOutcome()
}

enum class MainTab {
    COMMAND,
    PMIC_TECH,
    EMPIRE,
    LADDER
}

data class GameState(
    val showIntro: Boolean = true,
    val isStarted: Boolean = false,
    val difficulty: Difficulty = Difficulty.STANDARD,
    val selectedTab: MainTab = MainTab.COMMAND,
    val showGuideDialog: Boolean = false,
    val activeBurst: ActionBurst? = null,

    // Semi-Annual Clock (2 half-years = 1 year: H1 = Jan-Jun, H2 = Jul-Dec)
    val turn: Int = 1,
    val year: Int = 1,
    val halfYear: Int = 1, // 1 or 2
    val age: Int = 24,
    val retirementAge: Int = 65,
    val lastPromotionTurn: Int = 1,

    val rank: CareerRank = CareerRank.ENGINEER,
    val careerXp: Int = 20,
    val budgetM: Int = 70,
    val valuationB: Int = 152,

    // Core Vitals
    val pmicHealth: Int = 86,
    val junctionTempC: Int = 64,
    val politicalClout: Int = 58,
    val singularityIndex: Int = 6,
    val sanDiegoHqIntegrity: Int = 90,
    val geopoliticalTension: Int = 28,

    // Trade Policy, Tariffs, China Chip Restrictions & President Trump Endorsement
    val tariffRate: Int = 22,                // 0..60% tariff headwind
    val chinaChipRestriction: Int = 35,      // 0..100% export limitation
    val trumpEndorsementProgress: Int = 0,   // 0..100%
    val trumpEndorsed: Boolean = false,
    val trumpPowerCooldown: Int = 0,         // half-years left

    // Espionage & IP Security Threats
    val megaSpeedSpyThreat: Int = 18,        // 0..100% (100 = major IP leak!)
    val russianSpyThreat: Int = 15,          // 0..100% (100 = major tech theft!)

    // Sitting CEO Cristy Lamon
    val cristyBoardGrip: Int = 100,
    val cristyEliminated: Boolean = false,

    // Special Founder Powers
    val irvinMissionProgress: Int = 0,
    val irvinPowerUnlocked: Boolean = false,
    val irvinPowerCooldown: Int = 0,
    val paulMissionProgress: Int = 0,
    val paulDatesMatched: Int = 0,
    val paulPowerUnlocked: Boolean = false,
    val paulPowerCooldown: Int = 0,

    // 4-Way Data Center Fight
    val dataCenterPivotRatio: Int = 15,
    val pivotProgress: Int = 5,
    val qualcommDcShare: Float = 3.5f,
    val nvidiaDcShare: Float = 66.0f,
    val intelDcShare: Float = 16.5f,
    val amdDcShare: Float = 14.0f,

    // Mobile 5-Way Market (Huawei dominates China!)
    val mobileMarketShare: Float = 26.0f,
    val appleShare: Float = 24.0f,
    val mediatekShare: Float = 25.0f,
    val samsungExynosShare: Float = 11.0f,
    val huaweiShare: Float = 14.0f,
    val huaweiChinaShare: Float = 44.0f,

    // Automotive & IoT vs BYD verticalization
    val autoIotShare: Float = 36.0f,
    val bydVerticalThreat: Int = 34,

    // Market Benchmarks (Base 100.0 at Age 24 H1)
    val qcomIndex: Float = 100.0f,
    val spxIndex: Float = 100.0f,
    val ndxIndex: Float = 100.0f,

    val latestRivalMove: String = "Nvidia holds 66% DC share while Intel & AMD fight for scraps; BYD accelerates vertical EV silicon.",
    val activeDisasterTag: String? = null,

    // Tactical Controls
    val powerRailMode: PowerRailMode = PowerRailMode.NOMINAL,
    val actionPointsLeft: Int = 2,
    val maxActionPoints: Int = 2,
    val purchasedUpgradeIds: Set<String> = emptySet(),
    val stakeholders: List<Stakeholder> = emptyList(),
    val currentEvent: QuarterlyEvent? = null,
    val selectedChoiceId: String? = null,
    val lastOutcomeBanner: String? = null,
    val pendingPromotionTo: CareerRank? = null,
    val promotionAnnouncement: CareerRank? = null,
    val zeroBlowupStreakHalfYears: Int = 0,
    val history: List<HistoryPoint> = emptyList(),
    val logs: List<CareerLogEntry> = emptyList(),
    val outcome: GameOutcome = GameOutcome.Ongoing
) {
    val totalHalfYearsRemaining: Int get() = ((retirementAge - age) * 2 - (halfYear - 1)).coerceAtLeast(0)
    val yearsRemaining: Int get() = (retirementAge - age).coerceAtLeast(0)
    val halfYearsSinceLastPromo: Int get() = (turn - lastPromotionTurn).coerceAtLeast(0)
    val requiredHalfYearsForNextPromo: Int get() = rank.nextRank()?.minTenureHalfYears ?: 0
    val halfYearsUntilPromoEligible: Int get() = (requiredHalfYearsForNextPromo - halfYearsSinceLastPromo).coerceAtLeast(0)
    val isPromoTenureLocked: Boolean get() = rank.nextRank() != null && halfYearsUntilPromoEligible > 0
    val isPmicCritical: Boolean get() = pmicHealth <= 25 || junctionTempC >= 105
    val isPoliticsCritical: Boolean get() = politicalClout <= 22
    val isSingularityCritical: Boolean get() = singularityIndex >= 75
    val isHqCritical: Boolean get() = sanDiegoHqIntegrity <= 35
    val isSpyCritical: Boolean get() = megaSpeedSpyThreat >= 70 || russianSpyThreat >= 70
    val canEditPivotRatio: Boolean get() = rank.level >= CareerRank.VP.level
    val isNumberOneInDataCenter: Boolean
        get() = qualcommDcShare > nvidiaDcShare &&
            qualcommDcShare > intelDcShare &&
            qualcommDcShare > amdDcShare &&
            qualcommDcShare >= 36f
    val selectedChoice: DilemmaChoice? get() = currentEvent?.choices?.firstOrNull { it.id == selectedChoiceId }
}
