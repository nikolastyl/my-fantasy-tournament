package com.fantasy.fantasy_tournament.service.fantasy;

import com.fantasy.fantasy_tournament.dto.fantasy.FantasyStandingResponse;
import com.fantasy.fantasy_tournament.dto.fantasy.FantasyTeamPlayerResponse;
import com.fantasy.fantasy_tournament.dto.fantasy.FantasyTeamResponse;

import java.util.List;

public interface FantasyTeamService {

    FantasyTeamResponse findById(
            Long id
    );

    List<FantasyTeamResponse> findAll();

    /*
     * Returns fantasy league standings.
     */
    List<FantasyStandingResponse> getStandings();

    /*
     * Returns the active roster
     * of a fantasy team.
     */
    List<FantasyTeamPlayerResponse>
    getPlayers(
            Long fantasyTeamId
    );

    /*
     * Acquires a free agent and
     * drops an existing roster player.
     */
    void addFreeAgent(

            Long fantasyTeamId,

            Long freeAgentId,

            Long playerToDropId
    );

    /*
     * Returns the fantasy team
     * owned by a manager.
     */
    FantasyTeamResponse findByManagerId(
            Long managerId
    );
}