package com.duong.fishing.shop.dto;

import com.duong.fishing.shop.CatchRecord;
import com.duong.fishing.species.FishSpecies;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record BasketResponse(List<Item> items, int basketCount, int basketLimit) {
    public static BasketResponse from(List<CatchRecord> catchRecords, int basketCount, int basketLimit) {
        return new BasketResponse(catchRecords.stream().map(Item::from).toList(), basketCount, basketLimit);
    }

    public record Item(
        Long id,
        Long speciesId,
        String speciesName,
        String tierName,
        BigDecimal weight,
        Instant caughtAt
    ) {
        public static Item from(CatchRecord item) {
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
