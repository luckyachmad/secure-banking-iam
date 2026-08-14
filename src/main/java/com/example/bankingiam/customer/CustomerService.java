package com.example.bankingiam.customer;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(
            CustomerRepository customerRepository
    ) {
        this.customerRepository = customerRepository;
    }

    @Transactional
    public Customer create(
            CreateCustomerRequest request
    ) {

        String customerNumber =
                "CUST-" + UUID.randomUUID();

        Customer customer = new Customer(
                customerNumber,
                request.fullName(),
                request.email()
        );

        return customerRepository.save(customer);
    }
}