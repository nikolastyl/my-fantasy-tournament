package com.fantasy.fantasy_tournament.dto.fantasy;

import java.math.BigDecimal;
import java.util.List;

public record FantasyTeamResponse(

        Long id,

        String name,

        BigDecimal totalPoints,

        List<Long> playerIds

) {
}