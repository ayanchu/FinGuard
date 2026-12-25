package com.example.financialtransactionmonitoring.controller;

import com.example.financialtransactionmonitoring.dto.FraudEvaluationDto;
import com.example.financialtransactionmonitoring.dto.FraudStatisticsDto;
import com.example.financialtransactionmonitoring.service.FraudEvaluationService;
import com.example.financialtransactionmonitoring.service.FraudStatisticsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/statistics")
public class FraudStatisticsController {
    private final FraudStatisticsService serviceSt;
    private final FraudEvaluationService serviceEv;

    public FraudStatisticsController(FraudStatisticsService service, FraudEvaluationService serviceEv) {
        this.serviceSt = service;
        this.serviceEv = serviceEv;
    }

    @GetMapping("/fraud")
    public FraudStatisticsDto getFraudStatistics() {
        return serviceSt.getFraudStatistics();
    }

    @GetMapping("/evaluation")
    public FraudEvaluationDto getFraudEvaluation() {
        return serviceEv.getEvaluateFraud();
    }
}
