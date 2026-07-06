package com.verinite.atm_application.service.impl;

import com.verinite.atm_application.dto.AccountRequest;
import com.verinite.atm_application.dto.AccountResponse;
import com.verinite.atm_application.dto.DepositRequest;
import com.verinite.atm_application.dto.WithdrawRequest;
import com.verinite.atm_application.entity.Account;
import com.verinite.atm_application.entity.Customer;
import com.verinite.atm_application.repository.AccountRepository;
import com.verinite.atm_application.repository.CustomerRepository;
import com.verinite.atm_application.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    @Override
    public AccountResponse createAccount(AccountRequest request) {

        // Check Customer Exists
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer Not Found"));

        // Generate Account Number
        String accountNumber = generateAccountNumber();

        // Create Account
        Account account = Account.builder()
                .accountNumber(accountNumber)
                .customer(customer)
                .accountType(request.getAccountType())
                .balance(request.getOpeningBalance())
                .status("ACTIVE")
                .createdAt(LocalDateTime.now())
                .build();

        Account savedAccount = accountRepository.save(account);

        return convertToResponse(savedAccount);
    }

    @Override
    public AccountResponse getAccountByNumber(String accountNumber) {

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account Not Found"));

        return convertToResponse(account);
    }

    @Override
    public List<AccountResponse> getAccountsByCustomer(Long customerId) {

        List<Account> accounts = accountRepository.findByCustomerCustomerId(customerId);

        return accounts.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // Convert Entity to DTO
    private AccountResponse convertToResponse(Account account) {

        AccountResponse response = new AccountResponse();

        response.setAccountId(account.getAccountId());
        response.setAccountNumber(account.getAccountNumber());
        response.setCustomerId(account.getCustomer().getCustomerId());
        response.setAccountType(account.getAccountType());
        response.setBalance(account.getBalance());
        response.setStatus(account.getStatus());

        return response;
    }

    // Generate 10-digit Account Number
    private String generateAccountNumber() {

        Random random = new Random();

        String accountNumber;

        do {

            accountNumber = String.valueOf(1000000000L +
                    (long) (random.nextDouble() * 9000000000L));

        } while (accountRepository.existsByAccountNumber(accountNumber));

        return accountNumber;
    }

    @Override
    public AccountResponse deposit(DepositRequest request) {

        Account account = accountRepository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new RuntimeException("Account Not Found"));

        if (request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Deposit amount must be greater than zero");
        }

        account.setBalance(account.getBalance().add(request.getAmount()));

        Account updatedAccount = accountRepository.save(account);

        return convertToResponse(updatedAccount);
    }

    @Override
    public AccountResponse withdraw(WithdrawRequest request) {

        Account account = accountRepository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new RuntimeException("Account Not Found"));

        if (request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Withdrawal amount must be greater than zero");
        }

        if (account.getBalance().compareTo(request.getAmount()) < 0) {
            throw new RuntimeException("Insufficient Balance");
        }

        account.setBalance(account.getBalance().subtract(request.getAmount()));

        Account updatedAccount = accountRepository.save(account);

        return convertToResponse(updatedAccount);
    }
}