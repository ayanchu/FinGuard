package com.example.financialtransactionmonitoring.dto;

public record FraudEvaluationDto(
        long evaluatedTransactions,
        long truePositives,
        long trueNegatives,
        long falsePositives,
        long falseNegatives,
        double accuracy,
        double precision,
        double recall,
        double f1Score,
        double falsePositiveRate
) {
}
