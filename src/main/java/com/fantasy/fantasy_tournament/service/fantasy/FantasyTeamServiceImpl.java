package com.fantasy.fantasy_tournament.service.fantasy;

import com.fantasy.fantasy_tournament.domain.fantasy.FantasyTeam;
import com.fantasy.fantasy_tournament.dto.fantasy.FantasyTeamResponse;
import com.fantasy.fantasy_tournament.repository.FantasyTeamPlayerRepository;
import com.fantasy.fantasy_tournament.repository.FantasyTeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.fantasy.fantasy_tournament.dto.fantasy.FantasyStandingResponse;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FantasyTeamServiceImpl
        implements FantasyTeamService {

    private final FantasyTeamRepository
            fantasyTeamRepository;

    private final FantasyTeamPlayerRepository
            fantasyTeamPlayerRepository;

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
}