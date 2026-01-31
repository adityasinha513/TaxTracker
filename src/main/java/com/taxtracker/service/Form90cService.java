package com.taxtracker.service;

import com.taxtracker.dto.request.FormSaveRequest;
import com.taxtracker.dto.request.FormSubmitRequest;
import com.taxtracker.dto.response.FormResponse;

public interface Form90cService {

    FormResponse saveDraft(Long userId, FormSaveRequest request);

    FormResponse submitForm(Long userId, FormSubmitRequest request);
}