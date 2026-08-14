package com.example.bankingiam.transaction;

import com.example.bankingiam.account.Account;
import com.example.bankingiam.account.AccountRepository;
import com.example.bankingiam.transaction.dto.CreateTransactionRequest;
import com.example.bankingiam.transaction.dto.TransactionResponse;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {

    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private TransactionService transactionService;

    @Test
    void shouldCreditAccount() {

        UUID accountId = UUID.randomUUID();

        Account account = createAccount(
                new BigDecimal("1000000.00")
        );

        CreateTransactionRequest request =
                new CreateTransactionRequest(
                        new BigDecimal("250000.00"),
                        TransactionType.CREDIT
                );

        when(accountRepository.findById(accountId))
                .thenReturn(Optional.of(account));

        when(transactionRepository.save(
                any(Transaction.class)
        )).thenAnswer(invocation ->
                invocation.getArgument(0));

        TransactionResponse response =
                transactionService.create(
                        accountId,
                        request
                );

        assertThat(account.getBalance())
                .isEqualByComparingTo(
                        "1250000.00"
                );

        assertThat(response.type())
                .isEqualTo(TransactionType.CREDIT);
    }

    @Test
    void shouldDebitAccount() {

        UUID accountId = UUID.randomUUID();

        Account account = createAccount(
                new BigDecimal("1000000.00")
        );

        CreateTransactionRequest request =
                new CreateTransactionRequest(
                        new BigDecimal("250000.00"),
                        TransactionType.DEBIT
                );

        when(accountRepository.findById(accountId))
                .thenReturn(Optional.of(account));

        when(transactionRepository.save(
                any(Transaction.class)
        )).thenAnswer(invocation ->
                invocation.getArgument(0));

        transactionService.create(
                accountId,
                request
        );

        assertThat(account.getBalance())
                .isEqualByComparingTo(
                        "750000.00"
                );
    }

    @Test
    void shouldRejectDebitWhenBalanceIsInsufficient() {

        UUID accountId = UUID.randomUUID();

        Account account = createAccount(
                new BigDecimal("100000.00")
        );

        CreateTransactionRequest request =
                new CreateTransactionRequest(
                        new BigDecimal("200000.00"),
                        TransactionType.DEBIT
                );

        when(accountRepository.findById(accountId))
                .thenReturn(Optional.of(account));

        org.junit.jupiter.api.Assertions.assertThrows(
                InsufficientBalanceException.class,
                () -> transactionService.create(
                        accountId,
                        request
                )
        );

        verify(transactionRepository, never())
                .save(any(Transaction.class));
    }

    private Account createAccount(
            BigDecimal balance
    ) {

        CustomerDummy customer =
                new CustomerDummy();

        return new Account(
                "ACC-001",
                customer.customer,
                balance,
                "IDR"
        );
    }

    private static class CustomerDummy {

        final com.example.bankingiam.customer.Customer customer =
                new com.example.bankingiam.customer.Customer(
                        "CUST-001",
                        "Budi Santoso",
                        "budi@example.com"
                );
    }
}