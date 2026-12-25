package com.example.financialtransactionmonitoring.service;

import com.example.financialtransactionmonitoring.dto.FraudDetectionResultDto;
import com.example.financialtransactionmonitoring.entity.Transaction;
import com.example.financialtransactionmonitoring.enums.RiskLevel;
import com.example.financialtransactionmonitoring.enums.TransactionType;
import com.example.financialtransactionmonitoring.fraud.FraudDetectionService;
import com.example.financialtransactionmonitoring.fraud.rules.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FraudDetectionServiceTest {

    private FraudDetectionService service;
    @BeforeEach
    void setUp() {
        service = new FraudDetectionService(
                List.of(
                        new HighAmountRule(),
                        new TransferRule(),
                        new CashOutRule(),
                        new ZeroBalanceRule(),
                        new BalanceMismatchRule()
                )
        );
    }

    @Test
    void shouldDetectFraud() {
        FraudDetectionResultDto dto = new FraudDetectionResultDto(
                75,
                RiskLevel.HIGH,
                true,
                List.of("HIGH_AMOUNT", "TRANSFER", "ZERO_BALANCE")
        );
        Transaction transaction = Transaction.builder()
                .type(TransactionType.TRANSFER)
                .amount(new BigDecimal("250000"))
                .oldBalanceOrig(new BigDecimal("250000"))
                .newBalanceOrig(BigDecimal.ZERO)
                .build();



        FraudDetectionResultDto result = service.detectFraud(transaction);

        assertEquals(dto.riskScore(), result.riskScore());
        assertEquals(dto.riskLevel(), result.riskLevel());
        assertEquals(dto.predictedFraud(), result.predictedFraud());
        assertEquals(
                Set.copyOf(dto.triggeredRules()),
                Set.copyOf(result.triggeredRules())
        );
    }

    @Test
    void shouldNotDetectFraud(){
        FraudDetectionResultDto dto = new FraudDetectionResultDto(
                15,
                RiskLevel.LOW,
                false,
                List.of("TRANSFER")
        );

        Transaction transaction = Transaction.builder()
                .type(TransactionType.TRANSFER)
                .amount(new BigDecimal("50000"))
                .oldBalanceOrig(new BigDecimal("250000"))
                .newBalanceOrig(new BigDecimal("200000"))
                .build();


        FraudDetectionResultDto result = service.detectFraud(transaction);

        assertEquals(dto.riskScore(), result.riskScore());
        assertEquals(dto.riskLevel(), result.riskLevel());
        assertEquals(dto.predictedFraud(), result.predictedFraud());
        assertEquals(
                Set.copyOf(dto.triggeredRules()),
                Set.copyOf(result.triggeredRules())
        );
    }

    @Test
    void shouldReturnZeroWhenNoRulesMatch(){
        FraudDetectionResultDto dto = new FraudDetectionResultDto(
                0,
                RiskLevel.LOW,
                false,
                List.of()
        );

        Transaction transaction = Transaction.builder()
                .type(TransactionType.PAYMENT)
                .amount(new BigDecimal("50000"))
                .oldBalanceOrig(new BigDecimal("250000"))
                .newBalanceOrig(new BigDecimal("200000"))
                .build();


        FraudDetectionResultDto result = service.detectFraud(transaction);

        assertEquals(dto.riskScore(), result.riskScore());
        assertEquals(dto.riskLevel(), result.riskLevel());
        assertEquals(dto.predictedFraud(), result.predictedFraud());
        assertEquals(
                Set.copyOf(dto.triggeredRules()),
                Set.copyOf(result.triggeredRules())
        );

    }


    @Test
    void shouldReturnCriticalRisk(){
        FraudDetectionResultDto dto = new FraudDetectionResultDto(
                100,
                RiskLevel.CRITICAL,
                true,
                List.of("HIGH_AMOUNT", "CASH_OUT", "BALANCE_MISMATCH", "ZERO_BALANCE")
        );

        Transaction transaction = Transaction.builder()
                .type(TransactionType.CASH_OUT)
                .amount(new BigDecimal("250000"))
                .oldBalanceOrig(new BigDecimal("300000"))
                .newBalanceOrig(BigDecimal.ZERO)
                .build();


        FraudDetectionResultDto result = service.detectFraud(transaction);

        System.out.println(result);

        assertEquals(dto.riskScore(), result.riskScore());
        assertEquals(dto.riskLevel(), result.riskLevel());
        assertEquals(dto.predictedFraud(), result.predictedFraud());
        assertEquals(
                Set.copyOf(dto.triggeredRules()),
                Set.copyOf(result.triggeredRules())
        );
    }

}
