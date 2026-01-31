package com.taxtracker.dto.request;

import java.util.List;

import com.taxtracker.dto.response.TransactionDTO;

import lombok.Data;

@Data
public class FormSaveRequest {

    private String financialYear;
    private List<TransactionDTO> transactions;
}