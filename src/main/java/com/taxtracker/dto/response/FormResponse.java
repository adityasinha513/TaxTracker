package com.taxtracker.dto.response;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class FormResponse {

    private Long formId;
    private String financialYear;
    private String status;
    private LocalDateTime createdAt;
    private Long userId;

}