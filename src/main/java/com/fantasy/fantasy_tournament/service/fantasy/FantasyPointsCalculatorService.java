package com.fantasy.fantasy_tournament.service.fantasy;

import java.math.BigDecimal;

import com.fantasy.fantasy_tournament.domain.tournament.PlayerStatistics;

public interface FantasyPointsCalculatorService {

    BigDecimal calculate(PlayerStatistics statistics);

}