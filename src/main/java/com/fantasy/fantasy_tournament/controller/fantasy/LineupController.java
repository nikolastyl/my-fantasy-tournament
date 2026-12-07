package com.fantasy.fantasy_tournament.controller.fantasy;

import com.fantasy.fantasy_tournament.domain.fantasy.Lineup;
import com.fantasy.fantasy_tournament.service.fantasy.LineupService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/api/lineups")
@RequiredArgsConstructor
public class LineupController {

    private final LineupService lineupService;

    @PreAuthorize(
        "hasRole('MANAGER')")
    @PostMapping
    public ResponseEntity<Lineup> saveLineup(
            @RequestBody Lineup lineup
    ) {

        Lineup savedLineup =
                lineupService.save(
                        lineup
                );

        return ResponseEntity.ok(
                savedLineup
        );
    }
}