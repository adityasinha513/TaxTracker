package com.taxtracker.service;

import com.taxtracker.dto.response.SubmissionResponse;

public interface SubmissionService {

    SubmissionResponse createSubmission(Long formId);

    SubmissionResponse getSubmission(Long formId);
}