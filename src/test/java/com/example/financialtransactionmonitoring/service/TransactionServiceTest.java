package com.example.financialtransactionmonitoring.service;

import com.example.financialtransactionmonitoring.dto.TransactionRequestDto;
import com.example.financialtransactionmonitoring.dto.TransactionResponseDto;
import com.example.financialtransactionmonitoring.entity.Transaction;
import com.example.financialtransactionmonitoring.enums.TransactionType;
import com.example.financialtransactionmonitoring.exception.TransactionNotFoundException;
import com.example.financialtransactionmonitoring.mapper.TransactionMapper;
import com.example.financialtransactionmonitoring.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TransactionServiceTest {

    private TransactionRequestDto dto;
    private Transaction entity;
    private Transaction savedEntity;
    private TransactionResponseDto responseDto;

    @BeforeEach
    void setUp(){
        // Arrange — подготовка входных данных
        dto = new TransactionRequestDto(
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
        // Entity до сохранения
        entity = Transaction.builder()
                .step(10)
                .type(TransactionType.TRANSFER)
                .amount(new BigDecimal("500"))
                .nameOrig("C123")
                .oldBalanceOrig(new BigDecimal("1000"))
                .newBalanceOrig(new BigDecimal("500"))
                .nameDest("C456")
                .oldBalanceDest(new BigDecimal("200"))
                .newBalanceDest(new BigDecimal("700"))
                .build();

        // Entity после сохранения
        savedEntity = Transaction.builder()
                .id(1L)
                .step(10)
                .type(TransactionType.TRANSFER)
                .amount(new BigDecimal("500"))
                .nameOrig("C123")
                .oldBalanceOrig(new BigDecimal("1000"))
                .newBalanceOrig(new BigDecimal("500"))
                .nameDest("C456")
                .oldBalanceDest(new BigDecimal("200"))
                .newBalanceDest(new BigDecimal("700"))
                .build();

        responseDto = new TransactionResponseDto(
                1L,                         // id
                "C123",                     // nameOrig
                "C456",                     // nameDest
                new BigDecimal("1000"),     // oldBalanceOrig
                new BigDecimal("500"),      // newBalanceOrig
                new BigDecimal("200"),      // oldBalanceDest
                new BigDecimal("700"),      // newBalanceDest
                TransactionType.TRANSFER,   // type
                10,                         // step
                new BigDecimal("500"),      // amount
                null,                       // isFraud
                null,                       // isFlaggedFraud
                null,                       // riskScore
                null,                       // predictedFraud
                null                        // riskLevel
        );
    }


    @Mock
    private TransactionRepository repository;

    @Mock
    private TransactionMapper mapper;

    @InjectMocks
    private TransactionService service;

    @Test
    void createTransaction(){

        // Настройка поведения Mock-объектов
        when(mapper.toEntity(dto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(savedEntity);
        when(mapper.toResponseDto(savedEntity)).thenReturn(responseDto);

        // Act — вызов тестируемого метода
        TransactionResponseDto resp = service.createTransaction(dto);

        // Assert — проверка результата
        assertNotNull(resp);
        assertEquals(responseDto, resp);
        assertEquals(1L, resp.id());

        // Verify — проверка вызовов зависимостей
        verify(mapper).toEntity(dto);
        verify(repository).save(entity);
        verify(mapper).toResponseDto(savedEntity);
    }

    @Test
    void getTransactionById(){
        Long id = 1L;
        when(repository.findById(id)).thenReturn(Optional.of(savedEntity));
        when(mapper.toResponseDto(savedEntity)).thenReturn(responseDto);

        TransactionResponseDto resp = service.getTransactionById(id);

        assertNotNull(resp);
        assertEquals(responseDto, resp);
        assertEquals(1L, resp.id());

        verify(repository).findById(id);
        verify(mapper).toResponseDto(savedEntity);
    }

    @Test
    void shouldThrowExceptionWhenTransactionNotFound(){
        Long id = 99L;
        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(TransactionNotFoundException.class,
                () -> service.getTransactionById(id));

        verify(repository).findById(id);
        verifyNoInteractions(mapper);
    }

    @Test
    void getAllTransactions(){
        Pageable pageable = PageRequest.of(0, 10);
        Page<Transaction> page =
                new PageImpl<>(List.of(savedEntity), pageable, 1);

        when(repository.findAll(pageable)).thenReturn(page);
        when(mapper.toResponseDto(savedEntity)).thenReturn(responseDto);

        Page<TransactionResponseDto> result = service.getAllTransactions(pageable);

        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
        assertEquals(1, result.getContent().size());
        assertEquals(responseDto, result.getContent().get(0));
        assertEquals(0, result.getNumber());
        assertEquals(10, result.getSize());

        verify(repository).findAll(pageable);
        verify(mapper).toResponseDto(savedEntity);
    }

    @Test
    void getTransactionsByType(){
        TransactionType type = TransactionType.TRANSFER;
        Pageable pageable = PageRequest.of(0, 20);
        Page<Transaction> page =
                new PageImpl<>(List.of(savedEntity), pageable, 1);
        when(repository.findAllByType(type, pageable)).thenReturn(page);
        when(mapper.toResponseDto(savedEntity)).thenReturn(responseDto);

        Page<TransactionResponseDto> resp = service.getTransactionsByType(type, pageable);

        assertNotNull(resp);
        assertEquals(1, resp.getTotalElements());
        assertEquals(1, resp.getContent().size());
        assertEquals(responseDto, resp.getContent().get(0));
        assertEquals(0, resp.getNumber());
        assertEquals(20, resp.getSize());
        verify(repository).findAllByType(type, pageable);
        verify(mapper).toResponseDto(savedEntity);
    }

    @Test
    void getTransactionsByAmount(){
        BigDecimal des = BigDecimal.valueOf(100);
        Pageable pageable = PageRequest.of(0, 20);
        Page<Transaction> page =
                new PageImpl<>(List.of(savedEntity), pageable, 1);
        when(repository.findAllByAmountGreaterThanEqual(des, pageable)).thenReturn(page);
        when(mapper.toResponseDto(savedEntity)).thenReturn(responseDto);

        Page<TransactionResponseDto> resp = service.getTransactionsByAmount(des, pageable);

        assertNotNull(resp);
        assertEquals(1, resp.getTotalElements());
        assertEquals(1, resp.getContent().size());
        assertEquals(responseDto, resp.getContent().get(0));
        assertEquals(0, resp.getNumber());
        assertEquals(20, resp.getSize());
        verify(repository).findAllByAmountGreaterThanEqual(des, pageable);
        verify(mapper).toResponseDto(savedEntity);
    }

    @Test
    void getFraudTransactions(){
        boolean isFraud = true;
        Pageable pageable = PageRequest.of(0, 20);
        Page<Transaction> page =
                new PageImpl<>(List.of(savedEntity), pageable, 1);
        when(repository.findAllByIsFraud(isFraud, pageable)).thenReturn(page);
        when(mapper.toResponseDto(savedEntity)).thenReturn(responseDto);

        Page<TransactionResponseDto> resp = service.getFraudTransactions(isFraud, pageable);

        assertNotNull(resp);
        assertEquals(1, resp.getTotalElements());
        assertEquals(1, resp.getContent().size());
        assertEquals(responseDto, resp.getContent().get(0));
        assertEquals(0, resp.getNumber());
        assertEquals(20, resp.getSize());
        verify(repository).findAllByIsFraud(isFraud, pageable);
        verify(mapper).toResponseDto(savedEntity);
    }

    @Test
    void countFraudTransactions(){
        boolean isFraud = true;
        when(repository.countByIsFraud(isFraud)).thenReturn(1L);

        long cont = service.countFraudTransactions(isFraud);

        assertEquals(1, cont);
        verify(repository).countByIsFraud(isFraud);
    }
}
