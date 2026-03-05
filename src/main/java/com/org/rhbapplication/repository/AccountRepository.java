package com.org.rhbapplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.org.rhbapplication.model.Account;

@Repository
public interface AccountRepository extends JpaRepository<Account, String> {

	Account findByAccNumber(Long accNumber);

	void deleteByAccNumber(Long accNumber);

}
