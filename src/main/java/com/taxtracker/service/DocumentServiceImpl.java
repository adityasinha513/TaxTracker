package com.taxtracker.service;

import org.springframework.stereotype.Service;

import com.taxtracker.dto.response.DocumentResponse;
import com.taxtracker.entity.FormSubmission;
import com.taxtracker.entity.UploadedDocument;
import com.taxtracker.exception.CustomException;
import com.taxtracker.repository.FormSubmissionRepository;
import com.taxtracker.repository.UploadedDocumentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DocumentServiceImpl implements DocumentService {

    private final UploadedDocumentRepository documentRepository;
    private final FormSubmissionRepository submissionRepository;

    @Override
    public DocumentResponse uploadDocument(
            Long submissionId,
            String fileName,
            String fileType,
            Long fileSize) {

        FormSubmission submission = submissionRepository
                .findById(submissionId)
                .orElseThrow(() -> new CustomException("document.submission.not.found"));

        UploadedDocument document = new UploadedDocument();
        document.setFileName(fileName);
        document.setFileType(fileType);
        document.setFileSize(fileSize);
        document.setFormSubmission(submission);

        documentRepository.save(document);

        DocumentResponse response = new DocumentResponse();
        response.setId(document.getId());
        response.setFileName(document.getFileName());
        response.setFileType(document.getFileType());
        response.setFileSize(document.getFileSize());
        response.setUploadedAt(document.getUploadedAt());
        response.setFormSubmissionId(submissionId);

        return response;
    }
}