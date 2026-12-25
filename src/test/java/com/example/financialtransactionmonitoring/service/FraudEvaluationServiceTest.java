package com.example.financialtransactionmonitoring.service;

import com.example.financialtransactionmonitoring.dto.FraudEvaluationDto;
import com.example.financialtransactionmonitoring.repository.TransactionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FraudEvaluationServiceTest {

    @Mock
    private TransactionRepository repository;

    @InjectMocks
    private FraudEvaluationService service;

    @Test
    void shouldCalculateEvaluationMetrics() {
        FraudEvaluationDto fraudEvaluationDto = new FraudEvaluationDto(
                3500L,
                10L,
                3068L,
                410L,
                12L,
                0.8794285714285714,
                0.023809523809523808,
                0.45454545454545453,
                0.04524886877828055,
                0.1178838412880966
        );
        when(repository.countByIsFraudTrueAndPredictedFraudTrue()).thenReturn(10L);
        when(repository.countByIsFraudFalseAndPredictedFraudFalse()).thenReturn(3068L);
        when(repository.countByIsFraudFalseAndPredictedFraudTrue()).thenReturn(410L);
        when(repository.countByIsFraudTrueAndPredictedFraudFalse()).thenReturn(12L);

        FraudEvaluationDto result = service.getEvaluateFraud();

        assertThat(result).isEqualTo(fraudEvaluationDto);

        verify(repository).countByIsFraudTrueAndPredictedFraudTrue();
        verify(repository).countByIsFraudFalseAndPredictedFraudFalse();
        verify(repository).countByIsFraudFalseAndPredictedFraudTrue();
        verify(repository).countByIsFraudTrueAndPredictedFraudFalse();
    }

    @Test
    void shouldHandleEmptyDatabase(){
        FraudEvaluationDto fraudEvaluationDto = new FraudEvaluationDto(
                0L,
                    0L,
                0L,
                0L,
                0L,
                0.0,
                0.0,
                0.0,
                0.0,
                0.0
        );

        when(repository.countByIsFraudTrueAndPredictedFraudTrue()).thenReturn(0L);
        when(repository.countByIsFraudFalseAndPredictedFraudFalse()).thenReturn(0L);
        when(repository.countByIsFraudFalseAndPredictedFraudTrue()).thenReturn(0L);
        when(repository.countByIsFraudTrueAndPredictedFraudFalse()).thenReturn(0L);

        FraudEvaluationDto result = service.getEvaluateFraud();

        assertThat(result).isEqualTo(fraudEvaluationDto);
    }

    @Test
    void shouldHandleNoPredictedFraud(){
        FraudEvaluationDto fraudEvaluationDto = new FraudEvaluationDto(
                3500L,
                0L,
                3478L,
                0L,
                22L,
                0.9937142857142857,
                0.0,
                0.0,
                0.0,
                0.0
        );
        when(repository.countByIsFraudTrueAndPredictedFraudTrue()).thenReturn(0L);
        when(repository.countByIsFraudFalseAndPredictedFraudFalse()).thenReturn(3478L);
        when(repository.countByIsFraudFalseAndPredictedFraudTrue()).thenReturn(0L);
        when(repository.countByIsFraudTrueAndPredictedFraudFalse()).thenReturn(22L);

        FraudEvaluationDto result = service.getEvaluateFraud();

        assertThat(result).isEqualTo(fraudEvaluationDto);
    }
}
