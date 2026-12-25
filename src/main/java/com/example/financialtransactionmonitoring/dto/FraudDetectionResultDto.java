package com.example.financialtransactionmonitoring.dto;

import com.example.financialtransactionmonitoring.enums.RiskLevel;

import java.util.List;

public record FraudDetectionResultDto(
        int riskScore,
        RiskLevel riskLevel,
        boolean predictedFraud,
        List<String> triggeredRules
) {
}
