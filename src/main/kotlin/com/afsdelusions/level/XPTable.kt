package com.afsdelusions.level

object XPTable {
    private val LEVEL_THRESHOLDS = arrayOf(
        0L, 100L, 250L, 500L, 900L, 1500L, 2500L, 4000L, 6000L, 9000L
    )

    val MAX_LEVEL = LEVEL_THRESHOLDS.size
    const val START_LEVEL = 1

    fun getLevelForXP(totalXP: Long): Int {
        if (totalXP <= 0) return START_LEVEL

        for (level in MAX_LEVEL downTo START_LEVEL) {
            if (totalXP >= LEVEL_THRESHOLDS[level - 1]) {
                return level
            }
        }

        return START_LEVEL
    }

    fun getXPForLevel(level: Int): Long {
        if (level < START_LEVEL) return 0L
        if (level > MAX_LEVEL) return LEVEL_THRESHOLDS.last()
        return LEVEL_THRESHOLDS[level - 1]
    }

    fun getXPInCurrentLevel(totalXP: Long): Long {
        val level = getLevelForXP(totalXP)
        return totalXP - getXPForLevel(level)
    }

    fun getXPToNextLevel(totalXP: Long): Long {
        val level = getLevelForXP(totalXP)
        if (level >= MAX_LEVEL) return 0L
        return LEVEL_THRESHOLDS[level] - totalXP
    }

    fun getProgressToNextLevel(totalXP: Long): Float {
        val level = getLevelForXP(totalXP)
        if (level >= MAX_LEVEL) return 1.0f

        val currentThreshold = LEVEL_THRESHOLDS[level - 1]
        val nextThreshold = LEVEL_THRESHOLDS[level]
        val xpInLevel = totalXP - currentThreshold
        val xpNeeded = nextThreshold - currentThreshold

        return if (xpNeeded == 0L) 1.0f else xpInLevel.toFloat() / xpNeeded
    }
}