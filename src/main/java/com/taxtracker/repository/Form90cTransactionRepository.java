package com.taxtracker.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.taxtracker.entity.Form90cTransaction;

public interface Form90cTransactionRepository extends CrudRepository<Form90cTransaction, Long> {

    List<Form90cTransaction> findByForm90cId(Long formId);
}