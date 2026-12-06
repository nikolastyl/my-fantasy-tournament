package com.fantasy.fantasy_tournament.repository;

import com.fantasy.fantasy_tournament.domain.trade.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository
        extends JpaRepository<Transaction, Long> {
}