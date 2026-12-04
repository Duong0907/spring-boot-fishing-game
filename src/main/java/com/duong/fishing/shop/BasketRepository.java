package com.duong.fishing.shop;

import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BasketRepository extends JpaRepository<BasketItem, Long> {
    @EntityGraph(attributePaths = { "species", "species.tier" })
    List<BasketItem> findByUserIdAndStatusOrderByCaughtAtDesc(Long userId, BasketItemStatus status);
}
