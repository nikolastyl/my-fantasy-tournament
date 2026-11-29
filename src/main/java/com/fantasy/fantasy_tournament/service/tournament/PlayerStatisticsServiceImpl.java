package com.fantasy.fantasy_tournament.service.tournament;

import com.fantasy.fantasy_tournament.domain.tournament.PlayerStatistics;
import com.fantasy.fantasy_tournament.repository.PlayerStatisticsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/*
 * Player statistics business operations.
 *
 * Future responsibilities:
 * - Statistics generation
 * - Fantasy points calculation
 * - Statistics corrections
 */
@Service
@RequiredArgsConstructor
public class PlayerStatisticsServiceImpl
        implements PlayerStatisticsService {

    private final PlayerStatisticsRepository
             playerStatisticsRepository;

   @Override
    public List<PlayerStatistics> findAll() {
        return playerStatisticsRepository.findAll();
    }

    @Override
    public Optional<PlayerStatistics> findById(Long id) {
        return playerStatisticsRepository.findById(id);
    }

    @Override
    public PlayerStatistics save(
            PlayerStatistics statistics
    )  {        return playerStatisticsRepository.save(
                statistics
        );
    }
}