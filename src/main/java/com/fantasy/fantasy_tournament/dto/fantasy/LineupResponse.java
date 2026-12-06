package com.fantasy.fantasy_tournament.dto.fantasy;

import java.util.List;

public record LineupResponse(

        Long lineupId,

        Long fantasyTeamId,

        Long roundId,

        Boolean locked,

        List<Long> playerIds

) {
}