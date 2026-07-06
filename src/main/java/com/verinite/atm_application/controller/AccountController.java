package com.verinite.atm_application.controller;

import com.verinite.atm_application.dto.AccountRequest;
import com.verinite.atm_application.dto.AccountResponse;
import com.verinite.atm_application.dto.DepositRequest;
import com.verinite.atm_application.dto.WithdrawRequest;
import com.verinite.atm_application.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    // Create Account
    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(@RequestBody AccountRequest request) {

        return ResponseEntity.ok(accountService.createAccount(request));
    }

    // Get Account By Account Number
    @GetMapping("/{accountNumber}")
    public ResponseEntity<AccountResponse> getAccountByNumber(@PathVariable String accountNumber) {

        return ResponseEntity.ok(accountService.getAccountByNumber(accountNumber));
    }

    // Get All Accounts By Customer Id
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<AccountResponse>> getAccountsByCustomer(@PathVariable Long customerId) {

        return ResponseEntity.ok(accountService.getAccountsByCustomer(customerId));
    }

    @PostMapping("/deposit")
    public ResponseEntity<AccountResponse> deposit(@RequestBody DepositRequest request) {

        return ResponseEntity.ok(accountService.deposit(request));
    }

    @PostMapping("/withdraw")
    public ResponseEntity<AccountResponse> withdraw(@RequestBody WithdrawRequest request) {

        return ResponseEntity.ok(accountService.withdraw(request));
    }

}