package com.example.financialtransactionmonitoring.dto;

import com.example.financialtransactionmonitoring.enums.RiskLevel;
import com.example.financialtransactionmonitoring.enums.TransactionType;

import java.math.BigDecimal;

public record TransactionResponseDto(
        Long id,
        String nameOrig,
        String nameDest,
        BigDecimal oldBalanceOrig,
        BigDecimal newBalanceOrig,
        BigDecimal oldBalanceDest,
        BigDecimal newBalanceDest,
        TransactionType type,
        Integer step,
        BigDecimal amount,
        Boolean isFraud,
        Boolean isFlaggedFraud,
        Integer riskScore,
        Boolean predictedFraud,
        RiskLevel riskLevel
){}
