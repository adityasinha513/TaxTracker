package com.taxtracker.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;



@Data
@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate transactionDate;

    @NotNull
    private String organization;

    @Column(name = "transaction_type")
    private String transactionType;

    @NotNull
    private Double amount;
    @NotNull
    private Double taxAmount;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

}