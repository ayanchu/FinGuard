package com.example.financialtransactionmonitoring.controller;

import com.example.financialtransactionmonitoring.dto.AlertStatusUpdateDto;
import com.example.financialtransactionmonitoring.dto.FraudAlertResponseDto;
import com.example.financialtransactionmonitoring.enums.AlertStatus;
import com.example.financialtransactionmonitoring.enums.RiskLevel;
import com.example.financialtransactionmonitoring.service.FraudAlertService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/alerts")
public class FraudAlertController {
    private final FraudAlertService service;

    public FraudAlertController(FraudAlertService service) {
        this.service = service;
    }

    @Tag(name = "get")
    @GetMapping
    public Page<FraudAlertResponseDto> getAlerts(
            @PageableDefault(
                    size = 20,
                    sort = "id",
                    direction = Sort.Direction.ASC
            ) Pageable pageable
    ) {
        return service.getAllAlerts(pageable);
    }

    @GetMapping("/{id}")
    public FraudAlertResponseDto getAlertById(@PathVariable @Positive Long id) {
        return service.getAlertById(id);
    }

    @GetMapping("/status")
    public Page<FraudAlertResponseDto> getAlertsByStatus(
            @RequestParam AlertStatus status,
            @PageableDefault(
                    size = 20,
                    sort = "id",
                    direction = Sort.Direction.ASC
            ) Pageable pageable
    ) {
        return service.getAlertsByStatus(pageable, status);
    }

    @GetMapping("/level")
    public Page<FraudAlertResponseDto> getAlertsByRiskLevel(
            @RequestParam RiskLevel level,
            @PageableDefault(
                    size = 20,
                    sort = "id",
                    direction = Sort.Direction.ASC
            ) Pageable pageable
    ) {
        return service.getAlertsByRisk(pageable, level);
    }

    @GetMapping("/status/count")
    public Long getAlertsByStatusCount(
            @RequestParam AlertStatus status
    ) {
        return service.countByStatus(status);
    }


    @GetMapping("/status/level")
    public Long getAlertsByRiskLevelCount(
            @RequestParam RiskLevel level
    ) {
        return service.countByRisk(level);
    }

    @Tag(name = "patch")
    @PatchMapping("/{id}/status")
    public FraudAlertResponseDto update(
            @PathVariable @Positive Long id,
            @Valid @RequestBody AlertStatusUpdateDto dto
    ) {
        return service.updateAlertStatus(id, dto);
    }
}
