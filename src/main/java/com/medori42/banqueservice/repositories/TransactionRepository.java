package com.medori42.banqueservice.repositories;

import com.medori42.banqueservice.entities.Account;
import com.medori42.banqueservice.entities.Transaction;
import com.medori42.banqueservice.enums.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Repository for managing Transaction entities.
 */
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Find transactions for a given account
    List<Transaction> findByAccount(Account account);

    // Calculate sum by type (used for statistics)
    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.type = :type")
    double sumByType(@Param("type") TransactionType type);
}