package com.fantasy.fantasy_tournament.service.tournament;

import com.fantasy.fantasy_tournament.domain.tournament.PlayerStatistics;

import java.util.List;
import java.util.Optional;

public interface PlayerStatisticsService {

    List<PlayerStatistics> findAll();

    Optional<PlayerStatistics> findById(Long id);

    PlayerStatistics save(PlayerStatistics statistics);

}