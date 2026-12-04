package com.duong.fishing.cast.strategy.price;

import com.duong.fishing.setting.Setting;
import com.duong.fishing.setting.SettingRepository;
import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class PriceCalculatorResolver {

    private final List<PriceCalculatorStrategy> strategies;
    private final SettingRepository settingRepository;

    static final String PRICE_CALCULATOR_SETTING = "price_calculator_strategy";
    static final String DEFAULT_PRICE_CALCULATOR = DefaultPriceCalculatorStrategy.KEY;

    public PriceCalculatorStrategy resolve() {
        String requested = settingRepository
            .findById(PRICE_CALCULATOR_SETTING)
            .map(Setting::getValue)
            .map(String::trim)
            .filter(value -> !value.isEmpty())
            .orElse(DEFAULT_PRICE_CALCULATOR);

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
