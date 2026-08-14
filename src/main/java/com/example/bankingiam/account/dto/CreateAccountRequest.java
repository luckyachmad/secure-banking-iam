package com.example.bankingiam.account.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CreateAccountRequest(

        @NotBlank
        @Size(max = 3)
        @Pattern(regexp = "^[A-Z]{3}$")
        String currency,

        BigDecimal initialBalance
) {
}