package com.example.financialtransactionmonitoring.dto;

import com.example.financialtransactionmonitoring.enums.RiskLevel;

import java.math.BigDecimal;

public record TransactionCsvDto (
        Integer step,
        String type,
        BigDecimal amount,
        String nameOrig,
        BigDecimal oldBalanceOrig,
        BigDecimal newBalanceOrig,
        String nameDest,
        BigDecimal oldBalanceDest,
        BigDecimal newBalanceDest,
        Integer isFraud,
        Integer isFlaggedFraud
){ }
