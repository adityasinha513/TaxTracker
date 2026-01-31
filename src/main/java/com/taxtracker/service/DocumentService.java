package com.taxtracker.service;

import com.taxtracker.dto.response.DocumentResponse;

public interface DocumentService {

    DocumentResponse uploadDocument(
            Long submissionId,
            String fileName,
            String fileType,
            Long fileSize
    );
}