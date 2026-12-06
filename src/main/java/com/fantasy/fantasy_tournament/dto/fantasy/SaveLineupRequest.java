package com.fantasy.fantasy_tournament.dto.fantasy;

import java.util.List;

public record SaveLineupRequest(

        Long fantasyTeamId,

        Long roundId,

        List<LineupPlayerRequest> players

) {
}