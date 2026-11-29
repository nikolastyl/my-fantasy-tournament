package com.fantasy.fantasy_tournament.domain.fantasy;

import com.fantasy.fantasy_tournament.domain.shared.BaseEntity;
import com.fantasy.fantasy_tournament.domain.tournament.Player;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "lineup_players")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LineupPlayer extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
     * Parent lineup.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "lineup_id",
            nullable = false
    )
    private Lineup lineup;

    /*
     * Selected player.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "player_id",
            nullable = false
    )
    private Player player;

    /*
     * Starter or bench.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LineupRole role;

    /*
     * Indicates captain selection.
     */
    @Column(name = "is_captain")
    @Builder.Default
    private Boolean captain=false;
}