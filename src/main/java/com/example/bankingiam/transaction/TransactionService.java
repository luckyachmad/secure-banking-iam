package com.example.bankingiam.transaction;

import com.example.bankingiam.account.Account;
import com.example.bankingiam.account.AccountRepository;
import com.example.bankingiam.transaction.dto.CreateTransactionRequest;
import com.example.bankingiam.transaction.dto.TransactionResponse;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public TransactionService(
            TransactionRepository transactionRepository,
            AccountRepository accountRepository
    ) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }

    @Transactional
    public TransactionResponse create(
            UUID accountId,
            CreateTransactionRequest request
    ) {

        Account account = accountRepository
                .findById(accountId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Account not found: " + accountId
                        )
                );

        BigDecimal amount = request.amount();

        BigDecimal newBalance;

        if (request.type() == TransactionType.CREDIT) {

            newBalance = account.getBalance()
                    .add(amount);

        } else {

            if (account.getBalance().compareTo(amount) < 0) {
                throw new InsufficientBalanceException(
                        accountId
                );
            }

            newBalance = account.getBalance()
                    .subtract(amount);
        }

        account.setBalance(newBalance);

        Transaction transaction = new Transaction(
                "TXN-" + UUID.randomUUID(),
                account,
                amount,
                request.type(),
                "COMPLETED"
        );

        accountRepository.save(account);

        Transaction saved =
                transactionRepository.save(transaction);

        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<TransactionResponse> findByAccountId(
            UUID accountId
    ) {

        return transactionRepository
                .findByAccountId(accountId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private TransactionResponse toResponse(
            Transaction transaction
    ) {

        return new TransactionResponse(
                transaction.getId(),
                transaction.getTransactionNumber(),
                transaction.getAccount().getId(),
                transaction.getAmount(),
                transaction.getType(),
                transaction.getStatus(),
                transaction.getCreatedAt()
        );
    }
}