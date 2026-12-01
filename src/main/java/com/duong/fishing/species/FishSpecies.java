package com.duong.fishing.species;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "fish_species")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FishSpecies {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 60)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tier_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_fish_species_tier"))
    private Tier tier;

    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal minWeight;

    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal maxWeight;

    @Column(nullable = false)
    private int basePrice;

    @Column(nullable = false)
    private boolean active;
}
