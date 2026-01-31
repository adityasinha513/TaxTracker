package com.taxtracker.validator;

import com.taxtracker.dto.request.FormSaveRequest;
import com.taxtracker.exception.CustomException;

public class Form90cValidator {

    private Form90cValidator() {}

    public static void validateSave(FormSaveRequest request) {

        if (request.getFinancialYear() == null ||
            request.getFinancialYear().isBlank()) {
            throw new CustomException("form.financial.year.required");
        }

        if (request.getTransactions() == null ||
            request.getTransactions().isEmpty()) {
            throw new CustomException("form.transactions.required");
        }
    }
}