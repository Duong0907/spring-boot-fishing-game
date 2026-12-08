package com.duong.fishing.cast.dto;

import com.duong.fishing.cast.type.CastResult;
import com.duong.fishing.species.FishSpecies;
import com.duong.fishing.species.Tier;
import java.math.BigDecimal;

public record CastResponse(CastResult result, Fish fish, boolean addedToBasket) {
    public static CastResponse miss() {
        return new CastResponse(CastResult.MISS, null, false);
    }

    public static CastResponse caught(FishSpecies species, BigDecimal weight, boolean addedToBasket) {
        Tier tier = species.getTier();
        return new CastResponse(
            CastResult.CAUGHT,
            new Fish(
                species.getId(),
                species.getName(),
                weight,
                species.getBasePrice(),
                new TierInfo(tier.getId(), tier.getCode(), tier.getName(), tier.getPriceMultiplier())
            ),
            addedToBasket
        );
    }

    public record Fish(Long id, String name, BigDecimal weight, int basePrice, TierInfo tier) {}

    public record TierInfo(Long id, String code, String name, BigDecimal priceMultiplier) {}
}
