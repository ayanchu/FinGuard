package com.example.financialtransactionmonitoring.controller;

import com.example.financialtransactionmonitoring.dto.TransactionRequestDto;
import com.example.financialtransactionmonitoring.dto.TransactionResponseDto;
import com.example.financialtransactionmonitoring.enums.TransactionType;
import com.example.financialtransactionmonitoring.service.TransactionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.*;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.List;

import static org.hamcrest.Matchers.nullValue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(TransactionController.class)
public class TransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private TransactionService service;

    private TransactionRequestDto dto;
    private TransactionResponseDto responseDto;

    @BeforeEach
    void setUp(){
        dto = new TransactionRequestDto(
                10,
                TransactionType.TRANSFER,
                new BigDecimal("500"),
                "C123",
                new BigDecimal("1000"),
                new BigDecimal("500"),
                "C456",
                new BigDecimal("200"),
                new BigDecimal("700")
        );

        responseDto = new TransactionResponseDto(
                1L,                         // id
                "C123",                     // nameOrig
                "C456",                     // nameDest
                new BigDecimal("1000"),     // oldBalanceOrig
                new BigDecimal("500"),      // newBalanceOrig
                new BigDecimal("200"),      // oldBalanceDest
                new BigDecimal("700"),      // newBalanceDest
                TransactionType.TRANSFER,   // type
                10,                         // step
                new BigDecimal("500"),      // amount
                null,                       // isFraud
                null,                           //isFlaggedFraud
                null,                       // riskScore
                null,                       // predictedFraud
                null    )         ;           // riskLevel
    }


    @Test
    void testCreateTransactions() throws Exception {
        when(service.createTransaction(dto)).thenReturn(responseDto);

        mockMvc.perform(post("/api/v1/transactions")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nameOrig").value("C123"))
                .andExpect(jsonPath("$.nameDest").value("C456"))
                .andExpect(jsonPath("$.oldBalanceOrig").value(1000))
                .andExpect(jsonPath("$.newBalanceOrig").value(500))
                .andExpect(jsonPath("$.oldBalanceDest").value(200))
                .andExpect(jsonPath("$.newBalanceDest").value(700))
                .andExpect(jsonPath("$.type").value("TRANSFER"))
                .andExpect(jsonPath("$.step").value(10))
                .andExpect(jsonPath("$.amount").value(500))
                .andExpect(jsonPath("$.isFraud").value(nullValue()))
                .andExpect(jsonPath("$.isFlaggedFraud").value(nullValue()))
                .andExpect(jsonPath("$.riskScore").value(nullValue()))
                .andExpect(jsonPath("$.predictedFraud").value(nullValue()))
                .andExpect(jsonPath("$.riskLevel").value(nullValue()));

        verify(service).createTransaction(dto);
    }

    @Test
    void testGetAllTransactions() throws Exception {
        Pageable pageable = PageRequest.of(
                0, 20, Sort.by("id").ascending()
        );
        Page<TransactionResponseDto> page = new PageImpl<>(
                List.of(responseDto),
                pageable,
                1
        );
        when(service.getAllTransactions(pageable)).thenReturn(page);

        mockMvc.perform(get("/api/v1/transactions")
                        .param("page", "0")
                        .param("size", "20")
                        .param("sort", "id,asc"))

                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON))

                // Transaction fields
                .andExpect(jsonPath("$.content[0].id").value(1))
                .andExpect(jsonPath("$.content[0].nameOrig").value("C123"))
                .andExpect(jsonPath("$.content[0].nameDest").value("C456"))
                .andExpect(jsonPath("$.content[0].oldBalanceOrig").value(1000))
                .andExpect(jsonPath("$.content[0].newBalanceOrig").value(500))
                .andExpect(jsonPath("$.content[0].oldBalanceDest").value(200))
                .andExpect(jsonPath("$.content[0].newBalanceDest").value(700))
                .andExpect(jsonPath("$.content[0].type").value("TRANSFER"))
                .andExpect(jsonPath("$.content[0].step").value(10))
                .andExpect(jsonPath("$.content[0].amount").value(500))
                .andExpect(jsonPath("$.content[0].isFraud").value(nullValue()))
                .andExpect(jsonPath("$.content[0].riskScore").value(nullValue()))
                .andExpect(jsonPath("$.content[0].predictedFraud").value(nullValue()))
                .andExpect(jsonPath("$.content[0].riskLevel").value(nullValue()))

                // Pagination
                .andExpect(jsonPath("$.content.length()").value(1))
                .andExpect(jsonPath("$.totalElements").value(1))
                .andExpect(jsonPath("$.totalPages").value(1))
                .andExpect(jsonPath("$.size").value(20))
                .andExpect(jsonPath("$.number").value(0))
                .andExpect(jsonPath("$.numberOfElements").value(1))
                .andExpect(jsonPath("$.first").value(true))
                .andExpect(jsonPath("$.last").value(true))
                .andExpect(jsonPath("$.empty").value(false));

        // Verify
        verify(service).getAllTransactions(pageable);
    }

}
