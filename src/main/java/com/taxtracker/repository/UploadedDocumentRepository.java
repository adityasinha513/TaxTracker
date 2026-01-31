package com.taxtracker.repository;

import java.util.List;


import org.springframework.data.repository.CrudRepository;

import com.taxtracker.entity.UploadedDocument;

public interface UploadedDocumentRepository extends CrudRepository<UploadedDocument, Long> {

    List<UploadedDocument> findByFormSubmissionId(Long submissionId);
}