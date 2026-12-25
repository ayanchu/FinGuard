package com.example.financialtransactionmonitoring.entity;

import com.example.financialtransactionmonitoring.enums.RiskLevel;
import com.example.financialtransactionmonitoring.enums.TransactionType;
import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(
        name = "transactions",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_transaction_source",
                columnNames = {"source_file_id", "source_row_number"}
        )
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer step;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionType type;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private String nameOrig;

    @Column(precision = 19, scale = 2)
    private BigDecimal oldBalanceOrig;

    @Column(precision = 19, scale = 2)
    private BigDecimal newBalanceOrig;

    @Column(nullable = false)
    private String nameDest;

    @Column(precision = 19, scale = 2)
    private BigDecimal oldBalanceDest;

    @Column(precision = 19, scale = 2)
    private BigDecimal newBalanceDest;

    @Column(nullable = true)
    private Boolean isFraud;

    @Column(nullable = true)
    private Boolean isFlaggedFraud;

    private Integer riskScore;

    private Boolean predictedFraud;

    @Enumerated(EnumType.STRING)
    private RiskLevel riskLevel;

    @ElementCollection
    @CollectionTable(
            name = "transaction_matched_rules",
            joinColumns = @JoinColumn(name = "transaction_id")
    )
    @Column(name = "rule_name")
    private List<String> matchedRules;

    @Column(name = "source_file_id")
    private String sourceFileId;

    @Column(name = "source_row_number")
    private Long sourceRowNumber;

//    @OneToMany(mappedBy = "transaction")
//    private List<Alerts> alerts;
}
