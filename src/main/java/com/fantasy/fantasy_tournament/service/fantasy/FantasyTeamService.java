package com.fantasy.fantasy_tournament.service.fantasy;

import com.fantasy.fantasy_tournament.dto.fantasy.FantasyStandingResponse;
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
}