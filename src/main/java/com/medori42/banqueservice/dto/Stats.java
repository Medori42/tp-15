package com.medori42.banqueservice.dto;

/**
 * DTO for general statistics.
 */
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for general statistics.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Stats {
    private long count;
    private double sum;
    private double average;
}
