package com.example.bankingiam.customer;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.bankingiam.customer.dto.CreateCustomerRequest;
import com.example.bankingiam.customer.dto.CustomerResponse;

import java.util.UUID;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional
    public CustomerResponse create(CreateCustomerRequest request) {

        Customer customer = new Customer(
                "CUST-" + UUID.randomUUID(),
                request.fullName(),
                request.email()
        );

        Customer saved = customerRepository.save(customer);

        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public CustomerResponse getById(UUID id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException(id)
                );

        return toResponse(customer);
    }

    private CustomerResponse toResponse(Customer customer) {

        return new CustomerResponse(
                customer.getId(),
                customer.getCustomerNumber(),
                customer.getFullName(),
                customer.getEmail(),
                customer.getCreatedAt()
        );
    }
}