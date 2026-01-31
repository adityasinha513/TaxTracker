package com.taxtracker.service;

import java.util.List;

import com.taxtracker.dto.request.TransactionFilterRequest;
import com.taxtracker.dto.response.TransactionDTO;

public interface TransactionService {

    List<TransactionDTO> getUserTransactions(
            Long userId,
            TransactionFilterRequest filter
    );
}