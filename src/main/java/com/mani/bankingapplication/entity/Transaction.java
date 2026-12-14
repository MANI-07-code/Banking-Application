package com.mani.bankingapplication.entity;

import com.mani.bankingapplication.enums.TransactionStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "transactions")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable = false,updatable = false)
    private UUID transactionId;

    @Column(nullable = false,unique = true,updatable = false,length = 50)
    private String transactionReference;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "from_account_id", nullable = false, updatable = false)
    private Account fromAccount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "to_account_id",nullable = false,updatable = false)
    private Account toAccount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "initiated_by",nullable = false,updatable = false)
    private Users initiatedBy;

    @NotNull
    @Positive
    @Digits(integer = 17,fraction = 2)
    @Column(nullable = false,precision = 19,scale = 2,updatable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 15)
    private TransactionStatus status;

    @Column(length = 255)
    private String description;

    @Column(length = 500)
    private String failureReason;

    @Column(nullable = false,updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate(){
        createdAt = LocalDateTime.now();

        if(status == null){
            status = TransactionStatus.PENDING;
        }
    }

    private LocalDateTime completedAt;
}
