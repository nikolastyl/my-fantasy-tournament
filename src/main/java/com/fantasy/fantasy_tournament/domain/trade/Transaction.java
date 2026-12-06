package com.fantasy.fantasy_tournament.domain.trade;

import com.fantasy.fantasy_tournament.domain.fantasy.FantasyTeam;
import com.fantasy.fantasy_tournament.domain.shared.BaseEntity;
import com.fantasy.fantasy_tournament.domain.tournament.Player;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
     * Team performing transaction.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "fantasy_team_id",
            nullable = false
    )
    private FantasyTeam fantasyTeam;

    /*
     * Player involved.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "player_id",
            nullable = false
    )
    private Player player;

    @Enumerated(EnumType.STRING)
    @Column(
            name = "transaction_type",
            nullable = false
    )
    private TransactionType type;
}