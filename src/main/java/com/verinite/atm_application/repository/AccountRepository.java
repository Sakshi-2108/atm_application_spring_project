package com.verinite.atm_application.repository;

import com.verinite.atm_application.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    // Find Account by Account Number
    Optional<Account> findByAccountNumber(String accountNumber);

    // Check duplicate Account Number
    boolean existsByAccountNumber(String accountNumber);

    // Get all accounts of a customer
    List<Account> findByCustomerCustomerId(Long customerId);

}