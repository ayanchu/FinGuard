package com.example.financialtransactionmonitoring.service;

import com.example.financialtransactionmonitoring.dto.TransactionRequestDto;
import com.example.financialtransactionmonitoring.dto.TransactionResponseDto;
import com.example.financialtransactionmonitoring.entity.Transaction;
import com.example.financialtransactionmonitoring.enums.TransactionType;
import com.example.financialtransactionmonitoring.exception.TransactionNotFoundException;
import com.example.financialtransactionmonitoring.mapper.TransactionMapper;
import com.example.financialtransactionmonitoring.repository.TransactionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class TransactionService {
    private final TransactionRepository repository;
    private final TransactionMapper mapper;


    public TransactionService(TransactionRepository repository, TransactionMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public TransactionResponseDto createTransaction(TransactionRequestDto dto) {
        Transaction tr = mapper.toEntity(dto);
        Transaction savedTransaction = repository.save(tr);
        return mapper.toResponseDto(savedTransaction);
    }

    public TransactionResponseDto getTransactionById(Long id){
        Transaction tr = repository.findById(id)
            .orElseThrow(() -> new TransactionNotFoundException(id));

        return mapper.toResponseDto(tr);
    }

    public Page<TransactionResponseDto> getAllTransactions(Pageable pageable){
        Page<Transaction> tr = repository.findAll(pageable);
        return tr.map(mapper::toResponseDto);
    }
    public Page<TransactionResponseDto> getTransactionsByType(TransactionType type, Pageable pageable){
        Page<Transaction> tr = repository.findAllByType(type, pageable);
        return tr.map(mapper::toResponseDto);
    }
    public Page<TransactionResponseDto> getTransactionsByAmount(BigDecimal des, Pageable pageable){
        Page<Transaction> tr = repository.findAllByAmountGreaterThanEqual(des, pageable);
        return tr.map(mapper::toResponseDto);
    }

    public Page<TransactionResponseDto> getFraudTransactions(Boolean isFraud,Pageable pageable){
        Page<Transaction> tr = repository.findAllByIsFraud(isFraud, pageable);
        return tr.map(mapper::toResponseDto);
    }

    public long countFraudTransactions(Boolean isFraud){
        return repository.countByIsFraud(isFraud);
    }

    public Page<TransactionResponseDto> getFlaggedFraudTransactions(Boolean isFlaggedFraud,Pageable pageable){
        Page<Transaction> tr = repository.findAllByIsFlaggedFraud(isFlaggedFraud, pageable);
        return tr.map(mapper::toResponseDto);
    }
}
