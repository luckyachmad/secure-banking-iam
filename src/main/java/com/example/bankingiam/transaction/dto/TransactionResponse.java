package com.example.bankingiam.transaction.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import com.example.bankingiam.transaction.TransactionType;

public record TransactionResponse(
        UUID id,
        String transactionNumber,
        UUID accountId,
        BigDecimal amount,
        TransactionType type,
        String status,
        Instant createdAt
) {
}