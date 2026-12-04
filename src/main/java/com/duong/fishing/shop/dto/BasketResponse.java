package com.duong.fishing.shop.dto;

import com.duong.fishing.shop.BasketItem;
import com.duong.fishing.species.FishSpecies;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record BasketResponse(List<Item> items) {
    public static BasketResponse from(List<BasketItem> basketItems) {
        return new BasketResponse(basketItems.stream().map(Item::from).toList());
    }

    public record Item(
        Long id,
        Long speciesId,
        String speciesName,
        String tierName,
        BigDecimal weight,
        Instant caughtAt
    ) {
        public static Item from(BasketItem item) {
            FishSpecies species = item.getSpecies();

            return new Item(
                item.getId(),
                species.getId(),
                species.getName(),
                species.getTier().getName(),
                item.getWeight(),
                item.getCaughtAt()
            );
        }
    }
}
