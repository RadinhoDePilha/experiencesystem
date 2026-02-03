package com.troubledev.level;

public class XPTable {

    private static final long[] LEVEL_THRESHOLDS = {
            0L,
            100L,
            250L,
            500L,
            900L,
            1500L,
            2500L,
            4000L,
            6000L,
            9000L
    };

    public static final int MAX_LEVEL = LEVEL_THRESHOLDS.length;
    public static final int START_LEVEL = 1;

    private XPTable() {}
    /**
     * Finds the highest level whose XP threshold the player has reached.
     *
     * Iterates from max level down to 1. First threshold that's <= totalXP wins.
     * Example: totalXP=150 -> checks level 10 (9000? no), level 9 ( 6000? no), ...
     * Level 2 (100? yes) -> returns 2.
     *
     * Simple loop is fine here  - with 10 levels, binary search would be overkill
     */
    public static int getLevelForXP(long totalXP) {
        if (totalXP < 0) return START_LEVEL;

        for (int level = MAX_LEVEL; level >= START_LEVEL; level--) {
            if (totalXP >= LEVEL_THRESHOLDS[level - 1]) {
                return level;
            }
        }
        return START_LEVEL;
    }

    public static long getXPForLevel(int level) {
        if (level < START_LEVEL) return 0L;
        if (level > MAX_LEVEL) return LEVEL_THRESHOLDS[MAX_LEVEL - 1];
        return LEVEL_THRESHOLDS[level - 1];

    }

    public static long getXPInCurrentLevel(long totalXP) {
        var level = getLevelForXP(totalXP);
        if (level >= MAX_LEVEL) return 0;
        return totalXP - getXPForLevel(level);
    }

    public static float getXPToNextLevel(long totalXP) {
        var level = getLevelForXP(totalXP);
        if (level >= MAX_LEVEL) return 0L;
        return LEVEL_THRESHOLDS[level] - totalXP;
    }

    public static float getProgressToNextLevel(long totalXP) {
        var level = getLevelForXP(totalXP);
        if (level >= MAX_LEVEL) return 1.0f;

        var xptonextlevel = getXPToNextLevel(totalXP);
        return totalXP == 0? 1.0f : (float) 1.0f - (xptonextlevel / totalXP);
    }
}
