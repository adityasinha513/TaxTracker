package com.taxtracker.service;

import org.springframework.stereotype.Service;

import com.taxtracker.dto.request.FormSaveRequest;
import com.taxtracker.dto.request.FormSubmitRequest;
import com.taxtracker.dto.response.FormResponse;
import com.taxtracker.entity.Form90c;
import com.taxtracker.entity.FormStatusHistory;
import com.taxtracker.entity.User;
import com.taxtracker.exception.CustomException;
import com.taxtracker.repository.Form90cRepository;
import com.taxtracker.repository.FormStatusHistoryRepository;
import com.taxtracker.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Form90cServiceImpl implements Form90cService {

    private final Form90cRepository formRepository;
    private final UserRepository userRepository;
    private final FormStatusHistoryRepository statusHistoryRepository;

    @Override
    public FormResponse saveDraft(Long userId, FormSaveRequest request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new CustomException("form.user.invalid"));

        Form90c form = formRepository
                .findByUserIdAndFinancialYearAndStatusNot(
                        userId,
                        request.getFinancialYear(),
                        "SUBMITTED"
                )
                .orElse(new Form90c());

        form.setUser(user);
        form.setFinancialYear(request.getFinancialYear());
        form.setStatus("DRAFT");

        formRepository.save(form);

        FormStatusHistory history = new FormStatusHistory();
        history.setForm90c(form);
        history.setStatus("DRAFT");
        statusHistoryRepository.save(history);

        FormResponse response = new FormResponse();
        response.setFormId(form.getId());
        response.setFinancialYear(form.getFinancialYear());
        response.setStatus(form.getStatus());
        response.setCreatedAt(form.getCreatedAt());
        response.setUserId(userId);

        return response;
    }

    @Override
    public FormResponse submitForm(Long userId, FormSubmitRequest request) {

        Form90c form = formRepository.findById(request.getFormId())
                .orElseThrow(() -> new CustomException("form.not.found"));

        if ("SUBMITTED".equals(form.getStatus())) {
            throw new CustomException("form.already.submitted");
        }

        form.setStatus("SUBMITTED");
        formRepository.save(form);

        FormStatusHistory history = new FormStatusHistory();
        history.setForm90c(form);
        history.setStatus("SUBMITTED");
        statusHistoryRepository.save(history);

        FormResponse response = new FormResponse();
        response.setFormId(form.getId());
        response.setFinancialYear(form.getFinancialYear());
        response.setStatus(form.getStatus());
        response.setCreatedAt(form.getCreatedAt());
        response.setUserId(userId);

        return response;
    }
}