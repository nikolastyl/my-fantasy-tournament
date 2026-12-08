package com.fantasy.fantasy_tournament.dto.tournament;

public record MatchResponse(

        Long id,

        Long roundId,

        Long homeTeamId,

        String homeTeamName,

        Long awayTeamId,

        String awayTeamName,

        Integer homeScore,

        Integer awayScore,

        String status

) {
}