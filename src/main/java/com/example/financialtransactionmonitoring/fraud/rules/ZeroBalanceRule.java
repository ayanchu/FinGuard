package com.example.financialtransactionmonitoring.fraud.rules;

import com.example.financialtransactionmonitoring.entity.Transaction;
import com.example.financialtransactionmonitoring.enums.TransactionType;
import com.example.financialtransactionmonitoring.fraud.FraudRule;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ZeroBalanceRule implements FraudRule {
    @Override
    public boolean matches(Transaction transaction) {
        return transaction.getOldBalanceOrig().compareTo(BigDecimal.ZERO) > 0
                && transaction.getNewBalanceOrig().compareTo(BigDecimal.ZERO) == 0
                && transaction.getAmount().compareTo(BigDecimal.ZERO) > 0
                && (transaction.getType() == TransactionType.TRANSFER
                || transaction.getType() == TransactionType.CASH_OUT);
    }

    @Override
    public int getRiskScore() {
        return 35;
    }

    @Override
    public String getName() {
        return "ZERO_BALANCE";
    }
}
