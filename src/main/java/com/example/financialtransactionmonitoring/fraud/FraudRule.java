package com.example.financialtransactionmonitoring.fraud;

import com.example.financialtransactionmonitoring.entity.Transaction;

public interface FraudRule {
    boolean matches(Transaction transaction);
    int getRiskScore();
    String getName();

}
