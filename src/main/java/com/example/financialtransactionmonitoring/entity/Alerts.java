//package com.example.financialtransactionmonitoring.entity;
//
//import com.example.financialtransactionmonitoring.enums.RiskLevel;
//import jakarta.persistence.*;
//
//import java.time.LocalDateTime;
//
//@Entity
//public class Alerts {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer id;
//
//    private String reason;
//
//    private RiskLevel riskLevel;
//
//    private LocalDateTime createdDate = LocalDateTime.now();
//
//    private Boolean isResolved;
//
//    @ManyToOne
//    @JoinColumn(name = "transaction_id")
//    private Transaction transaction;
//}
