package com.medori42.banqueservice.dto;

import com.medori42.banqueservice.enums.TransactionType;
import java.util.Date;

/**
 * DTO for transaction requests.
 */
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for transaction requests.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDto {
    private Long accountId;
    private double amount;
    private Date date;
    private TransactionType type;
}