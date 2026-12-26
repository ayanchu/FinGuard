package com.example.financialtransactionmonitoring.dto;

import com.example.financialtransactionmonitoring.enums.AlertStatus;
import com.example.financialtransactionmonitoring.enums.RiskLevel;

import java.time.Instant;

public record FraudAlertResponseDto(
        Long id,
        Long transactionId,
        Integer riskScore,
        RiskLevel riskLevel,
        AlertStatus status,
        String message,
        Instant createdAt,
        Instant reviewedAt,
        String reviewNote
) {
}
