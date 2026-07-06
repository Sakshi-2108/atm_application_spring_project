package com.verinite.atm_application.dto;

public class CustomerResponse {

    private Long customerId;
    private String customerName;
    private String mobile;
    private String email;

    // Default Constructor
    public CustomerResponse() {
    }

    // Parameterized Constructor
    public CustomerResponse(Long customerId, String customerName, String mobile, String email) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.mobile = mobile;
        this.email = email;
    }

    // Getter and Setter

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}