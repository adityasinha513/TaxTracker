package com.taxtracker.dto.response;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class SubmissionResponse {

    private Long submissionId;
    private String status;
    private LocalDateTime submittedAt;
    private Long formId;

    // Optional but useful for UI
    private List<DocumentResponse> documents;

   
}