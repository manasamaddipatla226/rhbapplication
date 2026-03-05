package com.org.rhbapplication.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.org.rhbapplication.model.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

	// Sample join query
	@Query("SELECT t FROM Transaction t JOIN t.account a WHERE a.accNumber = :accNumber")
	List<Transaction> findTransactionsByAccNumber(Long accNumber);

}
