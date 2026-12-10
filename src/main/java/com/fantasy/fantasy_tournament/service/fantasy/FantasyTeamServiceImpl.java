package com.fantasy.fantasy_tournament.service.fantasy;

import com.fantasy.fantasy_tournament.domain.fantasy.FantasyTeam;
import com.fantasy.fantasy_tournament.domain.fantasy.FantasyTeamPlayer;
import com.fantasy.fantasy_tournament.domain.tournament.Player;
import com.fantasy.fantasy_tournament.domain.trade.Transaction;
import com.fantasy.fantasy_tournament.domain.trade.TransactionType;
import com.fantasy.fantasy_tournament.dto.fantasy.FantasyStandingResponse;
import com.fantasy.fantasy_tournament.dto.fantasy.FantasyTeamPlayerResponse;
import com.fantasy.fantasy_tournament.dto.fantasy.FantasyTeamResponse;
import com.fantasy.fantasy_tournament.repository.FantasyTeamPlayerRepository;
import com.fantasy.fantasy_tournament.repository.FantasyTeamRepository;
import com.fantasy.fantasy_tournament.repository.PlayerRepository;
import com.fantasy.fantasy_tournament.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FantasyTeamServiceImpl
        implements FantasyTeamService {

    private final FantasyTeamRepository
            fantasyTeamRepository;

    private final FantasyTeamPlayerRepository
            fantasyTeamPlayerRepository;

    private final PlayerRepository
            playerRepository;

    private final TransactionRepository
            transactionRepository;

    @Override
    @Transactional(readOnly = true)
    public FantasyTeamResponse findById(
            Long id
    ) {

        FantasyTeam fantasyTeam =
                fantasyTeamRepository
                        .findById(id)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Fantasy team not found."
                                )
                        );

        List<Long> playerIds =
                fantasyTeamPlayerRepository
                        .findByFantasyTeamIdAndLeftAtIsNull(id)
                        .stream()
                        .map(
                                ftp -> ftp.getPlayer()
                                        .getId()
                        )
                        .toList();

        return new FantasyTeamResponse(
                fantasyTeam.getId(),
                fantasyTeam.getName(),
                fantasyTeam.getTotalPoints(),
                playerIds
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<FantasyTeamResponse> findAll() {

        return fantasyTeamRepository
                .findAll()
                .stream()
                .map(
                        team -> findById(
                                team.getId()
                        )
                )
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<FantasyStandingResponse> getStandings() {

        List<FantasyTeam> teams =
                fantasyTeamRepository
                        .findAll()
                        .stream()
                        .sorted(
                                (a, b) -> b.getTotalPoints()
                                        .compareTo(
                                                a.getTotalPoints()
                                        )
                        )
                        .toList();

        return java.util.stream.IntStream
                .range(0, teams.size())
                .mapToObj(index -> {

                    FantasyTeam fantasyTeam =
                            teams.get(index);

                    return new FantasyStandingResponse(
                            index + 1,
                            fantasyTeam.getId(),
                            fantasyTeam.getName(),
                            fantasyTeam.getTotalPoints()
                    );
                })
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<FantasyTeamPlayerResponse>
    getPlayers(
            Long fantasyTeamId
    ) {

        return fantasyTeamPlayerRepository
                .findByFantasyTeamIdAndLeftAtIsNull(
                        fantasyTeamId
                )
                .stream()
                .map(this::toPlayerResponse)
                .toList();
    }

    @Override
    @Transactional
    public void addFreeAgent(

            Long fantasyTeamId,

            Long freeAgentId,

            Long playerToDropId
    ) {

        FantasyTeam fantasyTeam =
                fantasyTeamRepository
                        .findById(
                                fantasyTeamId
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Fantasy team not found."
                                )
                        );

        /*
         * Free agent must not have
         * active ownership.
         */
        boolean alreadyOwned =
                fantasyTeamPlayerRepository
                        .findByPlayerIdAndLeftAtIsNull(
                                freeAgentId
                        )
                        .isPresent();

        if (alreadyOwned) {

            throw new RuntimeException(
                    "Player is not a free agent."
            );
        }

        /*
         * Player to drop must belong
         * to the requesting fantasy team.
         */
        FantasyTeamPlayer playerToDrop =
                fantasyTeamPlayerRepository
                        .findByFantasyTeamIdAndPlayerIdAndLeftAtIsNull(
                                fantasyTeamId,
                                playerToDropId
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Player to drop not found."
                                )
                        );

        Player freeAgent =
                playerRepository
                        .findById(
                                freeAgentId
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Free agent not found."
                                )
                        );

        LocalDateTime now =
                LocalDateTime.now();

        /*
         * Close ownership of the
         * dropped player.
         */
        playerToDrop.setLeftAt(now);

        fantasyTeamPlayerRepository
                .save(playerToDrop);

        /*
         * Create ownership record
         * for the newly acquired player.
         */
        FantasyTeamPlayer ownership =
                FantasyTeamPlayer.builder()
                        .fantasyTeam(
                                fantasyTeam
                        )
                        .player(
                                freeAgent
                        )
                        .joinedAt(now)
                        .build();

        fantasyTeamPlayerRepository
                .save(ownership);

        /*
         * Create DROP transaction.
         */
        transactionRepository.save(

                Transaction.builder()
                        .fantasyTeam(
                                fantasyTeam
                        )
                        .player(
                                playerToDrop.getPlayer()
                        )
                        .type(
                                TransactionType.DROP
                        )
                        .build()
        );

        /*
         * Create PICKUP transaction.
         */
        transactionRepository.save(

                Transaction.builder()
                        .fantasyTeam(
                                fantasyTeam
                        )
                        .player(
                                freeAgent
                        )
                        .type(
                                TransactionType.PICKUP
                        )
                        .build()
        );
    }

    /*
     * Maps active fantasy team ownership
     * records to Trade Center roster data.
     *
     * Used by:
     * - My Team
     * - Trade Center
     * - Free Agent acquisition workflow
     */
    private FantasyTeamPlayerResponse
    toPlayerResponse(
            FantasyTeamPlayer ownership
    ) {

        return new FantasyTeamPlayerResponse(

                ownership.getPlayer()
                        .getId(),

                ownership.getPlayer()
                        .getFirstName(),

                ownership.getPlayer()
                        .getLastName(),

                ownership.getPlayer()
                        .getAge(),

                ownership.getPlayer()
                        .getPhoto()
        );
    }

    @Override
    @Transactional(readOnly = true)
public FantasyTeamResponse findByManagerId(
            Long managerId
    ) {
  
        FantasyTeam fantasyTeam =
                fantasyTeamRepository
                        .findByManagerId(
                                managerId
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Fantasy team not found."
                                )
                        );

        return findById(
                fantasyTeam.getId()
        );
    }
}