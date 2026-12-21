package com.example.financialtransactionmonitoring.mapper;

import com.example.financialtransactionmonitoring.dto.TransactionCsvDto;
import com.example.financialtransactionmonitoring.dto.TransactionRequestDto;
import com.example.financialtransactionmonitoring.dto.TransactionResponseDto;
import com.example.financialtransactionmonitoring.entity.Transaction;
import com.example.financialtransactionmonitoring.enums.RiskLevel;
import com.example.financialtransactionmonitoring.enums.TransactionType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

@WebMvcTest(TransactionMapper.class)
public class TransactionMapperTest {
    @Autowired
    private MockMvc mockMvc;

    private TransactionMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new TransactionMapper();
    }

    @Test
    void shouldMapRequestToEntity(){
        TransactionRequestDto dto = new TransactionRequestDto(
                10,
                TransactionType.TRANSFER,
                new BigDecimal("500"),
                "C123",
                new BigDecimal("1000"),
                new BigDecimal("500"),
                "C456",
                new BigDecimal("200"),
                new BigDecimal("700")
        );

        Transaction result = mapper.toEntity(dto);

        assertNotNull(result);
        assertEquals(dto.step(), result.getStep());
        assertEquals(dto.type(), result.getType());
        assertEquals(dto.amount(), result.getAmount());
        assertEquals(dto.nameOrig(), result.getNameOrig());
        assertEquals(dto.nameDest(), result.getNameDest());
        assertEquals(dto.oldBalanceOrig(), result.getOldBalanceOrig());
        assertEquals(dto.newBalanceOrig(), result.getNewBalanceOrig());
        assertEquals(dto.oldBalanceDest(), result.getOldBalanceDest());
        assertEquals(dto.newBalanceDest(), result.getNewBalanceDest());

        assertNull(result.getId());
        assertNull(result.getIsFraud());
        assertNull(result.getRiskScore());
        assertNull(result.getRiskLevel());
        assertNull(result.getPredictedFraud());
    }

    @Test
    void shouldMapEntityToResponseDto(){
        Transaction tr = Transaction.builder()
            .id(10L)
            .step(1)
            .type(TransactionType.TRANSFER)
            .amount(new BigDecimal("500"))
            .nameOrig("C123")
            .oldBalanceOrig(new BigDecimal("1000"))
            .newBalanceOrig(new BigDecimal("500"))
            .nameDest("C456")
            .oldBalanceDest(new BigDecimal("200"))
            .newBalanceDest(new BigDecimal("700"))
            .isFraud(true)
            .isFlaggedFraud(true)
            .predictedFraud(true)
            .riskScore(85)
            .riskLevel(RiskLevel.HIGH)
            .build();

        TransactionResponseDto result = mapper.toResponseDto(tr);

        assertNotNull(result);

        assertEquals(tr.getId(), result.id());
        assertEquals(tr.getStep(), result.step());
        assertEquals(tr.getType(), result.type());
        assertEquals(tr.getAmount(), result.amount());
        assertEquals(tr.getNameOrig(), result.nameOrig());
        assertEquals(tr.getNameDest(), result.nameDest());

        assertEquals(tr.getOldBalanceOrig(), result.oldBalanceOrig());
        assertEquals(tr.getNewBalanceOrig(), result.newBalanceOrig());
        assertEquals(tr.getOldBalanceDest(), result.oldBalanceDest());
        assertEquals(tr.getNewBalanceDest(), result.newBalanceDest());

        assertEquals(tr.getRiskScore(), result.riskScore());
        assertEquals(tr.getRiskLevel(), result.riskLevel());
        assertEquals(tr.getPredictedFraud(), result.predictedFraud());

    }

    @Test
    void shouldMapCsvToEntity(){
        TransactionCsvDto csv = new TransactionCsvDto(
                10,
                "CASH-OUT",
                new BigDecimal("500"),
                "C123",
                new BigDecimal("1000"),
                new BigDecimal("500"),
                "C456",
                new BigDecimal("200"),
                new BigDecimal("700"),
                1,
                1
        );

        Transaction entity = mapper.fromCsv(csv);

        assertNotNull(entity);

        assertEquals(csv.step(), entity.getStep());
        assertEquals(TransactionType.CASH_OUT, entity.getType());
        assertEquals(csv.amount(), entity.getAmount());
        assertEquals(csv.nameOrig(), entity.getNameOrig());
        assertEquals(csv.nameDest(), entity.getNameDest());
        assertEquals(csv.oldBalanceOrig(), entity.getOldBalanceOrig());
        assertEquals(csv.newBalanceOrig(), entity.getNewBalanceOrig());
        assertEquals(csv.oldBalanceDest(), entity.getOldBalanceDest());
        assertEquals(csv.newBalanceDest(), entity.getNewBalanceDest());
    }

    @Test
    void shouldConvertFraudFlagToTrue(){
        TransactionCsvDto csv = new TransactionCsvDto(
                10,
                "CASH-OUT",
                new BigDecimal("500"),
                "C123",
                new BigDecimal("1000"),
                new BigDecimal("500"),
                "C456",
                new BigDecimal("200"),
                new BigDecimal("700"),
                1,
                1
        );

        Transaction entity = mapper.fromCsv(csv);

        assertTrue(entity.getIsFraud());
    }

    @Test
    void shouldConvertFraudFlagToFalse(){
        TransactionCsvDto csv = new TransactionCsvDto(
                10,
                "CASH-OUT",
                new BigDecimal("500"),
                "C123",
                new BigDecimal("1000"),
                new BigDecimal("500"),
                "C456",
                new BigDecimal("200"),
                new BigDecimal("700"),
                0,
                1
        );

        Transaction entity = mapper.fromCsv(csv);

        assertFalse(entity.getIsFraud());
    }

    @Test
    void shouldRejectInvalidFraudFlag(){
        TransactionCsvDto csv = new TransactionCsvDto(
                10,
                "CASH-OUT",
                new BigDecimal("500"),
                "C123",
                new BigDecimal("1000"),
                new BigDecimal("500"),
                "C456",
                new BigDecimal("200"),
                new BigDecimal("700"),
                345,
                345
        );

        assertThrows(IllegalArgumentException.class, () -> mapper.fromCsv(csv));
    }

    @Test
    void shouldRejectInvalidTransactionType(){
        TransactionCsvDto csv = new TransactionCsvDto(
                10,
                "ndd",
                new BigDecimal("500"),
                "C123",
                new BigDecimal("1000"),
                new BigDecimal("500"),
                "C456",
                new BigDecimal("200"),
                new BigDecimal("700"),
                345,
                345
        );

        assertThrows(IllegalArgumentException.class, () -> mapper.fromCsv(csv));
    }
}
