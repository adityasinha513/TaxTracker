package com.taxtracker.repository;

import java.time.LocalDate;
import java.util.List;


import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.taxtracker.entity.Transaction;

public interface TransactionRepository extends CrudRepository<Transaction, Long> {

    @Query("""
        SELECT t FROM Transaction t
        WHERE t.user.id = :userId
        AND t.transactionDate BETWEEN :startDate AND :endDate
    """)
    List<Transaction> findUserTransactionsForYear(
        @Param("userId") Long userId,
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate
    );

    @Query("""
        SELECT t FROM Transaction t
        WHERE t.user.id = :userId
        AND MONTH(t.transactionDate) = :month
        AND YEAR(t.transactionDate) = :year
    """)
    List<Transaction> findUserTransactionsByMonth(
        @Param("userId") Long userId,
        @Param("month") int month,
        @Param("year") int year
    );
	
//	@Query("""
//		    SELECT t FROM Transaction t
//		    WHERE t.user.id = :userId
//		""")
//		List<Transaction> findByUserId(@Param("userId") Long userId);
	
}