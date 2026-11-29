package com.fantasy.fantasy_tournament.repository;

import com.fantasy.fantasy_tournament.domain.tournament.MatchEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MatchEventRepository
        extends JpaRepository<MatchEvent, Long> {

    List<MatchEvent> findByMatchId(Long matchId);

}
