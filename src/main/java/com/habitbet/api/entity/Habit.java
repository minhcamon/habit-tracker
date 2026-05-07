package com.habitbet.api.entity;

import com.habitbet.api.entity.enums.HabitStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "habits")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE habits SET is_deleted = true WHERE id = ?")
@SQLRestriction("is_deleted = false")
public class Habit extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String name;

    @Column(name = "target_metric", nullable = false)
    private String targetMetric;

    @Column(name = "why_layer", nullable = false, columnDefinition = "TEXT")
    private String whyLayer;

    @Column(name = "is_bet_mode", nullable = false)
    @Builder.Default
    private boolean betMode = false;

    @Column(name = "wager_amount", nullable = false)
    @Builder.Default
    private Integer wagerAmount = 0;

    @Column(name = "current_streak", nullable = false)
    @Builder.Default
    private Integer currentStreak = 0;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private HabitStatus status = HabitStatus.ACTIVE;

    @OneToMany(mappedBy = "habit", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<HabitLog> logs = new ArrayList<>();
}
