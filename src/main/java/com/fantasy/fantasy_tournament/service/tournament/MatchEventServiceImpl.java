package com.fantasy.fantasy_tournament.service.tournament;

import com.fantasy.fantasy_tournament.domain.tournament.EventType;
import com.fantasy.fantasy_tournament.domain.tournament.Match;
import com.fantasy.fantasy_tournament.domain.tournament.MatchEvent;
import com.fantasy.fantasy_tournament.domain.tournament.Player;
import com.fantasy.fantasy_tournament.domain.tournament.Team;
import com.fantasy.fantasy_tournament.dto.tournament.CreateMatchEventRequest;
import com.fantasy.fantasy_tournament.dto.tournament.MatchEventResponse;
import com.fantasy.fantasy_tournament.repository.MatchEventRepository;
import com.fantasy.fantasy_tournament.repository.MatchRepository;
import com.fantasy.fantasy_tournament.repository.PlayerRepository;
import com.fantasy.fantasy_tournament.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    private final MatchEventRepository
            matchEventRepository;

    private final MatchRepository
            matchRepository;

    private final PlayerRepository
            playerRepository;

    private final TeamRepository
            teamRepository;

    @Override
    public List<MatchEvent> findAll() {

        return matchEventRepository.findAll();
    }

    @Override
    public Optional<MatchEvent> findById(
            Long id
    ) {

        return matchEventRepository.findById(id);
    }

    @Override
    public MatchEvent save(
            MatchEvent event
    ) {

        /*
         * Future validation rules:
         *
         * - Player belongs to team
         * - Team participates in match
         * - Match not finalized
         * - Round not completed
         */
        return matchEventRepository.save(
                event
        );
    }

    @Override
    @Transactional
    public MatchEventResponse createEvent(
            Long matchId,
            CreateMatchEventRequest request
    ) {

        Match match =
                matchRepository
                        .findById(matchId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Match not found."
                                )
                        );

        Player player =
                playerRepository
                        .findById(
                                request.playerId()
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Player not found."
                                )
                        );

        Team team =
                teamRepository
                        .findById(
                                request.teamId()
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Team not found."
                                )
                        );

        MatchEvent event =
                MatchEvent.builder()
                        .match(match)
                        .player(player)
                        .team(team)
                        .eventType(
                                EventType.valueOf(
                                        request.eventType()
                                )
                        )
                        .build();

        MatchEvent savedEvent =
                matchEventRepository.save(
                        event
                );

        return toResponse(
                savedEvent
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<MatchEventResponse> getMatchEvents(
            Long matchId
    ) {

        return matchEventRepository
                .findByMatchId(matchId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    /*
     * Maps MatchEvent entity
     * to MatchEventResponse DTO.
     */
    private MatchEventResponse toResponse(
            MatchEvent event
    ) {

        return new MatchEventResponse(
                event.getId(),
                event.getMatch()
                        .getId(),
                event.getPlayer()
                        .getId(),
                event.getTeam()
                        .getId(),
                event.getEventType()
                        .name()
        );
    }
}