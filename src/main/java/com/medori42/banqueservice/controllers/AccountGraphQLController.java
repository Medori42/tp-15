package com.medori42.banqueservice.controllers;

import com.medori42.banqueservice.dto.Stats;
import com.medori42.banqueservice.dto.TransactionDto;
import com.medori42.banqueservice.dto.TransactionStats;
import com.medori42.banqueservice.entities.Account;
import com.medori42.banqueservice.entities.Transaction;
import com.medori42.banqueservice.enums.TransactionType;
import com.medori42.banqueservice.repositories.AccountRepository;
import com.medori42.banqueservice.repositories.TransactionRepository;
import lombok.AllArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * Controller for handling GraphQL requests related to accounts.
 */
@Controller
@AllArgsConstructor
public class AccountGraphQLController {
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    @QueryMapping
    public List<Account> allAccounts() {
        return accountRepository.findAll();
    }

    @QueryMapping
    public Account accountById(@Argument Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(String.format("Account %s not found", id)));
    }

    @MutationMapping
    public Account saveAccount(@Argument Account account) {
        return accountRepository.save(account);
    }

    @QueryMapping
    public Stats totalBalance() {
        long count = accountRepository.count();
        Double sum = accountRepository.sumBalances();
        double average = count > 0 ? (sum != null ? sum : 0) / count : 0;
        return new Stats(count, sum != null ? sum : 0, average);
    }

    @MutationMapping
    public Transaction addTransaction(@Argument("transaction") TransactionDto transactionDto) {
        Account account = accountRepository.findById(transactionDto.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account " + transactionDto.getAccountId() + " not found"));

        Transaction transaction = new Transaction();
        transaction.setAmount(transactionDto.getAmount());
        transaction.setDate(transactionDto.getDate());
        transaction.setType(transactionDto.getType());
        transaction.setAccount(account);

        return transactionRepository.save(transaction);
    }

    @QueryMapping
    public List<Transaction> accountTransactions(@Argument Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account " + id + " not found"));
        return transactionRepository.findByAccount(account);
    }

    @QueryMapping
    public List<Transaction> allTransactions() {
        return transactionRepository.findAll();
    }

    @QueryMapping
    public TransactionStats transactionStats() {
        long count = transactionRepository.count();
        double sumDeposits = transactionRepository.sumByType(TransactionType.DEPOSIT);
        double sumWithdrawals = transactionRepository.sumByType(TransactionType.WITHDRAWAL);

        return new TransactionStats(count, sumDeposits, sumWithdrawals);
    }
}
