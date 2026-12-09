package com.fantasy.fantasy_tournament.controller.tournament;

import com.fantasy.fantasy_tournament.dto.tournament.PlayerMarketResponse;
import com.fantasy.fantasy_tournament.service.tournament.PlayerMarketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
 * Trade Center player endpoints.
 */
@RestController
@RequestMapping("/api/players")
@RequiredArgsConstructor
public class PlayerMarketController {

    private final PlayerMarketService
            playerMarketService;

    /*
     * Returns all players together with
     * current fantasy ownership.
     */
    @GetMapping("/market")
    public ResponseEntity<
            List<PlayerMarketResponse>>
    getPlayerMarket() {

        return ResponseEntity.ok(
                playerMarketService
                        .getPlayerMarket()
        );
    }

    /*
     * Returns detailed information
     * for a single Trade Center player.
     * */
     @GetMapping("/market/{playerId}")
     public ResponseEntity<PlayerMarketResponse>
     getPlayer(

                @PathVariable("playerId")
                Long playerId
        ) {

        return ResponseEntity.ok(
                playerMarketService
                        .getPlayer(
                                playerId
                        )
        );
        }
}