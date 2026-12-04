package com.duong.fishing.cast.strategy;

import com.duong.fishing.cast.type.CastOutcome;
import com.duong.fishing.setting.Setting;
import com.duong.fishing.setting.SettingRepository;
import com.duong.fishing.species.FishSpecies;
import com.duong.fishing.species.FishSpeciesRepository;
import com.duong.fishing.species.Tier;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.random.RandomGenerator;

@Component
@AllArgsConstructor
public class WeightedRandomCastStrategy implements CastStrategy {

    public static final String KEY = "weighted_random";

    static final String MISS_WEIGHT_SETTING = "miss_weight";
    private static final int DEFAULT_MISS_PERCENTAGE = 20;

    private final FishSpeciesRepository fishSpeciesRepository;
    private final SettingRepository settingRepository;
    private final RandomGenerator random;

    @Override
    public String key() {
        return KEY;
    }

    /**
     * Rolls a cast. MISS and every tier share one weighted pool:
     * MISS has its own weight and tier weights stay relative to each other.
     * Note:
     * - Tiers without any active species are excluded from the pool.
     */
    @Override
    public CastOutcome roll(int missReductionPercent) {
        List<FishSpecies> activeSpecies = fishSpeciesRepository.findAllByActiveTrueOrderByIdAsc();
        if (activeSpecies.isEmpty()) {
            return new CastOutcome.Miss();
        }

        Map<Long, Tier> tiersById = new LinkedHashMap<>();
        Map<Long, List<FishSpecies>> speciesByTierId = new LinkedHashMap<>();
        for (FishSpecies species : activeSpecies) {
            Tier tier = species.getTier();
            tiersById.putIfAbsent(tier.getId(), tier);
            speciesByTierId.computeIfAbsent(tier.getId(), id -> new ArrayList<>()).add(species);
        }
        List<Tier> tiers = new ArrayList<>(tiersById.values());

        long tiersTotalWeight = tiers.stream()
                .mapToLong(Tier::getWeight)
                .sum();
        if (tiersTotalWeight <= 0) {
            return new CastOutcome.Miss();
        }

        int missPercentage = readMissPercentage();
        int resolvedMissPercentage = missPercentage - missReductionPercent;
        if (resolvedMissPercentage >= 100) {
            return new CastOutcome.Miss();
        }

        long missWeight = Math.round(tiersTotalWeight * (double) resolvedMissPercentage / (100 - resolvedMissPercentage));
        long totalWeight = tiersTotalWeight + missWeight;

        long tierRollResult = random.nextLong(totalWeight);
        if (tierRollResult < missWeight) {
            return new CastOutcome.Miss();
        }

        long rollCursor = missWeight;
        for (Tier tier : tiers) {
            rollCursor += tier.getWeight();
            if (tierRollResult < rollCursor) {
                // Got a tier
                List<FishSpecies> candidates = speciesByTierId.get(tier.getId());
                if (candidates == null || candidates.isEmpty()) {
                    return new CastOutcome.Miss();
                }

                // Got a fish species
                FishSpecies species = candidates.get(random.nextInt(candidates.size()));

                return new CastOutcome.Caught(species, randomWeight(species.getMinWeight(), species.getMaxWeight()));
            }
        }

        // Guards against invalid data (for example a non-positive tier weight).
        return new CastOutcome.Miss();
    }

    private int readMissPercentage() {
        return settingRepository.findById(MISS_WEIGHT_SETTING)
                .map(Setting::getValue)
                .map(WeightedRandomCastStrategy::parseMissPercentage)
                .filter(p -> p >= 0 && p <= 100)
                .orElse(DEFAULT_MISS_PERCENTAGE);
    }

    private static int parseMissPercentage(String value) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return DEFAULT_MISS_PERCENTAGE;
        }
    }

    private BigDecimal randomWeight(BigDecimal minWeight, BigDecimal maxWeight) {
        BigDecimal span = maxWeight.subtract(minWeight);
        BigDecimal weight = minWeight
                .add(span.multiply(BigDecimal.valueOf(random.nextDouble())))
                .setScale(2, RoundingMode.HALF_UP);

        return weight.min(maxWeight).max(minWeight);
    }
}
