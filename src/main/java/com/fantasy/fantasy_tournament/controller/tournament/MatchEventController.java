package com.fantasy.fantasy_tournament.controller.tournament;

import com.fantasy.fantasy_tournament.dto.tournament.CreateMatchEventRequest;
import com.fantasy.fantasy_tournament.dto.tournament.MatchEventResponse;
import com.fantasy.fantasy_tournament.service.tournament.MatchEventService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

@RestController
@RequestMapping("/api/matches")
@RequiredArgsConstructor
public class MatchEventController {

    private final MatchEventService
            matchEventService;

    /*
     * Creates a match event.
     */
    @PreAuthorize(
    "hasRole('SCOREKEEPER')")
    @PostMapping("/{matchId}/events")
    public ResponseEntity<MatchEventResponse> createEvent(
            @PathVariable("matchId") Long matchId,
            @RequestBody CreateMatchEventRequest request
    ) {

        MatchEventResponse response =
                matchEventService.createEvent(
                        matchId,
                        request
                );

        return ResponseEntity.ok(
                response
        );
    }

    /*
     * Returns all events for a match.
     */
    @GetMapping("/{matchId}/events")
    public ResponseEntity<List<MatchEventResponse>> getEvents(
            @PathVariable("matchId") Long matchId
    ) {

        return ResponseEntity.ok(
                matchEventService.getMatchEvents(
                        matchId
                )
        );
    }
}
