package com.fantasy.fantasy_tournament.service.tournament;

import com.fantasy.fantasy_tournament.domain.fantasy.FantasyTeamPlayer;
import com.fantasy.fantasy_tournament.domain.tournament.Player;
import com.fantasy.fantasy_tournament.dto.tournament.PlayerMarketResponse;
import com.fantasy.fantasy_tournament.repository.FantasyTeamPlayerRepository;
import com.fantasy.fantasy_tournament.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/*
 * Builds Trade Center player data.
 */
@Service
@RequiredArgsConstructor
public class PlayerMarketServiceImpl
        implements PlayerMarketService {

    private final PlayerRepository
            playerRepository;

    private final FantasyTeamPlayerRepository
            fantasyTeamPlayerRepository;

    @Override
    public List<PlayerMarketResponse>
    getPlayerMarket() {

        return playerRepository
                .findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
        public PlayerMarketResponse getPlayer(
                Long playerId
        ) {

        Player player =
                playerRepository
                        .findById(playerId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Player not found."
                                )
                        );

        return toResponse(player);
        }

    /*
     * Maps a Player entity to
     * Trade Center player data.
     */
    private PlayerMarketResponse
    toResponse(Player player) {

        FantasyTeamPlayer ownership =
                fantasyTeamPlayerRepository
                        .findByPlayerIdAndLeftAtIsNull(
                                player.getId()
                        )
                        .orElse(null);

        boolean freeAgent =
                ownership == null;

        Long fantasyTeamId =
                freeAgent
                        ? null
                        : ownership
                        .getFantasyTeam()
                        .getId();

        String fantasyTeamName =
                freeAgent
                        ? null
                        : ownership
                        .getFantasyTeam()
                        .getName();

        return new PlayerMarketResponse(

                player.getId(),

                player.getFirstName(),

                player.getLastName(),

                player.getAge(),

                player.getPhoto(),

                freeAgent,

                fantasyTeamId,

                fantasyTeamName
        );
    }
}