package com.example.bankingiam.customer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.bankingiam.customer.dto.CreateCustomerRequest;
import com.example.bankingiam.customer.dto.CustomerResponse;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerService customerService;

    @Test
    void shouldCreateCustomer() {

        CreateCustomerRequest request =
                new CreateCustomerRequest(
                        "Budi Santoso",
                        "budi@example.com"
                );

        Customer customer = new Customer(
                "CUST-001",
                "Budi Santoso",
                "budi@example.com"
        );

        when(customerRepository.save(any(Customer.class)))
                .thenReturn(customer);

        CustomerResponse response =
                customerService.create(request);

        assertThat(response.fullName())
                .isEqualTo("Budi Santoso");

        assertThat(response.email())
                .isEqualTo("budi@example.com");

        verify(customerRepository)
                .save(any(Customer.class));
    }

    @Test
    void shouldThrowWhenCustomerDoesNotExist() {

        UUID id = UUID.randomUUID();

        when(customerRepository.findById(id))
                .thenReturn(Optional.empty());

        org.junit.jupiter.api.Assertions.assertThrows(
                CustomerNotFoundException.class,
                () -> customerService.getById(id)
        );
    }
}