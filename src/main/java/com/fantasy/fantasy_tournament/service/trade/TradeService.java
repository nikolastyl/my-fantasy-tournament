package com.fantasy.fantasy_tournament.service.trade;

import com.fantasy.fantasy_tournament.dto.trade.CreateTradeRequest;
import com.fantasy.fantasy_tournament.dto.trade.TradeResponse;

import java.util.List;

public interface TradeService {

    TradeResponse createTrade(
            CreateTradeRequest request
    );

    TradeResponse findById(
            Long tradeId
    );

    List<TradeResponse> findAll();

    void acceptTrade(
            Long tradeId
    );

    void rejectTrade(
            Long tradeId
    );
}