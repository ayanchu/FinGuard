package com.example.financialtransactionmonitoring.dto;

import com.example.financialtransactionmonitoring.enums.TransactionType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record TransactionRequestDto (
    @Min(1)
    @Max(700)
    @NotNull
    Integer step,

    @NotNull
    TransactionType type,

    @PositiveOrZero
    @NotNull
    BigDecimal amount,

    @NotBlank
    String nameOrig,

    @NotNull
    @PositiveOrZero
    BigDecimal oldBalanceOrig,

    @NotNull
    @PositiveOrZero
    BigDecimal newBalanceOrig,

    @NotBlank
    String nameDest,

    @NotNull
    @PositiveOrZero
    BigDecimal oldBalanceDest,

    @NotNull
    @PositiveOrZero
    BigDecimal newBalanceDest
){}
