package com.fantasy.fantasy_tournament.service.tournament;

import com.fantasy.fantasy_tournament.domain.tournament.MatchEvent;
import com.fantasy.fantasy_tournament.dto.tournament.CreateMatchEventRequest;
import com.fantasy.fantasy_tournament.dto.tournament.MatchEventResponse;

import java.util.List;
import java.util.Optional;

public interface MatchEventService {

    /*
     * Existing methods.
     */
    List<MatchEvent> findAll();

    Optional<MatchEvent> findById(
            Long id
    );

    MatchEvent save(
            MatchEvent event
    );

    /*
     * Creates a match event.
     */
    MatchEventResponse createEvent(
            Long matchId,
            CreateMatchEventRequest request
    );

    /*
     * Returns all events for a match.
     */
    List<MatchEventResponse> getMatchEvents(
            Long matchId
    );
}
