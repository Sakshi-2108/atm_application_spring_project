package com.verinite.atm_application.controller;

import com.verinite.atm_application.dto.CustomerRequest;
import com.verinite.atm_application.dto.CustomerResponse;
import com.verinite.atm_application.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    // Create Customer
    @PostMapping
    public ResponseEntity<CustomerResponse> createCustomer(@RequestBody CustomerRequest request) {

        return ResponseEntity.ok(customerService.createCustomer(request));
    }

    // Get Customer By ID
    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable Long customerId) {

        return ResponseEntity.ok(customerService.getCustomerById(customerId));
    }

    // Get All Customers
    @GetMapping
    public ResponseEntity<List<CustomerResponse>> getAllCustomers() {

        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    // Update Customer
    @PutMapping("/{customerId}")
    public ResponseEntity<CustomerResponse> updateCustomer(
            @PathVariable Long customerId,
            @RequestBody CustomerRequest request) {

        return ResponseEntity.ok(customerService.updateCustomer(customerId, request));
    }

    // Delete Customer
    @DeleteMapping("/{customerId}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Long customerId) {

        return ResponseEntity.ok(customerService.deleteCustomer(customerId));
    }
}