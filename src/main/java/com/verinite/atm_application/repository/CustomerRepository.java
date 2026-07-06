package com.verinite.atm_application.repository;

import com.verinite.atm_application.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // Find customer by Customer ID
    Optional<Customer> findByCustomerId(Long customerId);

    // Find customer by Email
    Optional<Customer> findByEmail(String email);

    // Find customer by Mobile
    Optional<Customer> findByMobile(String mobile);

    // Check duplicate Email
    boolean existsByEmail(String email);

    // Check duplicate Mobile
    boolean existsByMobile(String mobile);
}