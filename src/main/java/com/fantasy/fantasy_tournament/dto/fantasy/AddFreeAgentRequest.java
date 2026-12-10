package com.fantasy.fantasy_tournament.dto.fantasy;

/*
 * Request used when a manager
 * acquires a free agent and
 * drops an existing roster player.
 */
public record AddFreeAgentRequest(

        Long freeAgentId,

        Long playerToDropId

) {
}