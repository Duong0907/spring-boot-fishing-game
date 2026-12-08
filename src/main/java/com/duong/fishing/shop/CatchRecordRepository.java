package com.duong.fishing.shop;

import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CatchRecordRepository extends JpaRepository<CatchRecord, Long> {
    @EntityGraph(attributePaths = { "species", "species.tier" })
    List<CatchRecord> findByUserIdAndStatusOrderByCaughtAtDesc(Long userId, CatchRecordStatus status);

    @EntityGraph(attributePaths = { "species", "species.tier" })
    List<CatchRecord> findByUserIdOrderByCaughtAtDesc(Long userId);
}
