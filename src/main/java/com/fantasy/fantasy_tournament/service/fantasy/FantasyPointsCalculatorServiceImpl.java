package com.fantasy.fantasy_tournament.service.fantasy;

import com.fantasy.fantasy_tournament.domain.tournament.PlayerStatistics;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/*
 * Centralized fantasy scoring rules.
 *
 * Every fantasy point calculation
 * must go through this service.
 */
@Service
public class FantasyPointsCalculatorServiceImpl
        implements FantasyPointsCalculatorService {

    private static final BigDecimal GOAL_POINTS =
            BigDecimal.valueOf(2);

    private static final BigDecimal ASSIST_POINTS =
            BigDecimal.valueOf(2);

    private static final BigDecimal SAVE_POINTS =
            BigDecimal.valueOf(1);

    private static final BigDecimal YELLOW_CARD_POINTS =
            BigDecimal.valueOf(-2);

    private static final BigDecimal RED_CARD_POINTS =
            BigDecimal.valueOf(-5);

    private static final BigDecimal OWN_GOAL_POINTS =
            BigDecimal.valueOf(-2);

    @Override
    public BigDecimal calculate(
            PlayerStatistics stats
    ) {

        BigDecimal points =
                BigDecimal.ZERO;

        points = points.add(
                GOAL_POINTS.multiply(
                        BigDecimal.valueOf(
                                stats.getGoals()
                        )
                )
        );

        points = points.add(
                ASSIST_POINTS.multiply(
                        BigDecimal.valueOf(
                                stats.getAssists()
                        )
                )
        );

        points = points.add(
                SAVE_POINTS.multiply(
                        BigDecimal.valueOf(
                                stats.getSaves()
                        )
                )
        );

        points = points.add(
                YELLOW_CARD_POINTS.multiply(
                        BigDecimal.valueOf(
                                stats.getYellowCards()
                        )
                )
        );

        points = points.add(
                RED_CARD_POINTS.multiply(
                        BigDecimal.valueOf(
                                stats.getRedCards()
                        )
                )
        );

        points = points.add(
                OWN_GOAL_POINTS.multiply(
                        BigDecimal.valueOf(
                                stats.getOwnGoals()
                        )
                )
        );

        return points;
    }
}