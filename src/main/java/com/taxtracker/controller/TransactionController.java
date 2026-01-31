package com.taxtracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.taxtracker.dto.request.TransactionFilterRequest;
import com.taxtracker.dto.response.TransactionDTO;
import com.taxtracker.service.TransactionService;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/filter")
    public ResponseEntity<List<TransactionDTO>> getTransactions(
            @RequestParam Long userId,
            @RequestBody TransactionFilterRequest request
    ) {
        List<TransactionDTO> transactions =
                transactionService.getUserTransactions(userId, request);

        return new ResponseEntity<>(transactions, HttpStatus.OK);
    }
}