package com.example.financialtransactionmonitoring.fraud.rules;

import com.example.financialtransactionmonitoring.entity.Transaction;
import com.example.financialtransactionmonitoring.fraud.FraudRule;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
@Component
public class HighAmountRule implements FraudRule {

    @Override
    public boolean matches(Transaction transaction) {
        int result = transaction.getAmount().compareTo(new BigDecimal("200000"));
        return result > 0;
    }

    @Override
    public int getRiskScore() {
        return 25;
    }

    @Override
    public String getName() {
        return "HIGH_AMOUNT";
    }
}
