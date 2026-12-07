package com.fantasy.fantasy_tournament.controller.tournament;

import com.fantasy.fantasy_tournament.dto.tournament.MatchResponse;
import com.fantasy.fantasy_tournament.service.tournament.MatchFinalizationService;
import com.fantasy.fantasy_tournament.service.tournament.MatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

@RestController
@RequestMapping("/api/matches")
@RequiredArgsConstructor
public class MatchController {

    private final MatchService
            matchService;

    private final MatchFinalizationService
            matchFinalizationService;

    /*
     * Returns a single match.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MatchResponse> getMatch(
            @PathVariable("id") Long id
    ) {

        return ResponseEntity.ok(
                matchService.getMatch(id)
        );
    }

    /*
     * Returns all matches.
     */
    @GetMapping
    public ResponseEntity<List<MatchResponse>> getMatches() {

        return ResponseEntity.ok(
                matchService.getMatches()
        );
    }

    /*
     * Finalizes a match and generates
     * statistics and fantasy points.
     */
    @PreAuthorize(
        "hasRole('SCOREKEEPER')")
    @PostMapping("/{matchId}/finalize")
    public ResponseEntity<String> finalizeMatch(
            @PathVariable("matchId") Long matchId
    ) {

        matchFinalizationService
                .finalizeMatch(matchId);

        return ResponseEntity.ok(
                "Match finalized successfully."
        );
    }
}