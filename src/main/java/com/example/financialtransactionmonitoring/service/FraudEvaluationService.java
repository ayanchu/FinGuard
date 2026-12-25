package com.example.financialtransactionmonitoring.service;

import com.example.financialtransactionmonitoring.dto.FraudEvaluationDto;
import com.example.financialtransactionmonitoring.repository.TransactionRepository;
import org.springframework.stereotype.Service;

@Service
public class FraudEvaluationService {
    private final TransactionRepository repo;

    public FraudEvaluationService(TransactionRepository repo) {
        this.repo = repo;
    }

    private double safeDivide(double n, double d){
        return d == 0 ? 0.0 : n / d;
    }

    public FraudEvaluationDto getEvaluateFraud() {
        long tp = repo.countByIsFraudTrueAndPredictedFraudTrue();
        long tn = repo.countByIsFraudFalseAndPredictedFraudFalse();
        long fp = repo.countByIsFraudFalseAndPredictedFraudTrue();
        long fn = repo.countByIsFraudTrueAndPredictedFraudFalse();

        long evaluatedTransactions = tp + tn + fp + fn;
        double accuracy = safeDivide(tp + tn, evaluatedTransactions);
        double precision = safeDivide(tp, tp + fp);
        double recall = safeDivide(tp, tp + fn);
        double f1Score = safeDivide(2 * precision * recall, precision + recall);
        double falsePositiveRate = safeDivide(fp, fp + tn);

        return new FraudEvaluationDto(
                evaluatedTransactions,
                tp,
                tn,
                fp,
                fn,
                accuracy,
                precision,
                recall,
                f1Score,
                falsePositiveRate
        );
    }

}
