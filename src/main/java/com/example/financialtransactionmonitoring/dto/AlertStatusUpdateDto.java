package com.example.financialtransactionmonitoring.dto;

import com.example.financialtransactionmonitoring.enums.AlertStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AlertStatusUpdateDto(
        @NotNull
        AlertStatus status,

        @Size(max = 1000)
        String reviewNote
) {
}
