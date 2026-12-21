package com.example.financialtransactionmonitoring.dto;

import com.example.financialtransactionmonitoring.enums.ImportStatus;

public record ImportResponseDto(
        String filename,
        long totalRecords,
        long importedRecords,
        long failedRecords,
        long skippedRecords,
        long durationMs,
        ImportStatus status
) {
}
