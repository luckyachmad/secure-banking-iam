package com.example.bankingiam.account;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record AccountResponse(
        UUID id,
        String accountNumber,
        UUID customerId,
        BigDecimal balance,
        String currency,
        Instant createdAt
) {
}