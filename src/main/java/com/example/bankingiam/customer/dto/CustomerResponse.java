package com.example.bankingiam.customer.dto;

import java.time.Instant;
import java.util.UUID;

public record CustomerResponse(
        UUID id,
        String customerNumber,
        String fullName,
        String email,
        Instant createdAt
) {
}