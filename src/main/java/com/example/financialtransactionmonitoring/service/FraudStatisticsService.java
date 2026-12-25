package com.example.financialtransactionmonitoring.service;

import com.example.financialtransactionmonitoring.dto.FraudStatisticsDto;
import com.example.financialtransactionmonitoring.enums.RiskLevel;
import com.example.financialtransactionmonitoring.repository.TransactionRepository;
import org.springframework.stereotype.Service;

@Service
public class FraudStatisticsService {
    private final TransactionRepository repo;

    public FraudStatisticsService(TransactionRepository repo) {
        this.repo = repo;
    }

    public FraudStatisticsDto getFraudStatistics() {
        long totalTransactions = repo.count();

        long analyzedFraudNotNull = repo.countByPredictedFraudIsNotNull();
        long analyzedFraudIsTrue = repo.countByIsFraudTrue();
        long analyzedPredictedFraudTrue = repo.countByPredictedFraudTrue();

        long lowRiskCount = repo.countByRiskLevel(RiskLevel.LOW);
        long mediumRiskCount = repo.countByRiskLevel(RiskLevel.MEDIUM);
        long highRiskCount = repo.countByRiskLevel(RiskLevel.HIGH);
        long criticalRiskCount = repo.countByRiskLevel(RiskLevel.CRITICAL);

        Double average = repo.calculateAverageRiskScore();
        Double analyzedAverageRisk = average == null ? 0.0 : average;

        return new FraudStatisticsDto(
                totalTransactions,
                analyzedFraudNotNull,
                analyzedFraudIsTrue,
                analyzedPredictedFraudTrue,
                analyzedAverageRisk,
                lowRiskCount,
                mediumRiskCount,
                highRiskCount,
                criticalRiskCount
        );
    }
}
