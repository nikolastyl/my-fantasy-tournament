package com.fantasy.fantasy_tournament.controller.trade;

import com.fantasy.fantasy_tournament.dto.trade.CreateTradeRequest;
import com.fantasy.fantasy_tournament.dto.trade.TradeResponse;
import com.fantasy.fantasy_tournament.service.trade.TradeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

@RestController
@RequestMapping("/api/trades")
@RequiredArgsConstructor
public class TradeController {

    private final TradeService tradeService;
    @PreAuthorize(
        "hasRole('MANAGER')")
    @PostMapping
    public ResponseEntity<TradeResponse> createTrade(
            @RequestBody CreateTradeRequest request
    ) {

        TradeResponse trade =
                tradeService.createTrade(request);

        return ResponseEntity.ok(
                trade
        );
    }

    @GetMapping("/{tradeId}")
    public ResponseEntity<TradeResponse> getTrade(
            @PathVariable("tradeId") Long tradeId
    ) {
        return ResponseEntity.ok(
                tradeService.findById(tradeId)
        );
    }

    @GetMapping
    public ResponseEntity<List<TradeResponse>> getTrades() {

        return ResponseEntity.ok(
                tradeService.findAll()
        );
    }
    
    @PreAuthorize(
        "hasRole('MANAGER')")
    @PostMapping("/{tradeId}/accept")
    public ResponseEntity<String> acceptTrade(
            @PathVariable Long tradeId
    ) {

        tradeService.acceptTrade(tradeId);

        return ResponseEntity.ok(
                "Trade accepted successfully."
        );
    }
    
    @PreAuthorize(
        "hasRole('MANAGER')")
    @PostMapping("/{tradeId}/reject")
    public ResponseEntity<String> rejectTrade(
            @PathVariable Long tradeId
    ) {

        tradeService.rejectTrade(tradeId);

        return ResponseEntity.ok(
                "Trade rejected successfully."
        );
    }
}
