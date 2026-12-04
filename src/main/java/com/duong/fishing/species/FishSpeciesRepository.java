package com.duong.fishing.species;

import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FishSpeciesRepository extends JpaRepository<FishSpecies, Long> {
    @EntityGraph(attributePaths = "tier")
    List<FishSpecies> findAllByActiveTrueOrderByIdAsc();
}
