package com.fantasy.fantasy_tournament.domain.fantasy;

import com.fantasy.fantasy_tournament.domain.shared.BaseEntity;
import com.fantasy.fantasy_tournament.domain.tournament.Player;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "fantasy_team_players")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FantasyTeamPlayer extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
     * Fantasy team owner.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "fantasy_team_id",
            nullable = false
    )
    private FantasyTeam fantasyTeam;

    /*
     * Real player.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "player_id",
            nullable = false
    )
    private Player player;

    /*
     * Date when player joined
     * the fantasy team.
     */
    @Column(
        name = "joined_at",
        nullable = false
    )   
    private LocalDateTime joinedAt;
    /*
     * Null means:
     * player still belongs to team.
     */
    @Column(name = "left_at")
    private LocalDateTime leftAt;
}