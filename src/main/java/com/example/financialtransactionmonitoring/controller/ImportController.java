package com.example.financialtransactionmonitoring.controller;

import com.example.financialtransactionmonitoring.dto.ImportResponseDto;
import com.example.financialtransactionmonitoring.service.CsvImportService;
import jakarta.validation.constraints.Positive;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1/import")
public class ImportController {
    CsvImportService csvImportService;

    public ImportController(CsvImportService csvImportService) {
        this.csvImportService = csvImportService;
    }

    @PostMapping("/csv")
    public ImportResponseDto importCsv(
            @RequestParam @Positive Integer limit
    ) throws IOException {
        return csvImportService.readCsv(limit);
    }
}
