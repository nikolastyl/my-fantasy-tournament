package com.fantasy.fantasy_tournament.service.fantasy;

import com.fantasy.fantasy_tournament.domain.fantasy.LineupPlayer;
import com.fantasy.fantasy_tournament.domain.season.Season;

import java.util.List;

public interface LineupValidationService {

    void validate(
            Season season,
            List<LineupPlayer> players
    );
}