package com.fantasy.fantasy_tournament.controller.tournament;

import com.fantasy.fantasy_tournament.dto.tournament.PlayerStatisticsResponse;
import com.fantasy.fantasy_tournament.service.tournament.PlayerStatisticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/players")
@RequiredArgsConstructor
public class PlayerStatisticsController {

    private final PlayerStatisticsService
            playerStatisticsService;

    /*
     * Returns all statistics
     * for a specific player.
     */
    @GetMapping("/{playerId}/statistics")
    public ResponseEntity<List<PlayerStatisticsResponse>>
    getPlayerStatistics(

            @PathVariable("playerId")
            Long playerId
    ) {

        return ResponseEntity.ok(
                playerStatisticsService
                        .getPlayerStatistics(
                                playerId
                        )
        );
    }
}