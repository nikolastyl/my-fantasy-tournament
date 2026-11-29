package com.fantasy.fantasy_tournament.controller.tournament;

import com.fantasy.fantasy_tournament.service.tournament.MatchFinalizationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/matches")
@RequiredArgsConstructor
public class MatchController {

    private final MatchFinalizationService
            matchFinalizationService;

    /*
     * Finalizes a match and generates
     * statistics and fantasy points.
     */
    @PostMapping("/{matchId}/finalize")
    public ResponseEntity<String> finalizeMatch(
            @PathVariable Long matchId
    ) {

        matchFinalizationService
                .finalizeMatch(matchId);

        return ResponseEntity.ok(
                "Match finalized successfully."
        );
    }
}