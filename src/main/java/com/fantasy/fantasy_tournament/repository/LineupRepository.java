package com.fantasy.fantasy_tournament.repository;

import com.fantasy.fantasy_tournament.domain.fantasy.Lineup;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LineupRepository
        extends JpaRepository<Lineup, Long> {

    Optional<Lineup>
    findByFantasyTeamIdAndRoundId(
            Long fantasyTeamId,
            Long roundId
    );

}