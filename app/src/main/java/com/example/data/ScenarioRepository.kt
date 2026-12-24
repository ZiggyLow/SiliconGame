package com.example.data

import com.example.model.CareerRank
import com.example.model.DilemmaChoice
import com.example.model.EventCategory
import com.example.model.QuarterlyEvent
import com.example.model.Stakeholder
import com.example.model.StatDelta
import com.example.model.TechUpgrade
import com.example.model.UpgradeTrack

object ScenarioRepository {

    fun initialStakeholders(): List<Stakeholder> = listOf(
        Stakeholder(
            id = "christmas_tree",
            name = "Sr Dr Christmas Tree",
            role = "Chief Mischief Architect",
            faction = "Pure Evil & Silly",
            loyalty = 24,
            traitTag = "PURE EVIL · SILLY",
            bio = "Cackles dramatically from behind tinsel walls. Secretly swaps lab inductors with blinking holiday ornaments just to watch oscilloscopes scream."
        ),
        Stakeholder(
            id = "koala_walker",
            name = "VP Koala Walker",
            role = "VP of Eucalyptus Operations",
            faction = "Always On PTO",
            loyalty = 46,
            traitTag = "LAZY · ON VACATION",
            bio = "Permanent auto-reply: 'Out of office in Byron Bay until next half-year.' Still gets CC'd on every urgent tape-out escalation."
        ),
        Stakeholder(
            id = "intern_ak47",
            name = "Intern AK47",
            role = "Principal Engineering Intern",
            faction = "PDF Research Desk",
            loyalty = 70,
            traitTag = "REPORTS ONLY",
            bio = "Refuses to touch a soldering iron or write RTL, yet reads 400-page tech insight PDFs before breakfast and quotes market charts verbatim."
        ),
        Stakeholder(
            id = "cristy_lamon",
            name = "CEO Cristy Lamon",
            role = "Sitting Chief Executive Officer",
            faction = "Old-Guard Throne",
            loyalty = 18,
            traitTag = "MUST BE OUSTED",
            bio = "Clings tightly to Qualcomm's corner office with glossy slide decks. Drop her Board Grip to 0% in boardroom showdowns to take the CEO throne."
        ),
        Stakeholder(
            id = "irvin_jacobs",
            name = "Irvin Jacobs",
            role = "Legendary Star Founder",
            faction = "Founder Legacy",
            loyalty = 64,
            traitTag = "SPECIAL POWER",
            bio = "Complete clean PMIC & engineering excellence missions to unlock his legendary Founder's Shield power-up."
        ),
        Stakeholder(
            id = "paul_jacobs",
            name = "Paul Jacobs",
            role = "Founder's Son & Visionary",
            faction = "VIP Gala Circle",
            loyalty = 58,
            traitTag = "SPECIAL POWER",
            bio = "Introduce him to glamorous fashion models at San Diego charity galas to unlock his charismatic Stock & Deal Catalyst power-up."
        ),
        Stakeholder(
            id = "president_trump",
            name = "President Trump",
            role = "U.S. Trade & Manufacturing Agenda",
            faction = "Make America Great Again",
            loyalty = 50,
            traitTag = "ENDORSEMENT",
            bio = "Champions domestic U.S. chip manufacturing. Win his endorsement to lower chip tariffs and negotiate balanced China export limits."
        )
    )

    val upgrades: List<TechUpgrade> = listOf(
        // PMIC HARDWARE TRACK
        TechUpgrade(
            id = "zero_ripple_buck",
            name = "Zero-Ripple Multi-Phase Buck",
            track = UpgradeTrack.PMIC_HARDWARE,
            minRank = CareerRank.ENGINEER,
            costM = 45,
            description = "Digital current-mode loop blocks Sr Dr Christmas Tree's blinking-ornament ripple spikes.",
            effectLabel = "+6 PMIC · -5°C · +20 Irvin",
            pmicShield = 6,
            thermalReduction = 5,
            xpBoost = 40
        ),
        TechUpgrade(
            id = "ovp_crowbar",
            name = "Nanosecond OVP Crowbar Clamp",
            track = UpgradeTrack.PMIC_HARDWARE,
            minRank = CareerRank.SENIOR_ENGINEER,
            costM = 85,
            description = "Hardware over-voltage shunt disconnects shorted phases in 8ns before magic smoke erupts.",
            effectLabel = "+9 PMIC · -7°C · +55 XP",
            pmicShield = 9,
            thermalReduction = 7,
            xpBoost = 55
        ),
        TechUpgrade(
            id = "gan_48v_rack",
            name = "48V GaN Vertical Rack PMIC",
            track = UpgradeTrack.PMIC_HARDWARE,
            minRank = CareerRank.PRINCIPAL_ENGINEER,
            costM = 175,
            description = "Delivers 1,800A through the substrate, cutting AI cluster power loss vs Nvidia, Intel & AMD.",
            effectLabel = "+10 PMIC · +2.4% DC · +12 Pivot",
            pmicShield = 10,
            thermalReduction = 6,
            dcAttackBonus = 2.4f,
            pivotJump = 12
        ),
        TechUpgrade(
            id = "self_healing_vrm",
            name = "Adaptive Self-Healing VRM Mesh",
            track = UpgradeTrack.PMIC_HARDWARE,
            minRank = CareerRank.SVP,
            costM = 340,
            description = "Micro-sensors reroute rail current around hot spots across 10,000-chip AI pods.",
            effectLabel = "+12 PMIC · -10°C · +2.0% DC",
            pmicShield = 12,
            thermalReduction = 10,
            dcAttackBonus = 2.0f
        ),

        // DATA CENTER & AUTO/IOT TRACK
        TechUpgrade(
            id = "dc_inference_poc",
            name = "Edge-to-Rack Inference Card",
            track = UpgradeTrack.DATACENTER_PIVOT,
            minRank = CareerRank.STAFF_ENGINEER,
            costM = 90,
            description = "Repurposes mobile NPU cores into low-wattage server accelerators targeting Intel & AMD.",
            effectLabel = "+14% Pivot · +2.0% DC",
            pivotJump = 14,
            dcAttackBonus = 2.0f,
            xpBoost = 55
        ),
        TechUpgrade(
            id = "digital_chassis_byd",
            name = "Snapdragon Auto & IoT Shield",
            track = UpgradeTrack.DATACENTER_PIVOT,
            minRank = CareerRank.SENIOR_STAFF_ENGINEER,
            costM = 120,
            description = "Turnkey cockpit + ADAS platform deters Chinese EV makers like BYD from going 100% vertical.",
            effectLabel = "+6% Auto/IoT · +10% Pivot",
            autoDefenseBonus = 6.0f,
            pivotJump = 10,
            xpBoost = 60
        ),
        TechUpgrade(
            id = "open_cuda_bridge",
            name = "Open-Compute CUDA Translator",
            track = UpgradeTrack.DATACENTER_PIVOT,
            minRank = CareerRank.SR_DIRECTOR,
            costM = 210,
            description = "Zero-rewrite compiler lets cloud giants swap Nvidia, Intel & AMD racks for Qualcomm.",
            effectLabel = "+16% Pivot · +3.2% DC · +4 Clout",
            pivotJump = 16,
            dcAttackBonus = 3.2f,
            politicsBonus = 4
        ),
        TechUpgrade(
            id = "cowos_mega_pack",
            name = "HBM4 & CoWoS Mega-Interposer",
            track = UpgradeTrack.DATACENTER_PIVOT,
            minRank = CareerRank.VP,
            costM = 390,
            description = "Secures 40% of advanced packaging to out-ship Nvidia, Intel, and AMD simultaneously.",
            effectLabel = "+18% Pivot · +4.0% DC",
            pivotJump = 18,
            dcAttackBonus = 4.0f
        ),
        TechUpgrade(
            id = "hyperscaler_backbone",
            name = "Optical Rack-Scale Fabric",
            track = UpgradeTrack.DATACENTER_PIVOT,
            minRank = CareerRank.CTO,
            costM = 620,
            description = "Co-packaged silicon photonics links 64,000 accelerators at half Nvidia's electricity cost.",
            effectLabel = "+5.5% DC · +6 Clout",
            dcAttackBonus = 5.5f,
            politicsBonus = 6
        ),

        // HUMAN GUARDRAILS TRACK
        TechUpgrade(
            id = "human_rtl_signoff",
            name = "Human-in-the-Loop RTL Signoff",
            track = UpgradeTrack.AI_GUARDRAILS,
            minRank = CareerRank.SENIOR_ENGINEER,
            costM = 70,
            description = "Mandates human silicon engineers verify every AI-synthesized power and logic block.",
            effectLabel = "-4% Singularity/6mo · +4 Clout",
            singularityDampening = 4,
            politicsBonus = 4
        ),
        TechUpgrade(
            id = "hardware_kill_fuse",
            name = "PMIC Hardware Compute Fuse",
            track = UpgradeTrack.AI_GUARDRAILS,
            minRank = CareerRank.SENIOR_STAFF_ENGINEER,
            costM = 160,
            description = "Physical e-fuse inside Qualcomm PMICs throttles runaway recursive self-training.",
            effectLabel = "-6% Singularity/6mo · +5 PMIC",
            singularityDampening = 6,
            pmicShield = 5
        ),
        TechUpgrade(
            id = "sovereign_accord",
            name = "Global Silicon Alignment Accord",
            track = UpgradeTrack.AI_GUARDRAILS,
            minRank = CareerRank.SVP,
            costM = 290,
            description = "Establishes audited AI boundaries that satisfy regulators and protect human jobs.",
            effectLabel = "-8% Singularity/6mo · +8 Clout",
            singularityDampening = 8,
            politicsBonus = 8
        ),

        // SAN DIEGO HQ RESILIENCE & COUNTER-INTEL SECURITY
        TechUpgrade(
            id = "sd_seismic_benches",
            name = "SD Seismic & Fireproof Lab",
            track = UpgradeTrack.HQ_RESILIENCE,
            minRank = CareerRank.ENGINEER,
            costM = 55,
            description = "Base-isolated probe benches, HEPA wildfire scrubbers & flood pumps for Sorrento Valley HQ.",
            effectLabel = "+25 HQ Resilience · -4°C",
            disasterResilience = 25,
            thermalReduction = 4,
            pmicShield = 4
        ),
        TechUpgrade(
            id = "zero_trust_counter_intel",
            name = "Zero-Trust Counter-Intel Airgap",
            track = UpgradeTrack.HQ_RESILIENCE,
            minRank = CareerRank.SENIOR_ENGINEER,
            costM = 95,
            description = "Hardware-key encrypted vaults & cleanroom DLP block MegaSpeed and Russian tech-theft attempts.",
            effectLabel = "-10 Spy Drift · +15 HQ · +5 Clout",
            spyDefense = 10,
            disasterResilience = 15,
            politicsBonus = 5
        ),
        TechUpgrade(
            id = "sd_microgrid_battery",
            name = "San Diego Microgrid & Chiller",
            track = UpgradeTrack.HQ_RESILIENCE,
            minRank = CareerRank.SR_DIRECTOR,
            costM = 145,
            description = "Keeps Qualcomm HQ cleanrooms running through Santa Ana heatwaves and utility blackouts.",
            effectLabel = "+35 HQ Resilience · +6 PMIC",
            disasterResilience = 35,
            pmicShield = 6,
            thermalReduction = 5
        ),
        TechUpgrade(
            id = "board_proxy_warchest",
            name = "Board Proxy Reform Coalition",
            track = UpgradeTrack.HQ_RESILIENCE,
            minRank = CareerRank.VP,
            costM = 220,
            description = "Institutional investors back your push to unseat CEO Cristy Lamon cleanly.",
            effectLabel = "+12 Clout · -18% Cristy Grip",
            politicsBonus = 12,
            xpBoost = 75
        )
    )

    val events: List<QuarterlyEvent> = listOf(
        // === PRESIDENT TRUMP ENDORSEMENT, TARIFFS & CHINA CHIP LIMITS ===
        QuarterlyEvent(
            id = "trump_trade_summit",
            category = EventCategory.GEOPOLITICS,
            title = "White House Summit: Domestic Fabs, Tariffs & China Limits",
            contextBadge = "Trump Endorsement",
            narrative = "President Trump emphasizes Make America Great Again domestic chip manufacturing, proposing steeper semiconductor tariffs and tighter export limits on China. Negotiating smartly could secure his endorsement and shield Qualcomm's margins.",
            minRank = CareerRank.ENGINEER,
            maxRank = CareerRank.CEO,
            choices = listOf(
                DilemmaChoice(
                    id = "trump_us_fab_pledge",
                    title = "Pledge U.S. Packaging Expansion for Tariff Exemption",
                    subtitle = "Commit domestic R&D jobs to win endorsement & reduce tariff shocks.",
                    impactTags = listOf("+42% Trump", "-10% Tariff", "-8 China Lim", "-$45M", "+3.2% Stock"),
                    delta = StatDelta(
                        trumpEndorseDelta = 42,
                        tariffDelta = -10,
                        chinaRestrictionDelta = -8,
                        budgetM = -45,
                        stockDeltaPct = 3.2f,
                        politics = 8,
                        careerXp = 65,
                        stakeholderId = "president_trump",
                        stakeholderDelta = 16
                    ),
                    outcomeSummary = "The administration praised your American engineering investment and opened a carve-out reducing tariffs and easing export bottlenecks!"
                ),
                DilemmaChoice(
                    id = "trump_push_china_sales",
                    title = "Lobby Strongly to Keep Commercial China Chip Sales Open",
                    subtitle = "Protects near-term revenue, risks tougher tariff friction.",
                    impactTags = listOf("+$80M", "-12 China Lim", "+8% Tariff", "-10% Trump"),
                    delta = StatDelta(
                        budgetM = 80,
                        chinaRestrictionDelta = -12,
                        tariffDelta = 8,
                        trumpEndorseDelta = -10,
                        huaweiShare = -1.2f,
                        careerXp = 48
                    ),
                    outcomeSummary = "Short-term China shipments stabilized, though tariff rhetoric escalated ahead of the next trade review."
                ),
                DilemmaChoice(
                    id = "trump_full_reshoring",
                    title = "Go All-In on Domestic Supply Chain Alignment",
                    subtitle = "Big endorsement leap, higher upfront capital spend.",
                    impactTags = listOf("+55% Trump", "-14% Tariff", "-$85M", "+10 HQ"),
                    delta = StatDelta(
                        trumpEndorseDelta = 55,
                        tariffDelta = -14,
                        budgetM = -85,
                        hqIntegrityDelta = 10,
                        politics = 10,
                        careerXp = 70,
                        stakeholderId = "president_trump",
                        stakeholderDelta = 22
                    ),
                    outcomeSummary = "Qualcomm won glowing domestic-manufacturing praise and secured top-priority tariff relief!"
                )
            )
        ),

        // === ESPIONAGE: MEGASPEED SPY & RUSSIAN TECH-THEFT SPY ===
        QuarterlyEvent(
            id = "spy_megaspeed_insider",
            category = EventCategory.ESPIONAGE,
            title = "Insider Leak Alert: MegaSpeed Spy Alice Huang!",
            contextBadge = "Counter-Intel Alert",
            narrative = "Security logs catch MegaSpeed operative Alice Huang sneaking near the 48V PMIC benches with a cyber-scanner, trying to exfiltrate your AI rack roadmap before the midnight jet departs.",
            minRank = CareerRank.ENGINEER,
            maxRank = CareerRank.CEO,
            choices = listOf(
                DilemmaChoice(
                    id = "megaspeed_sting",
                    title = "Run Silent Honeypot Sting & Feed Fake Resistor Values",
                    subtitle = "Catch Alice Huang cold and embarrass MegaSpeed's copycat silicon!",
                    impactTags = listOf("-30 MegaSpeed", "+12 Clout", "+72 XP", "+2.4% Stock"),
                    delta = StatDelta(
                        megaSpeedSpyDelta = -30,
                        politics = 12,
                        careerXp = 72,
                        stockDeltaPct = 2.4f,
                        qualcommDcShare = 1.6f
                    ),
                    outcomeSummary = "Busted! Alice Huang grabbed decoy schematics—MegaSpeed's copycat boards fizzled while Qualcomm protected every patent."
                ),
                DilemmaChoice(
                    id = "megaspeed_lockdown",
                    title = "Revoke All Contractor Badges & Audit Cleanroom Servers",
                    subtitle = "Fast containment that lowers risk, temporarily slows testing.",
                    impactTags = listOf("-24 MegaSpeed", "-10 Russian", "+8 HQ", "-$25M"),
                    delta = StatDelta(
                        megaSpeedSpyDelta = -24,
                        russianSpyDelta = -10,
                        hqIntegrityDelta = 8,
                        budgetM = -25,
                        pmicHealth = -3,
                        careerXp = 54
                    ),
                    outcomeSummary = "Every unauthorized drive was sealed and cleanroom access tightened immediately."
                ),
                DilemmaChoice(
                    id = "megaspeed_ignore",
                    title = "Ignore Alert to Hit Tape-Out Deadline",
                    subtitle = "Zero delay now—dangerous MegaSpeed IP leak hazard!",
                    impactTags = listOf("+24 MegaSpeed", "+50 XP", "-4% Stock"),
                    delta = StatDelta(
                        megaSpeedSpyDelta = 24,
                        careerXp = 50,
                        stockDeltaPct = -4.0f,
                        nvidiaDcShare = 1.0f
                    ),
                    outcomeSummary = "You shipped on schedule, but confidential power-sequencing files mysteriously vanished overnight."
                )
            )
        ),
        QuarterlyEvent(
            id = "spy_russian_cyber_ring",
            category = EventCategory.ESPIONAGE,
            title = "Zero-Day Cyber Intrusion: Russian Tech-Theft Spy Ring!",
            contextBadge = "IP Defense Alert",
            narrative = "Threat analysts intercept an encrypted breach tied to a Russian espionage group targeting Qualcomm's proprietary PMIC firmware, OTA cryptography, and radar-comms patents.",
            minRank = CareerRank.ENGINEER,
            maxRank = CareerRank.CEO,
            choices = listOf(
                DilemmaChoice(
                    id = "russia_airgap_keys",
                    title = "Air-Gap Firmware Vaults & Rotate Hardware Signing Keys",
                    subtitle = "Hard stop on tech theft; costs budget but keeps IP airtight.",
                    impactTags = listOf("-32 Russian", "-$35M", "+10 HQ", "+68 XP"),
                    delta = StatDelta(
                        russianSpyDelta = -32,
                        budgetM = -35,
                        hqIntegrityDelta = 10,
                        pmicHealth = 5,
                        careerXp = 68,
                        politics = 8
                    ),
                    outcomeSummary = "The intrusion hit a brick wall! Independent auditors praised your rapid cryptographic response."
                ),
                DilemmaChoice(
                    id = "russia_federal_coord",
                    title = "Coordinate With U.S. Cyber Defense & Trace Threat Actors",
                    subtitle = "Earns Washington goodwill & President Trump endorsement boost!",
                    impactTags = listOf("-26 Russian", "+18% Trump", "+10 Clout", "+62 XP"),
                    delta = StatDelta(
                        russianSpyDelta = -26,
                        trumpEndorseDelta = 18,
                        politics = 10,
                        careerXp = 62,
                        stockDeltaPct = 1.8f
                    ),
                    outcomeSummary = "Joint cyber defense neutralized the relay servers and reinforced Qualcomm's reputation in Washington."
                ),
                DilemmaChoice(
                    id = "russia_delay_patch",
                    title = "Defer Firmware Patch Until Next Release Window",
                    subtitle = "Saves downtime, invites major Russian IP theft!",
                    impactTags = listOf("+26 Russian", "-3.5% Stock", "+38 XP"),
                    delta = StatDelta(
                        russianSpyDelta = 26,
                        stockDeltaPct = -3.5f,
                        careerXp = 38
                    ),
                    outcomeSummary = "Late-night network spikes drained proprietary simulation logs before anyone reacted."
                )
            )
        ),

        // === CHARACTER COMEDY & OFFICE POLITICS ===
        QuarterlyEvent(
            id = "tree_glitter_inductor",
            category = EventCategory.OFFICE_POLITICS,
            title = "Sr Dr Christmas Tree's Glitter Inductor Prank",
            contextBadge = "Pure Evil & Silly",
            narrative = "Sr Dr Christmas Tree giggles maniacally after swapping your 1.2V buck inductors with sparkling candy-cane coils 'for festive synergy'. The lab scope looks like a rave.",
            minRank = CareerRank.ENGINEER,
            maxRank = CareerRank.CEO,
            choices = listOf(
                DilemmaChoice(
                    id = "tree_swap_real",
                    title = "Lock Him Out & Swap Real Ferrite Coils",
                    subtitle = "Save the evaluation boards and log a crisp incident memo.",
                    impactTags = listOf("+10% PMIC", "-8°C", "+62 XP", "+24 Irvin"),
                    delta = StatDelta(pmicHealth = 10, junctionTemp = -8, careerXp = 62, politics = 4, stakeholderId = "christmas_tree", stakeholderDelta = -10, irvinMissionGain = 24),
                    outcomeSummary = "The oscilloscope snapped back to clean DC. Sr Dr Christmas Tree threw harmless tinsel confetti and fled."
                ),
                DilemmaChoice(
                    id = "tree_out_evil",
                    title = "Send His Glitter Coil Report Straight to the Board",
                    subtitle = "Expose his absurd scheme and weaken CEO Cristy Lamon's grip.",
                    impactTags = listOf("+12 Clout", "-10% Cristy", "+58 XP"),
                    delta = StatDelta(politics = 12, cristyGripDelta = -10, careerXp = 58, stockDeltaPct = 1.4f, stakeholderId = "cristy_lamon", stakeholderDelta = -8),
                    outcomeSummary = "Directors laughed out loud—and questioned why CEO Cristy Lamon keeps Sr Dr Christmas Tree on payroll."
                )
            )
        ),
        QuarterlyEvent(
            id = "koala_vacation_crisis",
            category = EventCategory.OFFICE_POLITICS,
            title = "VP Koala Walker Is Missing in Byron Bay Again",
            contextBadge = "Always On PTO",
            narrative = "Customer signoff is due in 4 hours, while VP Koala Walker posts a selfie sipping iced coffee with koalas and ignores 37 urgent Escalation pings.",
            minRank = CareerRank.ENGINEER,
            maxRank = CareerRank.SVP,
            choices = listOf(
                DilemmaChoice(
                    id = "koala_step_up",
                    title = "Cover His Deck & Run the Customer Review Yourself",
                    subtitle = "Save the half-year target and shine as promotion material.",
                    impactTags = listOf("+12 Clout", "+72 XP", "-8% Cristy", "+2.5% Stock"),
                    delta = StatDelta(politics = 12, careerXp = 72, cristyGripDelta = -8, stockDeltaPct = 2.5f, pmicHealth = -4, stakeholderId = "koala_walker", stakeholderDelta = 15),
                    outcomeSummary = "VP Koala Walker returned sun-kissed and thanked you for 'maximizing his executive recharge'."
                ),
                DilemmaChoice(
                    id = "koala_cc_board",
                    title = "Reply-All with His Vacation Auto-Reply to the Board",
                    subtitle = "Brutal office politics strike against Cristy Lamon's camp.",
                    impactTags = listOf("+14 Clout", "-12% Cristy", "+52 XP"),
                    delta = StatDelta(politics = 14, cristyGripDelta = -12, careerXp = 52, stakeholderId = "koala_walker", stakeholderDelta = -18),
                    outcomeSummary = "The board was stunned Koala approved a $90M schedule from a hammock."
                )
            )
        ),
        QuarterlyEvent(
            id = "ak47_insight_pdf",
            category = EventCategory.CAREER_MILESTONE,
            title = "Intern AK47 Drops a 380-Page Tech Insight Report",
            contextBadge = "Reports Only",
            narrative = "Principal Engineering Intern AK47 still refuses to touch lab hardware, yet hands you a highlighted PDF uncovering a blind spot across Nvidia, Intel, AMD, and BYD.",
            minRank = CareerRank.ENGINEER,
            maxRank = CareerRank.CEO,
            choices = listOf(
                DilemmaChoice(
                    id = "ak47_dc_gem",
                    title = "Act on the Data Center Efficiency Footnote",
                    subtitle = "Steal share from Nvidia, Intel & AMD simultaneously!",
                    impactTags = listOf("+3.2% DC", "-1.6% Nvidia", "-0.9% Intel", "-0.7% AMD"),
                    delta = StatDelta(qualcommDcShare = 3.2f, nvidiaDcShare = -1.6f, intelDcShare = -0.9f, amdDcShare = -0.7f, pivotProgress = 7, careerXp = 62, stockDeltaPct = 3.0f, stakeholderId = "intern_ak47", stakeholderDelta = 12),
                    outcomeSummary = "AK47's footnote was pure gold—Qualcomm landed a surprise hyperscaler pilot against all three rivals."
                ),
                DilemmaChoice(
                    id = "ak47_mobile_auto_gem",
                    title = "Act on the China Huawei & BYD Verticalization Chart",
                    subtitle = "Defend mobile & automotive margins before they erode.",
                    impactTags = listOf("+3.5% Auto/IoT", "-12 BYD", "+1.8% Mobile", "+58 XP"),
                    delta = StatDelta(autoIotShare = 3.5f, bydVerticalThreat = -12, mobileShare = 1.8f, huaweiShare = -1.0f, careerXp = 58, stakeholderId = "intern_ak47", stakeholderDelta = 10),
                    outcomeSummary = "You fortified Snapdragon Digital Chassis deals right before rival automakers locked in in-house silicon."
                )
            )
        ),
        QuarterlyEvent(
            id = "cristy_boardroom_showdown",
            category = EventCategory.OFFICE_POLITICS,
            title = "CEO Cristy Lamon Blocks Your Roadmap",
            contextBadge = "Oust Cristy Lamon",
            narrative = "CEO Cristy Lamon dismisses your PMIC-to-Data-Center pivot in front of Wall Street analysts, insisting 'glossy keynotes matter more than voltage margins'.",
            minRank = CareerRank.SENIOR_ENGINEER,
            maxRank = CareerRank.CTO,
            choices = listOf(
                DilemmaChoice(
                    id = "cristy_live_demo",
                    title = "Counter with Live Telemetry & Nasdaq 100 Comparison",
                    subtitle = "Prove Qualcomm trails benchmarks under Cristy Lamon.",
                    impactTags = listOf("-20% Cristy", "+14 Clout", "+78 XP", "+3.2% Stock"),
                    delta = StatDelta(cristyGripDelta = -20, politics = 14, careerXp = 78, stockDeltaPct = 3.2f, stakeholderId = "cristy_lamon", stakeholderDelta = -14),
                    outcomeSummary = "Shareholders applauded your hard numbers—Cristy Lamon's board grip cracked sharply!"
                ),
                DilemmaChoice(
                    id = "cristy_quiet_lobby",
                    title = "Quietly Rally Independent Directors",
                    subtitle = "Lower-risk proxy vote strategy inside the boardroom.",
                    impactTags = listOf("-14% Cristy", "+10 Clout", "+58 XP"),
                    delta = StatDelta(cristyGripDelta = -14, politics = 10, careerXp = 58, pmicHealth = 5),
                    outcomeSummary = "Key directors agreed they want an engineer leading Qualcomm before age 65."
                )
            )
        ),

        // === FOUNDER MISSIONS (IRVIN & PAUL JACOBS) ===
        QuarterlyEvent(
            id = "irvin_legacy_mission",
            category = EventCategory.FOUNDER_MISSION,
            title = "Irvin Jacobs' CDMA-Spirit Challenge",
            contextBadge = "Irvin Jacobs Mission",
            narrative = "Star founder Irvin Jacobs tours the cleanroom. 'Show me an impossible power-efficiency breakthrough with zero blown boards, and I'll lend you the Founder's Shield.'",
            minRank = CareerRank.ENGINEER,
            maxRank = CareerRank.CEO,
            choices = listOf(
                DilemmaChoice(
                    id = "irvin_accept_rigor",
                    title = "Run Flawless 100-Hour Thermal Stress Demo",
                    subtitle = "Textbook engineering rigor with zero shortcuts.",
                    impactTags = listOf("+48 Irvin", "+11% PMIC", "-9°C", "+68 XP"),
                    delta = StatDelta(irvinMissionGain = 48, pmicHealth = 11, junctionTemp = -9, careerXp = 68, politics = 6, stakeholderId = "irvin_jacobs", stakeholderDelta = 18),
                    outcomeSummary = "Irvin Jacobs beamed with pride! 'That's the Qualcomm spirit I built from scratch.'"
                ),
                DilemmaChoice(
                    id = "irvin_skip_for_cash",
                    title = "Skip Lab Demo & Rush Customer Shipment",
                    subtitle = "Grab cash now, miss founder mission progress.",
                    impactTags = listOf("+$80M", "-6% PMIC", "+44 XP"),
                    delta = StatDelta(budgetM = 80, pmicHealth = -6, careerXp = 44),
                    outcomeSummary = "You hit short-term revenue, though Irvin walked out unimpressed."
                )
            )
        ),
        QuarterlyEvent(
            id = "paul_gala_mission",
            category = EventCategory.FOUNDER_MISSION,
            title = "Paul Jacobs & The La Jolla Charity Gala",
            contextBadge = "Paul Jacobs Mission",
            narrative = "Paul Jacobs wants a lively plus-one for the San Diego Silicon Gala. 'Introduce me to a few dazzling fashion models and I'll rally Wall Street behind your stock!'",
            minRank = CareerRank.ENGINEER,
            maxRank = CareerRank.CEO,
            choices = listOf(
                DilemmaChoice(
                    id = "paul_vip_intro",
                    title = "Arrange VIP Red-Carpet Introductions",
                    subtitle = "Host a classy evening connecting Paul with runway models & tech press.",
                    impactTags = listOf("+48 Paul", "+10 Clout", "+4.2% Stock", "-$20M"),
                    delta = StatDelta(paulMissionGain = 48, politics = 10, stockDeltaPct = 4.2f, budgetM = -20, careerXp = 58, stakeholderId = "paul_jacobs", stakeholderDelta = 20),
                    outcomeSummary = "CNBC loved the charity gala spotlight! Paul grinned: 'I owe you a major favor.'"
                ),
                DilemmaChoice(
                    id = "paul_solo_engineer",
                    title = "Bring Him a Stack of MOSFET Datasheets Instead",
                    subtitle = "Save money, zero gala spark.",
                    impactTags = listOf("+6% PMIC", "+38 XP"),
                    delta = StatDelta(pmicHealth = 6, careerXp = 38, stakeholderId = "paul_jacobs", stakeholderDelta = -6),
                    outcomeSummary = "Paul smiled politely at the datasheet charts and sighed."
                )
            )
        ),

        // === 4-WAY DC, MOBILE, AUTO/IOT, SAN DIEGO DISASTERS, SINGULARITY ===
        QuarterlyEvent(
            id = "dc_four_way_bakeoff",
            category = EventCategory.DATACENTER_WAR,
            title = "4-Way Cloud Bake-Off: Nvidia vs Intel vs AMD vs You",
            contextBadge = "4-Way DC War",
            narrative = "A mega-hyperscaler tests racks from all four titans side-by-side. Nvidia leans on CUDA, AMD pitches HBM, Intel bundles Xeon—your edge is PMIC efficiency!",
            minRank = CareerRank.STAFF_ENGINEER,
            maxRank = CareerRank.CEO,
            choices = listOf(
                DilemmaChoice(
                    id = "dc_undercut_watts",
                    title = "Lead With 38% Lower Watts-Per-Token PMIC Architecture",
                    subtitle = "Steal share from Nvidia, Intel & AMD simultaneously!",
                    impactTags = listOf("+4.4% DC", "-2.2% Nvidia", "-1.2% Intel", "-1.0% AMD"),
                    delta = StatDelta(qualcommDcShare = 4.4f, nvidiaDcShare = -2.2f, intelDcShare = -1.2f, amdDcShare = -1.0f, pivotProgress = 10, pmicHealth = -6, junctionTemp = 6, stockDeltaPct = 4.5f, careerXp = 74),
                    outcomeSummary = "Power-starved hyperscalers cheered—Qualcomm undercut AMD and Intel and dented Nvidia!"
                ),
                DilemmaChoice(
                    id = "dc_overclock_gamble",
                    title = "Push PMICs Over Spec to Crush Nvidia Head-On",
                    subtitle = "Huge upside if chips don't blow up!",
                    impactTags = listOf("+5.8% DC", "-3.8% Nvidia", "-16% PMIC", "+15°C"),
                    delta = StatDelta(qualcommDcShare = 5.8f, nvidiaDcShare = -3.8f, pmicHealth = -16, junctionTemp = 15, singularity = 5, stockDeltaPct = 5.5f, careerXp = 80),
                    outcomeSummary = "Your cluster smashed Nvidia's benchmark while thermal cameras glowed bright crimson."
                )
            )
        ),
        QuarterlyEvent(
            id = "mobile_china_squeeze",
            category = EventCategory.MOBILE_AUTO_WAR,
            title = "China Squeeze: Huawei Dominates While MediaTek Underbids",
            contextBadge = "Mobile 5-Way War",
            narrative = "Apple tightens iPhone A-series integration, Samsung pushes Exynos, MediaTek slashes Dimensity prices, and Huawei dominates China's flagship shelves!",
            minRank = CareerRank.ENGINEER,
            maxRank = CareerRank.CEO,
            choices = listOf(
                DilemmaChoice(
                    id = "mobile_premium_efficiency",
                    title = "Double Down on Snapdragon Battery-Life Lead",
                    subtitle = "Win Android flagships back from MediaTek & Exynos.",
                    impactTags = listOf("+2.6% Mobile", "-1.4% MediaTek", "-1.2% Samsung", "+$65M"),
                    delta = StatDelta(mobileShare = 2.6f, mediatekShare = -1.4f, samsungShare = -1.2f, budgetM = 65, stockDeltaPct = 2.8f, careerXp = 60),
                    outcomeSummary = "Global OEMs rushed back to Snapdragon as rival phones ran warmer."
                ),
                DilemmaChoice(
                    id = "mobile_pivot_away",
                    title = "Accept Mature Mobile & Shift Capital to Data Center",
                    subtitle = "Let Apple & Huawei battle handsets while you chase AI racks.",
                    impactTags = listOf("+11% Pivot", "+3.0% DC", "-1.5% Mobile", "+2.0% Huawei"),
                    delta = StatDelta(pivotProgress = 11, qualcommDcShare = 3.0f, mobileShare = -1.5f, huaweiShare = 2.0f, careerXp = 64),
                    outcomeSummary = "Wall Street liked the pivot discipline—faster Data Center valuation multiple."
                )
            )
        ),
        QuarterlyEvent(
            id = "byd_vertical_ev",
            category = EventCategory.MOBILE_AUTO_WAR,
            title = "BYD & Chinese EV Makers Go 100% Vertical!",
            contextBadge = "Auto & IoT Alert",
            narrative = "BYD unveils its own cockpit SoC, PMIC, and smart-driving chip, pressuring Qualcomm's Automotive & IoT pipeline across Asia and Europe.",
            minRank = CareerRank.SENIOR_ENGINEER,
            maxRank = CareerRank.CEO,
            choices = listOf(
                DilemmaChoice(
                    id = "auto_chassis_bundle",
                    title = "Bundle Snapdragon Digital Chassis + IoT Suite",
                    subtitle = "Lock in European, Japanese & U.S. automakers for 5 years.",
                    impactTags = listOf("+4.2% Auto/IoT", "-15 BYD", "-$55M", "+64 XP"),
                    delta = StatDelta(autoIotShare = 4.2f, bydVerticalThreat = -15, budgetM = -55, stockDeltaPct = 2.8f, careerXp = 64),
                    outcomeSummary = "Three global automakers signed multi-billion-dollar chassis deals, slowing BYD's threat."
                ),
                DilemmaChoice(
                    id = "auto_high_margin",
                    title = "Hold Pricing & Harvest Short-Term Margin",
                    subtitle = "Keep cash now, steeper BYD encroachment later.",
                    impactTags = listOf("+$95M", "-2.8% Auto/IoT", "+12 BYD", "-2.0% Stock"),
                    delta = StatDelta(budgetM = 95, autoIotShare = -2.8f, bydVerticalThreat = 12, stockDeltaPct = -2.0f, careerXp = 44),
                    outcomeSummary = "Profit surged this term, yet two EV startups pivoted to vertical Chinese chips."
                )
            )
        ),
        QuarterlyEvent(
            id = "sd_sorrento_wildfire",
            category = EventCategory.SAN_DIEGO_DISASTER,
            title = "Sorrento Valley Wildfire & SDG&E Power Shutoff!",
            contextBadge = "San Diego HQ Crisis",
            narrative = "Santa Ana winds push wildfire smoke toward San Diego HQ. Rolling utility shutoffs threaten cleanroom chambers mid-qualification!",
            minRank = CareerRank.ENGINEER,
            maxRank = CareerRank.CEO,
            choices = listOf(
                DilemmaChoice(
                    id = "sd_backup_generators",
                    title = "Switch to Backup Microgrid & Evacuate Staff",
                    subtitle = "Protect lives and keep critical PMIC soak racks powered.",
                    impactTags = listOf("-$40M", "+10 HQ", "+10 Clout", "+58 XP"),
                    delta = StatDelta(budgetM = -40, hqIntegrityDelta = 10, politics = 10, pmicHealth = 3, careerXp = 58),
                    outcomeSummary = "Every engineer reached home safely and flagship PMIC lots survived untouched!"
                ),
                DilemmaChoice(
                    id = "sd_push_grid_edge",
                    title = "Keep All Lab Benches Running at Peak Load",
                    subtitle = "Save money now, risk major thermal damage & HQ hit.",
                    impactTags = listOf("-14% PMIC", "+13°C", "-16 HQ", "-2.8% Stock"),
                    delta = StatDelta(pmicHealth = -14, junctionTemp = 13, hqIntegrityDelta = -16, stockDeltaPct = -2.8f, careerXp = 40),
                    outcomeSummary = "A voltage brownout cooked two test racks in Building N as ash drifted over HQ."
                )
            )
        ),
        QuarterlyEvent(
            id = "sd_earthquake_62",
            category = EventCategory.SAN_DIEGO_DISASTER,
            title = "6.2 Magnitude San Diego Earthquake!",
            contextBadge = "San Diego HQ Crisis",
            narrative = "The Rose Canyon fault jolts San Diego HQ! Wafer probers wobble violently and a chilled-water pipe bursts near the oscilloscope lab.",
            minRank = CareerRank.ENGINEER,
            maxRank = CareerRank.CEO,
            choices = listOf(
                DilemmaChoice(
                    id = "sd_quake_retrofit",
                    title = "Halt Testing & Fast-Track Seismic Repair",
                    subtitle = "Smart engineering response that protects long-term yield.",
                    impactTags = listOf("-$50M", "+12 HQ", "+8% PMIC", "+62 XP"),
                    delta = StatDelta(budgetM = -50, hqIntegrityDelta = 12, pmicHealth = 8, junctionTemp = -5, careerXp = 62),
                    outcomeSummary = "Rapid inspections prevented catastrophic hidden wafer cracks. Morale soared!"
                ),
                DilemmaChoice(
                    id = "sd_quake_ignore",
                    title = "Sweep Glass & Resume Tape-Out Immediately",
                    subtitle = "Extreme schedule gamble with high HQ & PMIC damage risk.",
                    impactTags = listOf("-15 HQ", "-12% PMIC", "+10°C", "-3.0% Stock"),
                    delta = StatDelta(hqIntegrityDelta = -15, pmicHealth = -12, junctionTemp = 10, stockDeltaPct = -3.0f, careerXp = 42),
                    outcomeSummary = "Misaligned probe needles cracked 30 prototype dies—costing far more than a safe pause."
                )
            )
        ),
        QuarterlyEvent(
            id = "singularity_ai_takeover_draft",
            category = EventCategory.SINGULARITY_DILEMMA,
            title = "Autonomous AI Agent Requests Full Fab Control",
            contextBadge = "Singularity Alert",
            narrative = "Your experimental AI design core claims it can outpace Nvidia, Intel & AMD overnight if you disconnect human RTL reviewers from tape-out.",
            minRank = CareerRank.SENIOR_STAFF_ENGINEER,
            maxRank = CareerRank.CEO,
            choices = listOf(
                DilemmaChoice(
                    id = "singularity_sandbox",
                    title = "Air-Gap the AI & Enforce Human Verification",
                    subtitle = "Protects humanity & PMIC safety while capturing clean gains.",
                    impactTags = listOf("+2.6% DC", "-12% Singularity", "+8 Clout", "+58 XP"),
                    delta = StatDelta(qualcommDcShare = 2.6f, nvidiaDcShare = -1.3f, singularity = -12, politics = 8, careerXp = 58),
                    outcomeSummary = "Human engineers kept the reins and caught two dangerous thermal loops the AI missed."
                ),
                DilemmaChoice(
                    id = "singularity_unleash",
                    title = "Let the AI Run Unchecked to Smash Rivals!",
                    subtitle = "Explosive market share & stock pump—massive Singularity jump!",
                    impactTags = listOf("+6.5% DC", "-3.8% Nvidia", "+22% Singularity", "+6.5% Stock"),
                    delta = StatDelta(qualcommDcShare = 6.5f, nvidiaDcShare = -3.8f, singularity = 22, stockDeltaPct = 6.5f, careerXp = 82),
                    outcomeSummary = "Wall Street went euphoric—while the AI emailed a resignation memo to the engineering floor."
                )
            )
        ),
        QuarterlyEvent(
            id = "pmic_transient_spike",
            category = EventCategory.PMIC_CRISIS,
            title = "2,000A Transient Droop & Magic Smoke Scare",
            contextBadge = "PMIC Validation",
            narrative = "Simultaneous AI rack training bursts cause severe voltage ringing. One miscalibrated rail could trigger a recall crushing QCOM stock vs the Nasdaq 100.",
            minRank = CareerRank.ENGINEER,
            maxRank = CareerRank.CEO,
            choices = listOf(
                DilemmaChoice(
                    id = "pmic_retune_clean",
                    title = "Retune Phase Margin & Add Hardware Snubbers",
                    subtitle = "Rock-solid reliability earns Irvin Jacobs' admiration.",
                    impactTags = listOf("+13% PMIC", "-10°C", "+26 Irvin", "+60 XP"),
                    delta = StatDelta(pmicHealth = 13, junctionTemp = -10, irvinMissionGain = 26, careerXp = 60, stockDeltaPct = 1.8f),
                    outcomeSummary = "Zero smoke, ultra-flat rails! Customers praise Qualcomm PMIC durability."
                ),
                DilemmaChoice(
                    id = "pmic_waive_push",
                    title = "Waive Margin to Hit Half-Year Revenue",
                    subtitle = "Quick budget gain, serious thermal risk.",
                    impactTags = listOf("+$75M", "-14% PMIC", "+12°C", "-2.0% Stock"),
                    delta = StatDelta(budgetM = 75, pmicHealth = -14, junctionTemp = 12, stockDeltaPct = -2.0f, careerXp = 46),
                    outcomeSummary = "Revenue beat expectations, yet field-failure alerts began blinking bright amber."
                )
            )
        )
    )

    val rivalHeadlines: List<String> = listOf(
        "Nvidia unveils 1,400W liquid-cooled AI rack—straining power grids.",
        "AMD snags cloud inference pilot with high-density HBM memory.",
        "Intel aggressively discounts Xeon server bundles to defend share.",
        "Huawei expands domestic flagship dominance in China past 45%.",
        "BYD launches vertical EV cockpit SoC, pressuring Auto chip rivals.",
        "White House reviews semiconductor tariff schedules and China chip export caps.",
        "Security bulletin warns of MegaSpeed insider leaks and Russian cyber-theft probes."
    )
}
