package com.taxtracker.dto.response;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class DocumentResponse {

    private Long id;
    private String fileName;
    private String fileType;
    private Long fileSize;
    private LocalDateTime uploadedAt;
    private Long formSubmissionId;

    
}