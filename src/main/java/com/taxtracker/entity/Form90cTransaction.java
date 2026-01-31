package com.taxtracker.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "form_90c_transactions")
public class Form90cTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_90c_id")
    private Form90c form90c;

    @ManyToOne
    @JoinColumn(name = "transaction_id")
    private Transaction transaction;

   
}