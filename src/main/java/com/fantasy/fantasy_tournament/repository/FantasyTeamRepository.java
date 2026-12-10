package com.fantasy.fantasy_tournament.repository;

import com.fantasy.fantasy_tournament.domain.fantasy.FantasyTeam;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FantasyTeamRepository
        extends JpaRepository<FantasyTeam, Long> {

    /*
     * Returns the fantasy team
     * owned by a manager.
     */
    Optional<FantasyTeam>
    findByManagerId(
            Long managerId
    );
}