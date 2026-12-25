package com.example.financialtransactionmonitoring.fraud.rules;

import com.example.financialtransactionmonitoring.entity.Transaction;
import com.example.financialtransactionmonitoring.enums.TransactionType;
import com.example.financialtransactionmonitoring.fraud.FraudRule;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class BalanceMismatchRule implements FraudRule {
    @Override
    public boolean matches(Transaction transaction) {
        BigDecimal expectedBalance = transaction.getOldBalanceOrig()
                .subtract(transaction.getAmount());

        BigDecimal difference = expectedBalance
                .subtract(transaction.getNewBalanceOrig())
                .abs();

        return difference.compareTo(new BigDecimal("0.01")) > 0
                && (transaction.getType() == TransactionType.TRANSFER
                || transaction.getType() == TransactionType.CASH_OUT);
    }

    @Override
    public int getRiskScore() {
        return 25;
    }

    @Override
    public String getName() {
        return "BALANCE_MISMATCH";
    }
}
