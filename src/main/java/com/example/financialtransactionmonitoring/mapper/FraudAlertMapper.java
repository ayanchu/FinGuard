package com.example.financialtransactionmonitoring.mapper;

import com.example.financialtransactionmonitoring.dto.FraudAlertResponseDto;
import com.example.financialtransactionmonitoring.entity.FraudAlert;
import org.springframework.stereotype.Component;

@Component
public class FraudAlertMapper {
    public FraudAlertResponseDto toResponseDto(FraudAlert alert){
        return new FraudAlertResponseDto(
                alert.getId(),
                alert.getTransaction().getId(),
                alert.getRiskScore(),
                alert.getRiskLevel(),
                alert.getStatus(),
                alert.getMessage(),
                alert.getCreatedAt(),
                alert.getReviewedAt(),
                alert.getReviewNote()
        );
    }

}
