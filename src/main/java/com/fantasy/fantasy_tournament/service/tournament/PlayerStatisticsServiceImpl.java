package com.fantasy.fantasy_tournament.service.tournament;

import com.fantasy.fantasy_tournament.domain.tournament.PlayerStatistics;
import com.fantasy.fantasy_tournament.dto.tournament.PlayerStatisticsResponse;
import com.fantasy.fantasy_tournament.repository.PlayerStatisticsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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
    public Optional<PlayerStatistics> findById(
            Long id
    ) {

        return playerStatisticsRepository.findById(id);
    }

    @Override
    public PlayerStatistics save(
            PlayerStatistics statistics
    ) {

        return playerStatisticsRepository.save(
                statistics
        );
    }

    @Override
    public List<PlayerStatisticsResponse> getPlayerStatistics(
            Long playerId
    ) {

        return playerStatisticsRepository
                .findByPlayerId(playerId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    /*
     * Maps PlayerStatistics entity
     * to API response DTO.
     */
    private PlayerStatisticsResponse toResponse(
            PlayerStatistics statistics
    ) {

        return new PlayerStatisticsResponse(

                statistics.getPlayer()
                        .getId(),

                statistics.getMatch()
                        .getId(),

                statistics.getGoals(),

                statistics.getAssists(),

                statistics.getSaves(),

                statistics.getYellowCards(),

                statistics.getRedCards(),

                statistics.getOwnGoals(),

                statistics.getFantasyPoints()
        );
    }
}