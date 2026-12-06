package com.fantasy.fantasy_tournament.controller.fantasy;

import com.fantasy.fantasy_tournament.dto.fantasy.FantasyTeamResponse;
import com.fantasy.fantasy_tournament.service.fantasy.FantasyTeamService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.fantasy.fantasy_tournament.dto.fantasy.FantasyStandingResponse;

import java.util.List;

@RestController
@RequestMapping("/api/fantasy-teams")
@RequiredArgsConstructor
public class FantasyTeamController {

    private final FantasyTeamService
            fantasyTeamService;

    @GetMapping("/{id}")
    public ResponseEntity<FantasyTeamResponse> getFantasyTeam(
            @PathVariable("id") Long id
    ) {

        return ResponseEntity.ok(
                fantasyTeamService.findById(id)
        );
    }

    @GetMapping
    public ResponseEntity<List<FantasyTeamResponse>> getFantasyTeams() {

        return ResponseEntity.ok(
                fantasyTeamService.findAll()
        );
    }
    /*
    * Returns fantasy league standings.
    */

    @GetMapping("/standings")
    public ResponseEntity<List<FantasyStandingResponse>> getStandings() {

     return ResponseEntity.ok(
            fantasyTeamService.getStandings()
        );
    }
}