package com.fantasy.fantasy_tournament.service.trade;

import com.fantasy.fantasy_tournament.domain.fantasy.FantasyTeamPlayer;
import com.fantasy.fantasy_tournament.domain.tournament.Player;
import com.fantasy.fantasy_tournament.domain.trade.*;
import com.fantasy.fantasy_tournament.dto.trade.CreateTradeRequest;
import com.fantasy.fantasy_tournament.dto.trade.TradeResponse;
import com.fantasy.fantasy_tournament.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TradeServiceImpl
        implements TradeService {

    private final TradeRepository tradeRepository;

    private final FantasyTeamRepository
            fantasyTeamRepository;

    private final PlayerRepository
            playerRepository;

    private final FantasyTeamPlayerRepository
            fantasyTeamPlayerRepository;

    private final TransactionRepository
            transactionRepository;

    @Override
    @Transactional
    public TradeResponse createTrade(
            CreateTradeRequest request
    ) {

        if (
                request.getProposingTeamId()
                        .equals(
                                request.getReceivingTeamId()
                        )
        ) {
            throw new RuntimeException(
                    "Teams must be different."
            );
        }

        var proposingTeam =
                fantasyTeamRepository
                        .findById(
                                request.getProposingTeamId()
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Proposing team not found"
                                )
                        );

        var receivingTeam =
                fantasyTeamRepository
                        .findById(
                                request.getReceivingTeamId()
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Receiving team not found"
                                )
                        );

        Player offeredPlayer =
                playerRepository
                        .findById(
                                request.getOfferedPlayerId()
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Offered player not found"
                                )
                        );

        Player requestedPlayer =
                playerRepository
                        .findById(
                                request.getRequestedPlayerId()
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Requested player not found"
                                )
                        );

        validateOwnership(
                request.getProposingTeamId(),
                request.getOfferedPlayerId()
        );

        validateOwnership(
                request.getReceivingTeamId(),
                request.getRequestedPlayerId()
        );

        Trade trade =
                Trade.builder()
                        .proposingTeam(
                                proposingTeam
                        )
                        .receivingTeam(
                                receivingTeam
                        )
                        .offeredPlayer(
                                offeredPlayer
                        )
                        .requestedPlayer(
                                requestedPlayer
                        )
                        .proposedAt(
                                LocalDateTime.now()
                        )
                        .build();

        Trade savedTrade =
                tradeRepository.save(
                        trade
                );

        return toResponse(
                savedTrade
        );
    }

    @Override
    @Transactional(readOnly = true)
    public TradeResponse findById(
            Long tradeId
    ) {

        Trade trade =
                tradeRepository
                        .findById(tradeId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Trade not found"
                                )
                        );

        return toResponse(
                trade
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<TradeResponse> findAll() {

        return tradeRepository
                .findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public void acceptTrade(
            Long tradeId
    ) {

        Trade trade =
                tradeRepository
                        .findById(tradeId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Trade not found"
                                )
                        );

        if (
                trade.getStatus()
                        != TradeStatus.PENDING
        ) {

            throw new RuntimeException(
                    "Trade is not pending."
            );
        }

        FantasyTeamPlayer offeredOwnership =
                fantasyTeamPlayerRepository
                        .findByFantasyTeamIdAndPlayerIdAndLeftAtIsNull(
                                trade.getProposingTeam()
                                        .getId(),
                                trade.getOfferedPlayer()
                                        .getId()
                        )
                        .orElseThrow();

        FantasyTeamPlayer requestedOwnership =
                fantasyTeamPlayerRepository
                        .findByFantasyTeamIdAndPlayerIdAndLeftAtIsNull(
                                trade.getReceivingTeam()
                                        .getId(),
                                trade.getRequestedPlayer()
                                        .getId()
                        )
                        .orElseThrow();

        LocalDateTime now =
                LocalDateTime.now();

        offeredOwnership.setLeftAt(now);
        requestedOwnership.setLeftAt(now);

        fantasyTeamPlayerRepository.save(
                offeredOwnership
        );

        fantasyTeamPlayerRepository.save(
                requestedOwnership
        );

        fantasyTeamPlayerRepository.flush();

        FantasyTeamPlayer offeredToReceiver =
                FantasyTeamPlayer.builder()
                        .fantasyTeam(
                                trade.getReceivingTeam()
                        )
                        .player(
                                trade.getOfferedPlayer()
                        )
                        .joinedAt(now)
                        .build();

        FantasyTeamPlayer requestedToProposer =
                FantasyTeamPlayer.builder()
                        .fantasyTeam(
                                trade.getProposingTeam()
                        )
                        .player(
                                trade.getRequestedPlayer()
                        )
                        .joinedAt(now)
                        .build();

        fantasyTeamPlayerRepository.save(
                offeredToReceiver
        );

        fantasyTeamPlayerRepository.save(
                requestedToProposer
        );

        transactionRepository.save(
                Transaction.builder()
                        .fantasyTeam(
                                trade.getReceivingTeam()
                        )
                        .player(
                                trade.getOfferedPlayer()
                        )
                        .type(
                                TransactionType.TRADE
                        )
                        .build()
        );

        transactionRepository.save(
                Transaction.builder()
                        .fantasyTeam(
                                trade.getProposingTeam()
                        )
                        .player(
                                trade.getRequestedPlayer()
                        )
                        .type(
                                TransactionType.TRADE
                        )
                        .build()
        );

        trade.setStatus(
                TradeStatus.ACCEPTED
        );

        trade.setRespondedAt(now);

        tradeRepository.save(
                trade
        );
    }

    @Override
    @Transactional
    public void rejectTrade(
            Long tradeId
    ) {

        Trade trade =
                tradeRepository
                        .findById(tradeId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Trade not found"
                                )
                        );

        trade.setStatus(
                TradeStatus.REJECTED
        );

        trade.setRespondedAt(
                LocalDateTime.now()
        );

        tradeRepository.save(
                trade
        );
    }

    private void validateOwnership(
            Long fantasyTeamId,
            Long playerId
    ) {

        fantasyTeamPlayerRepository
                .findByFantasyTeamIdAndPlayerIdAndLeftAtIsNull(
                        fantasyTeamId,
                        playerId
                )
                .orElseThrow(
                        () -> new RuntimeException(
                                "Player does not belong to fantasy team."
                        )
                );
    }

    private TradeResponse toResponse(
            Trade trade
    ) {

        return new TradeResponse(
                trade.getId(),
                trade.getProposingTeam()
                        .getId(),
                trade.getReceivingTeam()
                        .getId(),
                trade.getOfferedPlayer()
                        .getId(),
                trade.getRequestedPlayer()
                        .getId(),
                trade.getStatus()
                        .name(),
                trade.getProposedAt(),
                trade.getRespondedAt()
        );
    }
}