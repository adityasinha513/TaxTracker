package com.taxtracker.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.taxtracker.dto.response.DocumentResponse;
import com.taxtracker.dto.response.SubmissionResponse;
import com.taxtracker.entity.Form90c;
import com.taxtracker.entity.FormSubmission;
import com.taxtracker.entity.UploadedDocument;
import com.taxtracker.exception.CustomException;
import com.taxtracker.repository.Form90cRepository;
import com.taxtracker.repository.FormSubmissionRepository;
import com.taxtracker.repository.UploadedDocumentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SubmissionServiceImpl implements SubmissionService {

    private final Form90cRepository formRepository;
    private final FormSubmissionRepository submissionRepository;
    private final UploadedDocumentRepository documentRepository;

    @Override
    public SubmissionResponse createSubmission(Long formId) {

        Form90c form = formRepository.findById(formId)
                .orElseThrow(() -> new CustomException("submission.form.not.found"));

        if (!"SUBMITTED".equals(form.getStatus())) {
            throw new CustomException("submission.form.not.submitted");
        }

        if (submissionRepository.findByForm90cId(formId).isPresent()) {
            throw new CustomException("submission.already.exists");
        }

        FormSubmission submission = new FormSubmission();
        submission.setForm90c(form);
        submission.setStatus("SUBMITTED");

        submissionRepository.save(submission);

        return buildResponse(submission);
    }

    @Override
    public SubmissionResponse getSubmission(Long formId) {

        FormSubmission submission = submissionRepository
                .findByForm90cId(formId)
                .orElseThrow(() -> new CustomException("submission.not.found"));

        return buildResponse(submission);
    }

    private SubmissionResponse buildResponse(FormSubmission submission) {

        List<UploadedDocument> documents =
                documentRepository.findByFormSubmissionId(submission.getId());

        SubmissionResponse response = new SubmissionResponse();
        response.setSubmissionId(submission.getId());
        response.setStatus(submission.getStatus());
        response.setSubmittedAt(submission.getSubmittedAt());
        response.setFormId(submission.getForm90c().getId());

        List<DocumentResponse> docResponses = documents.stream().map(doc -> {
            DocumentResponse d = new DocumentResponse();
            d.setId(doc.getId());
            d.setFileName(doc.getFileName());
            d.setFileType(doc.getFileType());
            d.setFileSize(doc.getFileSize());
            d.setUploadedAt(doc.getUploadedAt());
            d.setFormSubmissionId(submission.getId());
            return d;
        }).toList();

        response.setDocuments(docResponses);
        return response;
    }
}