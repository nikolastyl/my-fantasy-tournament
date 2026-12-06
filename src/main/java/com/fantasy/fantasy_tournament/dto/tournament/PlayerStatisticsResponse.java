package com.fantasy.fantasy_tournament.dto.tournament;

import java.math.BigDecimal;

public record PlayerStatisticsResponse(

        Long playerId,

        Long matchId,

        Integer goals,

        Integer assists,

        Integer saves,

        Integer yellowCards,

        Integer redCards,

        Integer ownGoals,

        BigDecimal fantasyPoints

) {
}