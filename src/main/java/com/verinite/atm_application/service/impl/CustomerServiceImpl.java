package com.verinite.atm_application.service.impl;

import com.verinite.atm_application.dto.CustomerRequest;
import com.verinite.atm_application.dto.CustomerResponse;
import com.verinite.atm_application.entity.Customer;
import com.verinite.atm_application.repository.CustomerRepository;
import com.verinite.atm_application.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    // ==========================
    // Create Customer
    // ==========================
    @Override
    public CustomerResponse createCustomer(CustomerRequest request) {

        if (request.getCustomerName() == null || request.getCustomerName().trim().isEmpty()) {
            throw new RuntimeException("Customer Name is required");
        }

        if (request.getMobile() == null || request.getMobile().trim().isEmpty()) {
            throw new RuntimeException("Mobile Number is required");
        }

        if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
            throw new RuntimeException("Email is required");
        }

        if (customerRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        if (customerRepository.existsByMobile(request.getMobile())) {
            throw new RuntimeException("Mobile Number already exists");
        }

        Customer customer = Customer.builder()
                .customerName(request.getCustomerName())
                .mobile(request.getMobile())
                .email(request.getEmail())
                .createdAt(LocalDateTime.now())
                .build();

        Customer savedCustomer = customerRepository.save(customer);

        return mapToResponse(savedCustomer);
    }

    // ==========================
    // Get Customer By ID
    // ==========================
    @Override
    public CustomerResponse getCustomerById(Long customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer Not Found"));

        return mapToResponse(customer);
    }

    // ==========================
    // Get All Customers
    // ==========================
    @Override
    public List<CustomerResponse> getAllCustomers() {

        List<Customer> customers = customerRepository.findAll();

        return customers.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ==========================
    // Update Customer
    // ==========================
    @Override
    public CustomerResponse updateCustomer(Long customerId, CustomerRequest request) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer Not Found"));

        customer.setCustomerName(request.getCustomerName());
        customer.setMobile(request.getMobile());
        customer.setEmail(request.getEmail());

        Customer updatedCustomer = customerRepository.save(customer);

        return mapToResponse(updatedCustomer);
    }

    // ==========================
    // Delete Customer
    // ==========================
    @Override
    public String deleteCustomer(Long customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer Not Found"));

        customerRepository.delete(customer);

        return "Customer Deleted Successfully";
    }

    // ==========================
    // Common Method
    // ==========================
    private CustomerResponse mapToResponse(Customer customer) {

        CustomerResponse response = new CustomerResponse();

        response.setCustomerId(customer.getCustomerId());
        response.setCustomerName(customer.getCustomerName());
        response.setMobile(customer.getMobile());
        response.setEmail(customer.getEmail());

        return response;
    }
}