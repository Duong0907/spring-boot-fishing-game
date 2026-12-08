package com.duong.fishing.history.dto;

import com.duong.fishing.shop.CatchRecord;
import com.duong.fishing.shop.CatchRecordStatus;
import com.duong.fishing.species.FishSpecies;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record HistoryResponse(List<Item> items) {
    public static HistoryResponse from(List<CatchRecord> items) {
        return new HistoryResponse(items.stream().map(Item::from).toList());
    }

    public record Item(
        Long id,
        Long speciesId,
        String speciesName,
        String tierName,
        BigDecimal weight,
        Instant caughtAt,
        CatchRecordStatus status
    ) {
        public static Item from(CatchRecord item) {
            FishSpecies species = item.getSpecies();

            return new Item(
                item.getId(),
                species.getId(),
                species.getName(),
                species.getTier().getName(),
                item.getWeight(),
                item.getCaughtAt(),
                item.getStatus()
            );
        }
    }
}
