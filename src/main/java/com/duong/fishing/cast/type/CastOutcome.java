package com.duong.fishing.cast.type;

import com.duong.fishing.species.FishSpecies;

import java.math.BigDecimal;

public record CastOutcome(CastResult result, FishSpecies species, BigDecimal weight) {

    public static CastOutcome miss() {
        return new CastOutcome(CastResult.MISS, null, null);
    }

    public static CastOutcome caught(FishSpecies species, BigDecimal weight) {
        return new CastOutcome(CastResult.CAUGHT, species, weight);
    }
}
