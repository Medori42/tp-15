package com.medori42.banqueservice.repositories;

import com.medori42.banqueservice.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Repository for managing Account entities.
 */
public interface AccountRepository extends JpaRepository<Account, Long> {
    @Query("SELECT COALESCE(SUM(c.balance), 0) FROM Account c")
    Double sumBalances();
}
