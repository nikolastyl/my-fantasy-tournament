package com.fantasy.fantasy_tournament.service.tournament;

import com.fantasy.fantasy_tournament.domain.tournament.*;
import com.fantasy.fantasy_tournament.repository.MatchEventRepository;
import com.fantasy.fantasy_tournament.repository.MatchRepository;
import com.fantasy.fantasy_tournament.repository.PlayerStatisticsRepository;
import com.fantasy.fantasy_tournament.service.fantasy.FantasyPointsCalculatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MatchFinalizationServiceImpl
        implements MatchFinalizationService {

    private final MatchRepository matchRepository;

    private final MatchEventRepository matchEventRepository;

    private final PlayerStatisticsRepository playerStatisticsRepository;

    private final FantasyPointsCalculatorService
            fantasyPointsCalculatorService;

    @Override
    @Transactional
    public void finalizeMatch(Long matchId) {

        Match match = matchRepository
                .findById(matchId)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Match not found"
                        )
                );

        /*
         * Load all recorded match events.
         */
        List<MatchEvent> events =
                matchEventRepository.findByMatchId(
                        matchId
                );

        /*
         * Remove old statistics.
         *
         * This supports recalculation after
         * administrative corrections.
         */
        playerStatisticsRepository
                .deleteByMatch_Id(matchId);

        Map<Long, PlayerStatistics> statisticsMap =
                new HashMap<>();

        for (MatchEvent event : events) {

            Long playerId =
                    event.getPlayer().getId();

            PlayerStatistics statistics =
                    statisticsMap.computeIfAbsent(
                            playerId,
                            id -> PlayerStatistics
                                    .builder()
                                    .player(event.getPlayer())
                                    .match(match)
                                    .build()
                    );

            switch (event.getEventType()) {

                case GOAL ->
                        statistics.setGoals(
                                statistics.getGoals() + 1
                        );

                case ASSIST ->
                        statistics.setAssists(
                                statistics.getAssists() + 1
                        );

                case SAVE ->
                        statistics.setSaves(
                                statistics.getSaves() + 1
                        );

                case YELLOW_CARD ->
                        statistics.setYellowCards(
                                statistics.getYellowCards() + 1
                        );

                case RED_CARD ->
                        statistics.setRedCards(
                                statistics.getRedCards() + 1
                        );

                case OWN_GOAL ->
                        statistics.setOwnGoals(
                                statistics.getOwnGoals() + 1
                        );
            }
        }

        /*
         * Calculate fantasy points
         * and persist statistics.
         */
        for (PlayerStatistics statistics
                : statisticsMap.values()) {

            BigDecimal fantasyPoints =
                    fantasyPointsCalculatorService
                            .calculate(statistics);

            statistics.setFantasyPoints(
                    fantasyPoints
            );

            playerStatisticsRepository
                    .save(statistics);
        }

        /*
         * Finalize match.
         */
        match.setStatus(
                MatchStatus.FINALIZED
        );

        match.setFinalized(true);

        matchRepository.save(match);
    }
}