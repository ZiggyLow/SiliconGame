package com.example.model

enum class BurstStyle {
    THERMAL_SURGE,
    BOARDROOM_CLASH,
    HYPERSCALE_NOVA,
    MOBILE_STRIKE,
    AUTO_TURBO,
    SINGULARITY_RIFT,
    TRADE_SHIELD,
    SEISMIC_QUAKE,
    ESPIONAGE_ALERT,
    GALA_FIREWORKS,
    FOUNDER_ULTIMATE,
    PROMOTION_SUPERNOVA,
    TECH_DEPLOY,
    COUNTER_INTEL_SWEEP
}

enum class TauntCharacter {
    NONE,
    KOALA_WALKER,
    CHRISTMAS_TREE,
    ALICE_HUANG_SPY,
    TRIO_CHAOS
}

data class ActionBurst(
    val id: Long,
    val style: BurstStyle,
    val headline: String,
    val subline: String,
    val chips: List<String> = emptyList(),
    val intensity: Float = 1.0f, // 0.8..1.6
    val shakeMagnitude: Float = 1.0f, // 0..2.0
    val includeMegaSpeedFlyby: Boolean = false,
    val tauntCharacter: TauntCharacter = TauntCharacter.KOALA_WALKER,
    val tauntLine: String = ""
)
