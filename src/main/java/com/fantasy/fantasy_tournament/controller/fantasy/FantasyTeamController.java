package com.fantasy.fantasy_tournament.controller.fantasy;

import com.fantasy.fantasy_tournament.dto.fantasy.FantasyTeamResponse;
import com.fantasy.fantasy_tournament.service.fantasy.FantasyTeamService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.fantasy.fantasy_tournament.dto.fantasy.FantasyStandingResponse;
import com.fantasy.fantasy_tournament.dto.fantasy.FantasyTeamPlayerResponse;
import com.fantasy.fantasy_tournament.dto.fantasy.AddFreeAgentRequest;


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

    /*
    * Returns the current active roster
    * of a fantasy team.
    */
    @GetMapping("/{id}/players")
    public ResponseEntity<
            List<FantasyTeamPlayerResponse>>
    getPlayers(

            @PathVariable("id")
            Long id
    ) {

        return ResponseEntity.ok(
                fantasyTeamService
                        .getPlayers(id)
        );
    }

    /*
    * Acquires a free agent and
    * drops an existing roster player.
    */
    @PostMapping("/{id}/add-free-agent")
    public ResponseEntity<String>
    addFreeAgent(

            @PathVariable("id")
            Long fantasyTeamId,

            @RequestBody
            AddFreeAgentRequest request
    ) {

        fantasyTeamService.addFreeAgent(

                fantasyTeamId,

                request.freeAgentId(),

                request.playerToDropId()
        );

        return ResponseEntity.ok(
                "Free agent acquired successfully."
        );
    }

    /*
    * Returns the fantasy team
    * owned by a manager.
    */
    @GetMapping("/manager/{managerId}")
    public ResponseEntity<FantasyTeamResponse>
    getManagerTeam(

            @PathVariable("managerId")
            Long managerId
    ) {

        return ResponseEntity.ok(
                fantasyTeamService
                        .findByManagerId(
                                managerId
                        )
        );
    }
}