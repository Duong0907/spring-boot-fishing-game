package com.duong.fishing.cast.strategy.price;

import com.duong.fishing.setting.SettingService;
import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class PriceCalculatorResolver {

    private final List<PriceCalculatorStrategy> strategies;
    private final SettingService settingService;

    static final String PRICE_CALCULATOR_SETTING = "price_calculator_strategy";
    static final String DEFAULT_PRICE_CALCULATOR = DefaultPriceCalculatorStrategy.KEY;

    public PriceCalculatorStrategy resolve() {
        String requested = settingService.getValueFromKey(PRICE_CALCULATOR_SETTING).orElse(DEFAULT_PRICE_CALCULATOR);

        for (PriceCalculatorStrategy strategy : strategies) {
            if (strategy.key().equalsIgnoreCase(requested)) {
                return strategy;
            }
        }

        // Default strategy is DefaultPriceCalculatorStrategy
        return strategies
            .stream()
            .filter(strategy -> strategy.key().equals(DEFAULT_PRICE_CALCULATOR))
            .findFirst()
            .orElseThrow(() ->
                new IllegalStateException(
                    "No price calculator strategy registered for key '" + DEFAULT_PRICE_CALCULATOR + "'"
                )
            );
    }
}
