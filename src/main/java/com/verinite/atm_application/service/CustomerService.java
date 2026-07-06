package com.verinite.atm_application.service;

import com.verinite.atm_application.dto.CustomerRequest;
import com.verinite.atm_application.dto.CustomerResponse;

import java.util.List;

public interface CustomerService {

    CustomerResponse createCustomer(CustomerRequest request);

    CustomerResponse getCustomerById(Long customerId);

    List<CustomerResponse> getAllCustomers();

    CustomerResponse updateCustomer(Long customerId, CustomerRequest request);

    String deleteCustomer(Long customerId);

}