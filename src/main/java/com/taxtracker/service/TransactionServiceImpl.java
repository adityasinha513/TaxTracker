package com.taxtracker.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.taxtracker.dto.request.TransactionFilterRequest;
import com.taxtracker.dto.response.TransactionDTO;
import com.taxtracker.entity.Transaction;
import com.taxtracker.repository.TransactionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    @Override
    public List<TransactionDTO> getUserTransactions(
            Long userId,
            TransactionFilterRequest filter) {

        int year = Integer.parseInt(filter.getFinancialYear().substring(0, 4));

        List<Transaction> transactions;

        if (filter.getMonth() != null) {
            transactions = transactionRepository
                    .findUserTransactionsByMonth(
                            userId,
                            filter.getMonth(),
                            year
                    );
        } else {
            LocalDate start = LocalDate.of(year, 4, 1);
            LocalDate end = LocalDate.of(year + 1, 3, 31);

            transactions = transactionRepository
                    .findUserTransactionsForYear(userId, start, end);
        }

        return transactions.stream().map(tx -> {
            TransactionDTO dto = new TransactionDTO();
            dto.setId(tx.getId());
            dto.setTransactionDate(tx.getTransactionDate().toString());
            dto.setOrganization(tx.getOrganization());
            dto.setTransactionType(tx.getTransactionType());
            dto.setAmount(tx.getAmount().doubleValue());
            dto.setTaxAmount(tx.getTaxAmount().doubleValue());
            return dto;
        }).toList();
    }
}