package com.fantasy.fantasy_tournament.dto.fantasy;

import java.math.BigDecimal;

public record FantasyStandingResponse(

        Integer rank,

        Long fantasyTeamId,

        String teamName,

        BigDecimal totalPoints

) {
}