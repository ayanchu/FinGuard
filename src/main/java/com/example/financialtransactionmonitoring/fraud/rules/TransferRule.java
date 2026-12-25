package com.example.financialtransactionmonitoring.fraud.rules;

import com.example.financialtransactionmonitoring.entity.Transaction;
import com.example.financialtransactionmonitoring.enums.TransactionType;
import com.example.financialtransactionmonitoring.fraud.FraudRule;
import org.springframework.stereotype.Component;

@Component
public class TransferRule implements FraudRule {

    @Override
    public boolean matches(Transaction transaction) {

        return transaction.getType() == TransactionType.TRANSFER;
    }

    @Override
    public int getRiskScore() {
        return 15;
    }

    @Override
    public String getName() {
        return "TRANSFER";
    }
}
