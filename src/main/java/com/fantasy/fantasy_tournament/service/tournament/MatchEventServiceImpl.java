package com.fantasy.fantasy_tournament.service.tournament;

import com.fantasy.fantasy_tournament.domain.tournament.MatchEvent;
import com.fantasy.fantasy_tournament.repository.MatchEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/*
 * Match event business operations.
 *
 * Future responsibilities:
 * - Event validation
 * - Statistics generation
 * - Event correction workflow
 * - Match finalization support
 */
@Service
@RequiredArgsConstructor
public class MatchEventServiceImpl
        implements MatchEventService {

    /*
     * Repository responsible for
     * event persistence.
     */
    private final MatchEventRepository matchEventRepository;

    @Override
    public List<MatchEvent> findAll() {
        return matchEventRepository.findAll();
    }

    @Override
    public Optional<MatchEvent> findById(Long id) {
        return matchEventRepository.findById(id);
    }

    @Override
    public MatchEvent save(MatchEvent event) {

        /*
         * Future validation rules:
         *
         * - Player belongs to team
         * - Team participates in match
         * - Match not finalized
         * - Round not completed
         */

        return matchEventRepository.save(event);
    }
}