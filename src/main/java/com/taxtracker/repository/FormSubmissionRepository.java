package com.taxtracker.repository;

import java.util.Optional;


import org.springframework.data.repository.CrudRepository;

import com.taxtracker.entity.FormSubmission;

public interface FormSubmissionRepository extends CrudRepository<FormSubmission, Long> {

    Optional<FormSubmission> findByForm90cId(Long formId);
}