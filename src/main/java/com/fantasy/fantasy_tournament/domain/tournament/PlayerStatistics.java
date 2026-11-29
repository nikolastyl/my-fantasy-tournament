package com.fantasy.fantasy_tournament.domain.tournament;

import java.math.BigDecimal;

import com.fantasy.fantasy_tournament.domain.shared.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "player_statistics",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_player_match",
                        columnNames = {
                                "player_id",
                                "match_id"
                        }
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlayerStatistics extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
     * Player statistics owner.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "player_id",
            nullable = false
    )
    private Player player;

    /*
     * Match where statistics were generated.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "match_id",
            nullable = false
    )
    private Match match;

    @Builder.Default
    private Integer goals=0;

    @Builder.Default
    private Integer assists=0;

    @Builder.Default
    private Integer saves=0;

    @Column(name = "yellow_cards")
    @Builder.Default
    private Integer yellowCards=0;

    @Column(name = "red_cards")
    @Builder.Default
    private Integer redCards=0;

    @Column(name = "own_goals")
    @Builder.Default
    private Integer ownGoals=0;

    @Column(name = "fantasy_points")
    @Builder.Default
    private BigDecimal fantasyPoints = BigDecimal.ZERO;
}