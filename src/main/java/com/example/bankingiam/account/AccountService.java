package com.example.bankingiam.account;

import com.example.bankingiam.account.dto.AccountResponse;
import com.example.bankingiam.account.dto.CreateAccountRequest;
import com.example.bankingiam.customer.Customer;
import com.example.bankingiam.customer.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    public AccountService(
            AccountRepository accountRepository,
            CustomerRepository customerRepository
    ) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
    }

    @Transactional
    public AccountResponse create(
            UUID customerId,
            CreateAccountRequest request
    ) {

        if (request.initialBalance() == null) {
            throw new IllegalArgumentException(
                    "Initial balance is required"
            );
        }

        if (request.initialBalance().signum() < 0) {
            throw new IllegalArgumentException(
                    "Initial balance cannot be negative"
            );
        }

        Customer customer = customerRepository
                .findById(customerId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Customer not found: " + customerId
                        )
                );

        String accountNumber =
                "ACC-" + UUID.randomUUID();

        Account account = new Account(
                accountNumber,
                customer,
                request.initialBalance(),
                request.currency()
        );

        Account saved = accountRepository.save(account);

        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public AccountResponse getById(UUID id) {

        Account account = accountRepository
                .findById(id)
                .orElseThrow(() ->
                        new AccountNotFoundException(id)
                );

        return toResponse(account);
    }

    @Transactional(readOnly = true)
    public List<AccountResponse> findByCustomerId(
            UUID customerId
    ) {

        return accountRepository
                .findByCustomerId(customerId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private AccountResponse toResponse(Account account) {

        return new AccountResponse(
                account.getId(),
                account.getAccountNumber(),
                account.getCustomer().getId(),
                account.getBalance(),
                account.getCurrency(),
                account.getCreatedAt()
        );
    }
}