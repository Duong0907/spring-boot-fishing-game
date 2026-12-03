package com.duong.fishing.shop;

import com.duong.fishing.cast.CastAttempt;
import com.duong.fishing.species.FishSpecies;
import com.duong.fishing.user.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "basket_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BasketItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_basket_items_user"))
    private User user;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cast_attempt_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_basket_items_cast_attempt"))
    private CastAttempt castAttempt;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "species_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_basket_items_species"))
    private FishSpecies species;

    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal weight;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private BasketItemStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sale_id",
            foreignKey = @ForeignKey(name = "fk_basket_items_sale"))
    private Sale sale;

    @Column(name = "sale_price")
    private Long salePrice;

    @Column(name = "caught_at", nullable = false)
    @CreationTimestamp
    private Instant caughtAt;
}
