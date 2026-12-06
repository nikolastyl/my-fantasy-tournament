package com.fantasy.fantasy_tournament.dto.trade;

import java.time.LocalDateTime;

public record TradeResponse(

        Long id,

        Long proposingTeamId,

        Long receivingTeamId,

        Long offeredPlayerId,

        Long requestedPlayerId,

        String status,

        LocalDateTime proposedAt,

        LocalDateTime respondedAt

) {
}