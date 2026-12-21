package com.example.financialtransactionmonitoring.controller;

import com.example.financialtransactionmonitoring.dto.TransactionRequestDto;
import com.example.financialtransactionmonitoring.dto.TransactionResponseDto;
import com.example.financialtransactionmonitoring.enums.TransactionType;
import com.example.financialtransactionmonitoring.service.TransactionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/v1/transactions")
public class TransactionController {
    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @Tag(name = "post")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponseDto createTransaction(@Valid @RequestBody TransactionRequestDto requestDto) {
        return service.createTransaction(requestDto);
    }

    @Tag(name = "get")
    @GetMapping
    public Page<TransactionResponseDto> getAllTransactions(
            @PageableDefault(
                    size = 20,
                    sort = "id",
                    direction = Sort.Direction.ASC
            ) Pageable pageable
    ) {
        return service.getAllTransactions(pageable);
    }

    @GetMapping("/{id}")
    public TransactionResponseDto getTransactionById(@PathVariable @Positive Long id) {
        return service.getTransactionById(id);
    }

    @GetMapping("/type")
    public Page<TransactionResponseDto> getTransactionsByType(
            @RequestParam TransactionType type,
            @PageableDefault(
                    size = 20,
                    sort = "id",
                    direction = Sort.Direction.ASC
            ) Pageable pageable
    ){
        return service.getTransactionsByType(type, pageable);
    }

    @GetMapping("/amount")
    public Page<TransactionResponseDto> getTransactionsByAmount(
            @RequestParam @PositiveOrZero BigDecimal amount,
            @PageableDefault(
                    size = 20,
                    sort = "id",
                    direction = Sort.Direction.ASC
            ) Pageable pageable
    ){
        return service.getTransactionsByAmount(amount, pageable);
    }

    @GetMapping("/fraud")
    public Page<TransactionResponseDto> getFraudTransactions
    (
            @RequestParam Boolean isFraud,
            @PageableDefault(
                    size = 20,
                    sort = "id",
                    direction = Sort.Direction.ASC
            ) Pageable pageable
    ){
        return service.getFraudTransactions(isFraud, pageable);
    }
    @GetMapping("/fraud/count")
    public Long countFraudTransactions(
            @RequestParam Boolean isFraud
    ){
        return service.countFraudTransactions(isFraud);
    }

    @GetMapping("/flagged-fraud")
    public Page<TransactionResponseDto> getFlaggedFraudTransactions(
            @RequestParam Boolean isFlaggedFraud,
            @PageableDefault(
                    size = 20,
                    sort = "id",
                    direction = Sort.Direction.ASC
            ) Pageable pageable
    ){
        return service.getFlaggedFraudTransactions(isFlaggedFraud, pageable);
    }

}
