package com.duong.fishing.cast.type;

import com.duong.fishing.species.FishSpecies;

import java.math.BigDecimal;

public sealed interface CastOutcome {

    record Miss() implements CastOutcome {
    }

    record Caught(FishSpecies species, BigDecimal weight) implements CastOutcome {
    }
}