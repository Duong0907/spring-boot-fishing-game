package com.duong.fishing.cast.strategy.cast;

import com.duong.fishing.cast.type.CastOutcome;
import com.duong.fishing.cast.type.CastResult;
import com.duong.fishing.setting.Setting;
import com.duong.fishing.setting.SettingRepository;
import com.duong.fishing.shared.util.NumberParser;
import com.duong.fishing.species.FishSpecies;
import com.duong.fishing.species.FishSpeciesRepository;
import java.math.BigDecimal;
import java.util.Optional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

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
        String result = readOptional(RESULT_SETTING).orElse(DEFAULT_RESULT);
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
            .flatMap(NumberParser::parseLong)
            .flatMap(fishSpeciesRepository::findById)
            .filter(FishSpecies::isActive)
            .or(() -> fishSpeciesRepository.findAllByActiveTrueOrderByIdAsc().stream().findFirst())
            .orElse(null);
    }

    private BigDecimal resolveWeight(FishSpecies species) {
        return readOptional(WEIGHT_SETTING)
            .flatMap(NumberParser::parseDecimal)
            .map(weight -> weight.min(species.getMaxWeight()).max(species.getMinWeight()))
            .orElse(species.getMinWeight());
    }

    private Optional<String> readOptional(String key) {
        return settingRepository
            .findById(key)
            .map(Setting::getValue)
            .map(String::trim)
            .filter(value -> !value.isEmpty());
    }
}
