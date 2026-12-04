package com.duong.fishing.cast.strategy.cast;

import com.duong.fishing.cast.type.CastOutcome;

public interface CastStrategy {
    String key();

    CastOutcome roll(int missReductionPercent);
}
