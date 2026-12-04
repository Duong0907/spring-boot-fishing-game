package com.duong.fishing.cast.strategy;

import com.duong.fishing.setting.Setting;
import com.duong.fishing.setting.SettingRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Resolves the active {@link CastStrategy} per request from the {@code cast_strategy}
 * setting, so it can be changed at runtime without a redeploy.
 */
@Component
@AllArgsConstructor
public class CastStrategyResolver {

    static final String STRATEGY_SETTING = "cast_strategy";
    private static final String DEFAULT_STRATEGY = WeightedRandomCastStrategy.KEY;

    private final List<CastStrategy> strategies;
    private final SettingRepository settingRepository;

    public CastStrategy resolve() {
        String requested = settingRepository.findById(STRATEGY_SETTING)
                .map(Setting::getValue)
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .orElse(DEFAULT_STRATEGY);

        for (CastStrategy strategy : strategies) {
            if (strategy.key().equalsIgnoreCase(requested)) {
                return strategy;
            }
        }

        return strategies.stream()
                .filter(strategy -> strategy.key().equals(DEFAULT_STRATEGY))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "No cast strategy registered for key '" + DEFAULT_STRATEGY + "'"));
    }
}
