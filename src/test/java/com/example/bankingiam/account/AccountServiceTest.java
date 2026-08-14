package com.example.bankingiam.account;

import com.example.bankingiam.account.dto.AccountResponse;
import com.example.bankingiam.account.dto.CreateAccountRequest;
import com.example.bankingiam.customer.Customer;
import com.example.bankingiam.customer.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private AccountService accountService;

    @Test
    void shouldCreateAccount() {

        UUID customerId = UUID.randomUUID();

        Customer customer = new Customer(
                "CUST-001",
                "Budi Santoso",
                "budi@example.com"
        );

        CreateAccountRequest request =
                new CreateAccountRequest(
                        "IDR",
                        new BigDecimal("1000000.00")
                );

        when(customerRepository.findById(customerId))
                .thenReturn(java.util.Optional.of(customer));

        when(accountRepository.save(any(Account.class)))
                .thenAnswer(invocation ->
                        invocation.getArgument(0));

        AccountResponse response =
                accountService.create(
                        customerId,
                        request
                );

        assertThat(response.currency())
                .isEqualTo("IDR");

        assertThat(response.balance())
                .isEqualByComparingTo(
                        "1000000.00"
                );

        verify(accountRepository)
                .save(any(Account.class));
    }

    @Test
    void shouldRejectNegativeInitialBalance() {

        UUID customerId = UUID.randomUUID();

        CreateAccountRequest request =
                new CreateAccountRequest(
                        "IDR",
                        new BigDecimal("-100")
                );

        org.junit.jupiter.api.Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> accountService.create(
                        customerId,
                        request
                )
        );

        verify(accountRepository, never())
                .save(any(Account.class));
    }
}