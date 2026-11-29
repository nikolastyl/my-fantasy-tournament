package com.fantasy.fantasy_tournament.domain.tournament;

import com.fantasy.fantasy_tournament.domain.shared.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "match_events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MatchEvent extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
     * Match where the event occurred.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "match_id",
            nullable = false
    )
    private Match match;

    /*
     * Team associated with the event.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "team_id",
            nullable = false
    )
    private Team team;

    /*
     * Player associated with the event.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "player_id",
            nullable = false
    )
    private Player player;

    /*
     * Type of football event.
     */
    @Enumerated(EnumType.STRING)
    @Column(
            name = "event_type",
            nullable = false
    )
    private EventType eventType;
}