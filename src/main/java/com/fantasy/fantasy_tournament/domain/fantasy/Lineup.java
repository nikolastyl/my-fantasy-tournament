package com.fantasy.fantasy_tournament.domain.fantasy;

import com.fantasy.fantasy_tournament.domain.shared.BaseEntity;
import com.fantasy.fantasy_tournament.domain.tournament.Round;
import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "lineups")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Lineup extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
     * Lineup owner.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "fantasy_team_id",
            nullable = false
    )
    private FantasyTeam fantasyTeam;

    /*
     * Round where lineup is used.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "round_id",
            nullable = false
    )
    private Round round;

    /*
     * Locked after round start.
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean locked = false;

        /*
    * Players selected
    * for this lineup.
    */
    @OneToMany(
        mappedBy = "lineup",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    @Builder.Default
    private List<LineupPlayer> players =
        new ArrayList<>();
}