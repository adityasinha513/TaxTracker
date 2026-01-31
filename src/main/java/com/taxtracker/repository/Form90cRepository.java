package com.taxtracker.repository;

import java.util.Optional;


import org.springframework.data.repository.CrudRepository;

import com.taxtracker.entity.Form90c;

public interface Form90cRepository extends CrudRepository<Form90c, Long> {

    Optional<Form90c> findByUserIdAndFinancialYearAndStatusNot(
        Long userId,
        String financialYear,
        String status
    );
}