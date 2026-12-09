package com.fantasy.fantasy_tournament.dto.tournament;

/*
 * Player market view used by
 * the Trade Center screen.
 *
 * Includes ownership information
 * required for:
 * - Free agent acquisition
 * - Trade proposals
 * - Roster management
 */
public record PlayerMarketResponse(

        Long playerId,

        String firstName,

        String lastName,

        Integer age,

        String photo,

        boolean freeAgent,

        Long fantasyTeamId,

        String fantasyTeamName

) {
}