package com.fantasy.fantasy_tournament.dto.tournament;

public record MatchResponse(

        Long id,

        Long roundId,

        Long homeTeamId,

        Long awayTeamId,

        Integer homeScore,

        Integer awayScore,

        String status

) {
}