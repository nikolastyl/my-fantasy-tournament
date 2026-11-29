package com.fantasy.fantasy_tournament.repository;

import com.fantasy.fantasy_tournament.domain.tournament.PlayerStatistics;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PlayerStatisticsRepository
        extends JpaRepository<PlayerStatistics, Long> {

    Optional<PlayerStatistics>
    findByPlayerIdAndMatchId(
            Long playerId,
            Long matchId
    );

    void deleteByMatch_Id(
        Long matchId
    );
}