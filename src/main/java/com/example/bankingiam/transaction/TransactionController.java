package com.example.bankingiam.transaction;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.example.bankingiam.transaction.dto.CreateTransactionRequest;
import com.example.bankingiam.transaction.dto.TransactionResponse;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/accounts/{accountId}/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(
            TransactionService transactionService
    ) {
        this.transactionService = transactionService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponse create(
            @PathVariable UUID accountId,
            @Valid @RequestBody CreateTransactionRequest request
    ) {
        return transactionService.create(
                accountId,
                request
        );
    }

    @GetMapping
    public List<TransactionResponse> findAll(
            @PathVariable UUID accountId
    ) {
        return transactionService.findByAccountId(
                accountId
        );
    }
}