package com.duong.fishing.cast.strategy.price;

import com.duong.fishing.species.FishSpecies;
import java.math.BigDecimal;

public interface PriceCalculatorStrategy {
    String key();
    long calculate(FishSpecies species, BigDecimal weight);
}
