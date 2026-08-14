package com.example.bankingiam.account;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.example.bankingiam.account.dto.AccountResponse;
import com.example.bankingiam.account.dto.CreateAccountRequest;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class AccountController {

    private final AccountService accountService;

    public AccountController(
            AccountService accountService
    ) {
        this.accountService = accountService;
    }

    @PostMapping("/customers/{customerId}/accounts")
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse create(
            @PathVariable UUID customerId,
            @Valid @RequestBody CreateAccountRequest request
    ) {
        return accountService.create(
                customerId,
                request
        );
    }

    @GetMapping("/accounts/{accountId}")
    public AccountResponse getById(
            @PathVariable UUID accountId
    ) {
        return accountService.getById(accountId);
    }

    @GetMapping("/customers/{customerId}/accounts")
    public List<AccountResponse> findByCustomer(
            @PathVariable UUID customerId
    ) {
        return accountService.findByCustomerId(
                customerId
        );
    }
}