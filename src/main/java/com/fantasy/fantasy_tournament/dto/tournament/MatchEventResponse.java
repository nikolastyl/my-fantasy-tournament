package com.fantasy.fantasy_tournament.dto.tournament;

public record MatchEventResponse(

        Long id,

        Long matchId,

        Long playerId,

        Long teamId,

        String eventType

) {
}