package com.taxtracker.dto.response;



import lombok.Data;

@Data
public class TransactionDTO {

    private Long id;
    private String transactionDate;
    private String organization;
    private String transactionType;
    private Double amount;
    private Double taxAmount;
}