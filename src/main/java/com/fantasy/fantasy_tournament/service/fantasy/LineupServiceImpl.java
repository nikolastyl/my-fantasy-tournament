package com.fantasy.fantasy_tournament.service.fantasy;

import com.fantasy.fantasy_tournament.domain.fantasy.FantasyTeamPlayer;
import com.fantasy.fantasy_tournament.domain.fantasy.Lineup;
import com.fantasy.fantasy_tournament.domain.fantasy.LineupPlayer;
import com.fantasy.fantasy_tournament.repository.FantasyTeamPlayerRepository;
import com.fantasy.fantasy_tournament.repository.LineupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/*
 * Handles lineup creation and validation.
 */
@Service
@RequiredArgsConstructor
public class LineupServiceImpl
        implements LineupService {

    private final LineupRepository lineupRepository;

    private final FantasyTeamPlayerRepository
            fantasyTeamPlayerRepository;

    private final LineupValidationService
            lineupValidationService;

    @Override
    @Transactional
    public Lineup save(Lineup lineup) {

        /*
         * Step 1
         * Ensure all selected players
         * belong to the fantasy team's roster.
         */
        validateRosterOwnership(lineup);

        /*
         * Step 2
         * Apply fantasy validation rules.
         */
        lineupValidationService.validate(
                lineup.getRound().getSeason(),
                lineup.getPlayers()
        );

        /*
         * Step 3
         * Save lineup.
         */
        return lineupRepository.save(lineup);
    }

    private void validateRosterOwnership(
            Lineup lineup
    ) {

        List<FantasyTeamPlayer> roster =
                fantasyTeamPlayerRepository
                        .findByFantasyTeamIdAndLeftAtIsNull(
                                lineup.getFantasyTeam()
                                        .getId()
                        );

        Set<Long> rosterPlayerIds =
                roster.stream()
                        .map(
                                player ->
                                        player.getPlayer()
                                                .getId()
                        )
                        .collect(Collectors.toSet());

        for (LineupPlayer lineupPlayer
                : lineup.getPlayers()) {

            Long playerId =
                    lineupPlayer
                            .getPlayer()
                            .getId();

            if (
                    !rosterPlayerIds.contains(
                            playerId
                    )
            ) {

                throw new RuntimeException(
                        "Player does not belong to fantasy team roster."
                );
            }
        }
    }
}