package com.duong.fishing.cast.strategy.cast;

import com.duong.fishing.setting.Setting;
import com.duong.fishing.setting.SettingRepository;
import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class CastStrategyResolver {

    static final String STRATEGY_SETTING = "cast_strategy";
    private static final String DEFAULT_STRATEGY = WeightedRandomCastStrategy.KEY;

    private final List<CastStrategy> strategies;
    private final SettingRepository settingRepository;

    // Resolve cast strategy from setting
    public CastStrategy resolve() {
        String requested = settingRepository
            .findById(STRATEGY_SETTING)
            .map(Setting::getValue)
            .map(String::trim)
            .filter(value -> !value.isEmpty())
            .orElse(DEFAULT_STRATEGY);

        for (CastStrategy strategy : strategies) {
            if (strategy.key().equalsIgnoreCase(requested)) {
                return strategy;
            }
        }

        // Default strategy is WeightedRandomCastStrategy
        return strategies
            .stream()
            .filter(strategy -> strategy.key().equals(DEFAULT_STRATEGY))
            .findFirst()
            .orElseThrow(() ->
                new IllegalStateException("No cast strategy registered for key '" + DEFAULT_STRATEGY + "'")
            );
    }
}
