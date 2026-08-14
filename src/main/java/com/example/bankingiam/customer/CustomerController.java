package com.example.bankingiam.customer;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.example.bankingiam.customer.dto.CreateCustomerRequest;
import com.example.bankingiam.customer.dto.CustomerResponse;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponse create(
            @Valid @RequestBody CreateCustomerRequest request
    ) {
        return customerService.create(request);
    }

    @GetMapping("/{id}")
    public CustomerResponse getById(
            @PathVariable UUID id
    ) {
        return customerService.getById(id);
    }
}