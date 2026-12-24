package com.example.autosilent

import android.content.Context

data class PrayerRuleConfig(
    val name: String,
    val baseRequestCode: Int,
    val enabled: Boolean = true,
    val silentBeforeMinutes: Int = 5,
    val vibrateAfterMinutes: Int = 15,
    val manualMinutesFromMidnight: Int? = null
)

object PrayerPreferences {
    private const val PREFS_NAME = "prayer_silent_prefs"

    private val defaultPrayers = listOf(
        PrayerRuleConfig("Fajr", 2000),
        PrayerRuleConfig("Dhuhr", 2100),
        PrayerRuleConfig("Asr", 2200),
        PrayerRuleConfig("Maghrib", 2300),
        PrayerRuleConfig("Isha", 2400)
    )

    fun loadRules(context: Context): List<PrayerRuleConfig> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return defaultPrayers.map { def ->
            val enabled = prefs.getBoolean("${def.name}_enabled", def.enabled)
            val before = prefs.getInt("${def.name}_before", def.silentBeforeMinutes)
            val after = prefs.getInt("${def.name}_after", def.vibrateAfterMinutes)
            val manualRaw = prefs.getInt("${def.name}_manual", -1)
            val manual = if (manualRaw >= 0) manualRaw else null

            def.copy(
                enabled = enabled,
                silentBeforeMinutes = before,
                vibrateAfterMinutes = after,
                manualMinutesFromMidnight = manual
            )
        }
    }

    fun saveRule(context: Context, rule: PrayerRuleConfig) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit()
            .putBoolean("${rule.name}_enabled", rule.enabled)
            .putInt("${rule.name}_before", rule.silentBeforeMinutes)
            .putInt("${rule.name}_after", rule.vibrateAfterMinutes)
            .putInt("${rule.name}_manual", rule.manualMinutesFromMidnight ?: -1)
            .apply()
    }
}
