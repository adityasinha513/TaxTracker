package com.taxtracker.repository;

import java.util.List;


import org.springframework.data.repository.CrudRepository;

import com.taxtracker.entity.FormStatusHistory;

public interface FormStatusHistoryRepository extends CrudRepository<FormStatusHistory, Long> {

    List<FormStatusHistory> findByForm90cIdOrderByChangedAtAsc(Long formId);
}