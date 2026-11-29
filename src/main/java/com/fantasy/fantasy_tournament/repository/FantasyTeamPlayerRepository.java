package com.fantasy.fantasy_tournament.repository;

import com.fantasy.fantasy_tournament.domain.fantasy.FantasyTeamPlayer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FantasyTeamPlayerRepository
        extends JpaRepository<FantasyTeamPlayer, Long> {

    List<FantasyTeamPlayer>
    findByFantasyTeamIdAndLeftAtIsNull(
            Long fantasyTeamId
    );
}