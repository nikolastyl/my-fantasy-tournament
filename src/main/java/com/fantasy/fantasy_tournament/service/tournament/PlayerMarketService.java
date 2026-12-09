package com.fantasy.fantasy_tournament.service.tournament;

import com.fantasy.fantasy_tournament.dto.tournament.PlayerMarketResponse;

import java.util.List;

/*
 * Provides player market data
 * used by the Trade Center.
 */
public interface PlayerMarketService {

    /*
     * Returns all players together with
     * their current fantasy ownership.
     */
    List<PlayerMarketResponse> getPlayerMarket();

    /*
     * Returns a single player
     * for the Player Details page.
     */
    PlayerMarketResponse getPlayer(
            Long playerId
    );
}