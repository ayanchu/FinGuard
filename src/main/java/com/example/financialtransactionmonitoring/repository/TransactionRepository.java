package com.example.financialtransactionmonitoring.repository;

import com.example.financialtransactionmonitoring.entity.Transaction;
import com.example.financialtransactionmonitoring.enums.TransactionType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    Page<Transaction> findAllByType(TransactionType type, Pageable pageable);
    Page<Transaction> findAllByIsFraud(boolean isFraud, Pageable pageable);
    Page<Transaction> findAllByIsFlaggedFraud(boolean isFlaggedFraud, Pageable pageable);
    List<Transaction> findAllByNameOrig(String name);
    List<Transaction> findAllByNameDest(String name);
    Page<Transaction> findAllByAmountGreaterThanEqual(BigDecimal amount, Pageable pageable);
    List<Transaction> findAllByStepBetween(Integer start, Integer end);
    Long countByIsFraud(Boolean isFraud);
    Long countByIsFlaggedFraud(Boolean isFlaggedFraud);
    Boolean existsBySourceFileIdAndSourceRowNumber(String sourceFileId, Long sourceRowNumber);
}
