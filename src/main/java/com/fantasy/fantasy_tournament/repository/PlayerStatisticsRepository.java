package com.fantasy.fantasy_tournament.repository;

import com.fantasy.fantasy_tournament.domain.tournament.PlayerStatistics;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PlayerStatisticsRepository
        extends JpaRepository<PlayerStatistics, Long> {

    Optional<PlayerStatistics>
    findByPlayerIdAndMatchId(
            Long playerId,
            Long matchId
    );

    /*
     * Returns all statistics records
     * for a specific player.
     */
    List<PlayerStatistics> findByPlayerId(
            Long playerId
    );

    /*
     * Deletes all statistics
     * generated for a match.
     */
    void deleteByMatch_Id(
            Long matchId
    );
}