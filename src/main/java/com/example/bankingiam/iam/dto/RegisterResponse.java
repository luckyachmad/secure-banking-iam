package com.example.bankingiam.iam.dto;

import java.time.Instant;
import java.util.UUID;

public record RegisterResponse(

        UUID id,

        String username,

        String role,

        boolean enabled,

        Instant createdAt

) {
}