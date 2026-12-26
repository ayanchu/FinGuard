package com.example.financialtransactionmonitoring.repository;

import com.example.financialtransactionmonitoring.entity.FraudAlert;
import com.example.financialtransactionmonitoring.enums.AlertStatus;
import com.example.financialtransactionmonitoring.enums.RiskLevel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


public interface FraudAlertRepository extends JpaRepository<FraudAlert, Long> {
    boolean existsByTransactionId(Long id);
    Page<FraudAlert> findAllByStatus(AlertStatus status, Pageable pageable);
    Page<FraudAlert> findAllByRiskLevel(RiskLevel level, Pageable pageable);
    long countByStatus(AlertStatus status);
    long countByRiskLevel(RiskLevel level);
}
