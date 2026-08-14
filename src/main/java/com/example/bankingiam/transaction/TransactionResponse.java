package com.example.bankingiam.transaction;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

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