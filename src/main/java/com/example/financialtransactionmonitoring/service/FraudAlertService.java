package com.example.financialtransactionmonitoring.service;

import com.example.financialtransactionmonitoring.dto.AlertStatusUpdateDto;
import com.example.financialtransactionmonitoring.dto.FraudAlertResponseDto;
import com.example.financialtransactionmonitoring.entity.FraudAlert;
import com.example.financialtransactionmonitoring.entity.Transaction;
import com.example.financialtransactionmonitoring.enums.AlertStatus;
import com.example.financialtransactionmonitoring.enums.RiskLevel;
import com.example.financialtransactionmonitoring.exception.AlertNotFoundException;
import com.example.financialtransactionmonitoring.mapper.FraudAlertMapper;
import com.example.financialtransactionmonitoring.repository.FraudAlertRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.beans.Transient;
import java.time.Instant;

@Service
public class FraudAlertService {
    private final FraudAlertRepository repository;
    private final FraudAlertMapper mapper;

    public FraudAlertService(FraudAlertRepository repository, FraudAlertMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public FraudAlertResponseDto getAlertById(Long id){
        FraudAlert alert = repository.findById(id).orElseThrow(() -> new AlertNotFoundException(id));
        return mapper.toResponseDto(alert);
    }

    public Page<FraudAlertResponseDto> getAllAlerts(Pageable pageable){
        return repository.findAll(pageable).map(mapper::toResponseDto);
    }


    public Page<FraudAlertResponseDto> getAlertsByStatus(Pageable pageable, AlertStatus status){
        return repository.findAllByStatus(status, pageable).map(mapper::toResponseDto);
    }

    public Page<FraudAlertResponseDto> getAlertsByRisk(Pageable pageable, RiskLevel level){
        return repository.findAllByRiskLevel(level, pageable).map(mapper::toResponseDto);
    }

    public long countByStatus(AlertStatus status){
        return repository.countByStatus(status);
    }

    public long countByRisk(RiskLevel level){
        return repository.countByRiskLevel(level);
    }

    @Transactional
    public void createAlert(Transaction transaction){
        if (transaction.getId() == null) {
            throw new IllegalArgumentException(
                    "Transaction must be saved before creating an alert"
            );
        }

        if (!Boolean.TRUE.equals(transaction.getPredictedFraud())) {
            return;
        }

        if (repository.existsByTransactionId(transaction.getId())) {
            return;
        }

        FraudAlert alert = FraudAlert.builder()
                .transaction(transaction)
                .riskScore(transaction.getRiskScore())
                .riskLevel(transaction.getRiskLevel())
                .status(AlertStatus.NEW)
                .message("Suspicious transaction detected")
                .build();

        repository.save(alert);
    }

    @Transactional
    public FraudAlertResponseDto updateAlertStatus(Long id, AlertStatusUpdateDto dto){
        FraudAlert alert = repository.findById(id).orElseThrow(() -> new AlertNotFoundException(id));
        alert.setStatus(dto.status());
        alert.setReviewNote(dto.reviewNote());

        if (dto.status() == AlertStatus.CONFIRMED_FRAUD
                || dto.status() == AlertStatus.FALSE_POSITIVE) {
            alert.setReviewedAt(Instant.now());
        } else {
            alert.setReviewedAt(null);
        }

        return mapper.toResponseDto(repository.save(alert));
    }
}
