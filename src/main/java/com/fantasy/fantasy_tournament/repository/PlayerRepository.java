package com.fantasy.fantasy_tournament.repository;

import com.fantasy.fantasy_tournament.domain.tournament.Player;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository
        extends JpaRepository<Player, Long> {
}