package com.fantasy.fantasy_tournament.service.tournament;

import com.fantasy.fantasy_tournament.domain.tournament.Match;
import com.fantasy.fantasy_tournament.dto.tournament.MatchResponse;

import java.util.List;
import java.util.Optional;

public interface MatchService {

    /*
     * Returns all match entities.
     */
    List<Match> findAll();

    /*
     * Returns match entity by id.
     */
    Optional<Match> findById(
            Long id
    );

    /*
     * Persists a match.
     */
    Match save(
            Match match
    );

    /*
     * Returns match DTO by id.
     */
    MatchResponse getMatch(
            Long id
    );

    /*
     * Returns all matches as DTOs.
     */
    List<MatchResponse> getMatches();
}