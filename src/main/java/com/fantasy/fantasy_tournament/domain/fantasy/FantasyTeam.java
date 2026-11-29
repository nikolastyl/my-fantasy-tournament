package com.fantasy.fantasy_tournament.domain.fantasy;

import com.fantasy.fantasy_tournament.domain.season.Season;
import com.fantasy.fantasy_tournament.domain.shared.BaseEntity;
import com.fantasy.fantasy_tournament.domain.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "fantasy_teams")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FantasyTeam extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
     * Fantasy team display name.
     */
    @Column(nullable = false)
    private String name;

    /*
     * Fantasy team logo.
     */
    @Column
    private String logo;

    /*
     * Running season total.
     */
    @Builder.Default
    @Column(
        name = "total_points",
        nullable = false
    )
private BigDecimal totalPoints =
        BigDecimal.ZERO;

    /*
     * Fantasy team belongs
     * to one season.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "season_id",
            nullable = false
    )
    private Season season;

    /*
     * One manager owns
     * one fantasy team.
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "manager_id",
            nullable = false
    )
    private User manager;
}