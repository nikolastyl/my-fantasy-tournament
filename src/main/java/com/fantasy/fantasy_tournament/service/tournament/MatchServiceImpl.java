package com.fantasy.fantasy_tournament.service.tournament;

import com.fantasy.fantasy_tournament.domain.tournament.Match;
import com.fantasy.fantasy_tournament.dto.tournament.MatchResponse;
import com.fantasy.fantasy_tournament.repository.MatchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/*
 * Match business operations.
 *
 * Future responsibilities:
 * - Validate scheduling rules
 * - Validate team participation
 * - Match finalization rules
 * - Statistics generation triggers
 */
@Service
@RequiredArgsConstructor
public class MatchServiceImpl
        implements MatchService {

    private final MatchRepository
            matchRepository;

    @Override
    public List<Match> findAll() {

        return matchRepository.findAll();
    }

    @Override
    public Optional<Match> findById(
            Long id
    ) {

        return matchRepository.findById(id);
    }

    @Override
    public Match save(
            Match match
    ) {

        /*
         * Future validation logic
         * will be implemented here.
         */
        return matchRepository.save(
                match
        );
    }

    @Override
    public MatchResponse getMatch(
            Long id
    ) {

        Match match =
                matchRepository
                        .findById(id)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Match not found."
                                )
                        );

        return toResponse(
                match
        );
    }

    @Override
    public List<MatchResponse> getMatches() {

        return matchRepository
                .findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    /*
     * Maps Match entity
     * to MatchResponse DTO.
     */
    private MatchResponse toResponse(
        Match match
        ) {

        return new MatchResponse(

                match.getId(),

                match.getRound()
                        .getId(),

                match.getHomeTeam()
                        .getId(),

                match.getHomeTeam()
                        .getName(),

                match.getAwayTeam()
                        .getId(),

                match.getAwayTeam()
                        .getName(),

                match.getHomeScore(),

                match.getAwayScore(),

                match.getStatus()
                        .name()
        );
        }
}