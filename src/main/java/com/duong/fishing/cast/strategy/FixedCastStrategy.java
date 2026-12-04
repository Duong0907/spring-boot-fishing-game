package com.duong.fishing.cast.strategy;

import com.duong.fishing.cast.type.CastOutcome;
import com.duong.fishing.cast.type.CastResult;
import com.duong.fishing.setting.Setting;
import com.duong.fishing.setting.SettingRepository;
import com.duong.fishing.species.FishSpecies;
import com.duong.fishing.species.FishSpeciesRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;

/**
 * Deterministic strategy driven by settings. Useful for tutorials, events or tests.
 *
 * <p>Settings:
 * <ul>
 *   <li>{@code cast_fixed_result} - {@code CAUGHT} (default) or {@code MISS}</li>
 *   <li>{@code cast_fixed_species_id} - fish species id; empty falls back to the first active species</li>
 *   <li>{@code cast_fixed_weight} - weight; empty falls back to the species' minimum weight</li>
 * </ul>
 */
@Component
@AllArgsConstructor
public class FixedCastStrategy implements CastStrategy {

    public static final String KEY = "fixed";

    static final String RESULT_SETTING = "cast_fixed_result";
    static final String SPECIES_ID_SETTING = "cast_fixed_species_id";
    static final String WEIGHT_SETTING = "cast_fixed_weight";

    private static final String DEFAULT_RESULT = CastResult.CAUGHT.name();

    private final SettingRepository settingRepository;
    private final FishSpeciesRepository fishSpeciesRepository;

    @Override
    public String key() {
        return KEY;
    }

    @Override
    public CastOutcome roll(int missReductionPercent) {
        String result = read(RESULT_SETTING, DEFAULT_RESULT);
        if (CastResult.MISS.name().equalsIgnoreCase(result)) {
            return new CastOutcome.Miss();
        }

        FishSpecies species = resolveSpecies();
        if (species == null) {
            return new CastOutcome.Miss();
        }

        return new CastOutcome.Caught(species, resolveWeight(species));
    }

    private FishSpecies resolveSpecies() {
        return readOptional(SPECIES_ID_SETTING)
                .flatMap(FixedCastStrategy::parseLong)
                .flatMap(fishSpeciesRepository::findById)
                .filter(FishSpecies::isActive)
                .or(() -> fishSpeciesRepository.findAllByActiveTrueOrderByIdAsc().stream().findFirst())
                .orElse(null);
    }

    private BigDecimal resolveWeight(FishSpecies species) {
        return readOptional(WEIGHT_SETTING)
                .flatMap(FixedCastStrategy::parseDecimal)
                .map(weight -> weight.min(species.getMaxWeight()).max(species.getMinWeight()))
                .orElse(species.getMinWeight());
    }

    private String read(String key, String defaultValue) {
        return readOptional(key).orElse(defaultValue);
    }

    private Optional<String> readOptional(String key) {
        return settingRepository.findById(key)
                .map(Setting::getValue)
                .map(String::trim)
                .filter(value -> !value.isEmpty());
    }

    private static Optional<Long> parseLong(String value) {
        try {
            return Optional.of(Long.parseLong(value.trim()));
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }

    private static Optional<BigDecimal> parseDecimal(String value) {
        try {
            return Optional.of(new BigDecimal(value.trim()));
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }
}
