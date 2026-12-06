package com.fantasy.fantasy_tournament.dto.fantasy;

public record LineupPlayerRequest(

        Long playerId,

        String role,

        Boolean captain

) {
}