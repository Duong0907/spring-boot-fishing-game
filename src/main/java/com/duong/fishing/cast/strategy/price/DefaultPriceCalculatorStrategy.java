package com.duong.fishing.cast.strategy.price;

import com.duong.fishing.species.FishSpecies;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.stereotype.Component;

@Component
public class DefaultPriceCalculatorStrategy implements PriceCalculatorStrategy {

    public static final String KEY = "default";

    @Override
    public String key() {
        return KEY;
    }

    @Override
    public long calculate(FishSpecies species, BigDecimal weight) {
        // coins = basePrice × tier multiplier × (weight / average weight)

        BigDecimal averageWeight = species
            .getMinWeight()
            .add(species.getMaxWeight())
            .divide(BigDecimal.valueOf(2), 2, RoundingMode.HALF_UP);

        BigDecimal weightRatio = weight.divide(averageWeight, 4, RoundingMode.HALF_UP);

        return BigDecimal.valueOf(species.getBasePrice())
            .multiply(species.getTier().getPriceMultiplier())
            .multiply(weightRatio)
            .setScale(0, RoundingMode.HALF_UP)
            .longValueExact();
    }
}
