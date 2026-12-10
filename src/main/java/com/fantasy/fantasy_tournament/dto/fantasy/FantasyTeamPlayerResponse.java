package com.fantasy.fantasy_tournament.dto.fantasy;

/*
 * Represents a player currently
 * owned by a fantasy team.
 *
 * Used by:
 * - My Team screen
 * - Trade Center
 * - Drop Player workflow
 */
public record FantasyTeamPlayerResponse(

        Long playerId,

        String firstName,

        String lastName,

        Integer age,

        String photo

) {
}