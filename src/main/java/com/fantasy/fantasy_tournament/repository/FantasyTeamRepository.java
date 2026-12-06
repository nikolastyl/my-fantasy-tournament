package com.fantasy.fantasy_tournament.repository;

import com.fantasy.fantasy_tournament.domain.fantasy.FantasyTeam;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FantasyTeamRepository
        extends JpaRepository<FantasyTeam, Long> {
}