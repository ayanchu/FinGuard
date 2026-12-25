package com.example.financialtransactionmonitoring.service;


import com.example.financialtransactionmonitoring.dto.FraudStatisticsDto;
import com.example.financialtransactionmonitoring.enums.RiskLevel;
import com.example.financialtransactionmonitoring.repository.TransactionRepository;
import jakarta.validation.constraints.Null;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)

public class FraudStatisticsServiceTest {

    @Mock
    private TransactionRepository repository;

    @InjectMocks
    private FraudStatisticsService service;

    @Test
    void shouldReturnFraudStatistics(){
        FraudStatisticsDto dto = new FraudStatisticsDto(
                500L,
                500L,
                4L,
                85L,
                21.67,
                324L,
                91L,
                70L,
                15L
        );

        when(repository.count()).thenReturn(500L);
        when(repository.countByPredictedFraudIsNotNull()).thenReturn(500L);
        when(repository.countByIsFraudTrue()).thenReturn(4L);
        when(repository.countByPredictedFraudTrue()).thenReturn(85L);
        when(repository.calculateAverageRiskScore()).thenReturn(21.67);
        when(repository.countByRiskLevel(RiskLevel.LOW)).thenReturn(324L);
        when(repository.countByRiskLevel(RiskLevel.MEDIUM)).thenReturn(91L);
        when(repository.countByRiskLevel(RiskLevel.HIGH)).thenReturn(70L);
        when(repository.countByRiskLevel(RiskLevel.CRITICAL)).thenReturn(15L);

        FraudStatisticsDto resp = service.getFraudStatistics();

        assertThat(resp).isEqualTo(dto);

        verify(repository).count();
        verify(repository).countByPredictedFraudIsNotNull();
        verify(repository).countByIsFraudTrue();
        verify(repository).countByPredictedFraudTrue();
        verify(repository).calculateAverageRiskScore();
        verify(repository).countByRiskLevel(RiskLevel.LOW);
        verify(repository).countByRiskLevel(RiskLevel.MEDIUM);
        verify(repository).countByRiskLevel(RiskLevel.HIGH);
        verify(repository).countByRiskLevel(RiskLevel.CRITICAL);
    }

    @Test
    void shouldReturnZeroWhenDatabaseIsEmpty(){
        FraudStatisticsDto dto = new FraudStatisticsDto(
                0L,
                0L,
                0L,
                0L,
                0.0,
                0L,
                0L,
                0L,
                0L
        );

        when(repository.calculateAverageRiskScore()).thenReturn(null);

        FraudStatisticsDto resp = service.getFraudStatistics();

        assertThat(resp).isNotNull();
        assertThat(resp).isEqualTo(dto);
    }

}
