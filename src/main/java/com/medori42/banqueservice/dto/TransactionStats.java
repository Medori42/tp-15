package com.medori42.banqueservice.dto;

/**
 * DTO for transaction statistics.
 */
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for transaction statistics.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionStats {
    private long count;
    private double sumDeposits;
    private double sumWithdrawals;
}