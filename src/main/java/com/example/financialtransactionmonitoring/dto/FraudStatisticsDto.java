package com.example.financialtransactionmonitoring.dto;

public record FraudStatisticsDto(
        long totalTransactions,
        long analyzedTransactions,
        long actualFraudCount,
        long predictedFraudCount,
        double averageRiskScore,
        long lowRiskCount,
        long mediumRiskCount,
        long highRiskCount,
        long criticalRiskCount
) {
}
