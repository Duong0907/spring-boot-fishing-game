package com.duong.fishing.cast;

import com.duong.fishing.bait.Bait;
import com.duong.fishing.cast.type.CastResult;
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
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "cast_attempts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CastAttempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_cast_attempts_user"))
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 6)
    private CastResult result;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bait_id",
            foreignKey = @ForeignKey(name = "fk_cast_attempts_bait"))
    private Bait bait;

    @Column(name = "created_at", nullable = false)
    @CreationTimestamp
    private Instant createdAt;
}
