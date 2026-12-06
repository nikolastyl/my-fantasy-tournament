
package com.fantasy.fantasy_tournament.dto.trade;

import lombok.Data;

@Data
public class CreateTradeRequest {

    private Long proposingTeamId;

    private Long receivingTeamId;

    private Long offeredPlayerId;

    private Long requestedPlayerId;

}