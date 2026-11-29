package com.fantasy.fantasy_tournament.service.tournament;

import com.fantasy.fantasy_tournament.domain.tournament.MatchEvent;

import java.util.List;
import java.util.Optional;

public interface MatchEventService {

    List<MatchEvent> findAll();

    Optional<MatchEvent> findById(Long id);

    MatchEvent save(MatchEvent event);

}