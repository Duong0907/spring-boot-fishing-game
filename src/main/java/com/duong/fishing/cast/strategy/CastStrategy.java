package com.duong.fishing.cast.strategy;

import com.duong.fishing.cast.type.CastOutcome;

/**
 * Pluggable casting algorithm. The active implementation is selected per request
 * from the {@code cast_strategy} setting.
 */
public interface CastStrategy {

    /**
     * Stable key used in the {@code cast_strategy} setting.
     */
    String key();

    /**
     * Rolls a single cast.
     *
     * @param missReductionPercent reduction applied to the base MISS chance
     */
    CastOutcome roll(int missReductionPercent);
}
