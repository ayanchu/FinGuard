package com.example.financialtransactionmonitoring.mapper;

import com.example.financialtransactionmonitoring.dto.TransactionCsvDto;
import com.example.financialtransactionmonitoring.dto.TransactionRequestDto;
import com.example.financialtransactionmonitoring.dto.TransactionResponseDto;
import com.example.financialtransactionmonitoring.entity.Transaction;
import com.example.financialtransactionmonitoring.enums.TransactionType;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {
    public Transaction toEntity(TransactionRequestDto reqdto){
        return Transaction.builder()
                .step(reqdto.step())
                .type(reqdto.type())
                .amount(reqdto.amount())
                .nameOrig(reqdto.nameOrig())
                .newBalanceOrig(reqdto.newBalanceOrig())
                .oldBalanceOrig(reqdto.oldBalanceOrig())
                .nameDest(reqdto.nameDest())
                .newBalanceDest(reqdto.newBalanceDest())
                .oldBalanceDest(reqdto.oldBalanceDest())
                .build();
    };

    public TransactionResponseDto toResponseDto(Transaction tr){
        return new TransactionResponseDto(
                tr.getId(),
                tr.getNameOrig(),
                tr.getNameDest(),
                tr.getOldBalanceOrig(),
                tr.getNewBalanceOrig(),
                tr.getOldBalanceDest(),
                tr.getNewBalanceDest(),
                tr.getType(),
                tr.getStep(),
                tr.getAmount(),
                tr.getIsFraud(),
                tr.getIsFlaggedFraud(),
                tr.getRiskScore(),
                tr.getPredictedFraud(),
                tr.getRiskLevel()
        );
    }

    public Transaction fromCsv(TransactionCsvDto csvdto){
        if(csvdto.isFraud() == null || csvdto.isFraud() != 0 && csvdto.isFraud() != 1){
            throw new IllegalArgumentException("Invalid fraud value");
        }

        return Transaction.builder()
                .step(csvdto.step())
                .type(TransactionType.valueOf(csvdto.type().replace("-", "_")))
                .amount(csvdto.amount())
                .nameOrig(csvdto.nameOrig())
                .newBalanceOrig(csvdto.newBalanceOrig())
                .oldBalanceOrig(csvdto.oldBalanceOrig())
                .nameDest(csvdto.nameDest())
                .newBalanceDest(csvdto.newBalanceDest())
                .oldBalanceDest(csvdto.oldBalanceDest())
                .isFraud(csvdto.isFraud() == 1)
                .isFlaggedFraud(csvdto.isFlaggedFraud() == 1)
                .build();
    }
}
