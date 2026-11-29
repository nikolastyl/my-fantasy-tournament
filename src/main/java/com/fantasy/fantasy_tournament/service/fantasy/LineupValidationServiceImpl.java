package com.fantasy.fantasy_tournament.service.fantasy;

import com.fantasy.fantasy_tournament.domain.fantasy.LineupPlayer;
import com.fantasy.fantasy_tournament.domain.fantasy.LineupRole;
import com.fantasy.fantasy_tournament.domain.season.Season;
import org.springframework.stereotype.Service;

import java.util.List;

/*
 * Validates fantasy lineup rules.
 */
@Service
public class LineupValidationServiceImpl
        implements LineupValidationService {

    @Override
    public void validate(
            Season season,
            List<LineupPlayer> players
    ) {

        long starters =
                players.stream()
                        .filter(
                                p -> p.getRole()
                                        == LineupRole.STARTER
                        )
                        .count();

        long bench =
                players.stream()
                        .filter(
                                p -> p.getRole()
                                        == LineupRole.BENCH
                        )
                        .count();

        long captains =
                players.stream()
                        .filter(LineupPlayer::getCaptain)
                        .count();

        if (
                starters
                        != season.getStartersCount()
        ) {

            throw new RuntimeException(
                    "Invalid number of starters."
            );
        }

        if (
                bench
                        != season.getBenchCount()
        ) {

            throw new RuntimeException(
                    "Invalid number of bench players."
            );
        }

        if (
                captains != 1
        ) {

            throw new RuntimeException(
                    "Exactly one captain is required."
            );
        }

        boolean invalidCaptain =
                players.stream()
                        .anyMatch(
                                player ->
                                        player.getCaptain()
                                        &&
                                        player.getRole()
                                                != LineupRole.STARTER
                        );

        if (invalidCaptain) {

            throw new RuntimeException(
                    "Captain must be a starter."
            );
        }
    }
}