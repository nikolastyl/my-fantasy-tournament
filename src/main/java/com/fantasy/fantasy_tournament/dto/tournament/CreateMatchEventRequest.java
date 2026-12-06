package com.fantasy.fantasy_tournament.dto.tournament;

public record CreateMatchEventRequest(

        Long playerId,

        Long teamId,

        String eventType

) {
}