package com.example.financialtransactionmonitoring.fraud;

import com.example.financialtransactionmonitoring.dto.FraudDetectionResultDto;
import com.example.financialtransactionmonitoring.entity.Transaction;
import com.example.financialtransactionmonitoring.enums.RiskLevel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FraudDetectionService{
    private final List<FraudRule> rules;

    public FraudDetectionService(List<FraudRule> rules) {
        this.rules = rules;
    }

    public FraudDetectionResultDto detectFraud(Transaction transaction) {
        int riskScore = 0;
        RiskLevel riskLevel;
        boolean predictedFraud = false;
        List<String> matchedRules = new ArrayList<>();
        for(FraudRule rule : rules) {
            boolean result = rule.matches(transaction);
            if(result){
                riskScore += rule.getRiskScore();
                matchedRules.add(rule.getName());
            }
        }
        riskScore = Math.min(riskScore, 100);

        if(riskScore >= 50){
            predictedFraud = true;
        }

        if(riskScore <= 29){
            riskLevel = RiskLevel.LOW;
        } else if(riskScore <= 59){
            riskLevel = RiskLevel.MEDIUM;
        } else if(riskScore <= 79) {
            riskLevel = RiskLevel.HIGH;
        }else {
            riskLevel = RiskLevel.CRITICAL;
        }

        return new FraudDetectionResultDto(
                riskScore,
                riskLevel,
                predictedFraud,
                matchedRules
        );
    }
}
