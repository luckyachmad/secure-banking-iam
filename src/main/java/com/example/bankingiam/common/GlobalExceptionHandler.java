package com.example.bankingiam.common;

import com.example.bankingiam.customer.CustomerNotFoundException;
import com.example.bankingiam.account.AccountNotFoundException;
import com.example.bankingiam.transaction.InsufficientBalanceException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomerNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleCustomerNotFound(
            CustomerNotFoundException ex
    ) {
        return Map.of(
                "error", "CUSTOMER_NOT_FOUND",
                "message", ex.getMessage()
        );
    }

    @ExceptionHandler(AccountNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleAccountNotFound(
            AccountNotFoundException ex
    ) {
        return Map.of(
                "error", "ACCOUNT_NOT_FOUND",
                "message", ex.getMessage()
        );
    }

    @ExceptionHandler(InsufficientBalanceException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
    public Map<String, String> handleInsufficientBalance(
            InsufficientBalanceException ex
    ) {
        return Map.of(
                "error", "INSUFFICIENT_BALANCE",
                "message", ex.getMessage()
        );
    }
}