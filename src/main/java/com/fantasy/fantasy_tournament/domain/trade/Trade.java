package com.fantasy.fantasy_tournament.domain.trade;

import com.fantasy.fantasy_tournament.domain.fantasy.FantasyTeam;
import com.fantasy.fantasy_tournament.domain.shared.BaseEntity;
import com.fantasy.fantasy_tournament.domain.tournament.Player;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "trades")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Trade extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
     * Team initiating trade.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "proposing_team_id",
            nullable = false
    )
    private FantasyTeam proposingTeam;

    /*
     * Team receiving trade.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "receiving_team_id",
            nullable = false
    )
    private FantasyTeam receivingTeam;

    /*
     * Player offered in trade.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "offered_player_id",
            nullable = false
    )
    private Player offeredPlayer;

    /*
     * Player requested in trade.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "requested_player_id",
            nullable = false
    )
    private Player requestedPlayer;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TradeStatus status =
        TradeStatus.PENDING;

    @Column(name = "proposed_at")
    private LocalDateTime proposedAt;

    @Column(name = "responded_at")
    private LocalDateTime respondedAt;
}