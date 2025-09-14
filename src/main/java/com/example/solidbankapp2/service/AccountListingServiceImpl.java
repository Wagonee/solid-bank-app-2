package com.example.solidbankapp2.service;

import com.example.solidbankapp2.data.AccountRepository;
import com.example.solidbankapp2.data.TransactionRepository;
import com.example.solidbankapp2.domain.Account;
import com.example.solidbankapp2.domain.Transaction;
import com.example.solidbankapp2.exception.AccountNotFoundException;
import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
public class AccountListingServiceImpl implements AccountListingService {
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    @Override
    public Account getClientAccount(String clientId, String accountId) {

        return accountRepository.findByClientIdAndId(clientId, accountId).orElseThrow(() -> new AccountNotFoundException("No account was found!"));
    }

    @Override
    public List<Account> getClientAccounts(String clientId) {
        return accountRepository.findAccountByClientId(clientId);
    }

    @Override
    public void deleteAccount(String clientId, String accountId) {
        var accountToDelete = getClientAccount(clientId, accountId);
        accountRepository.delete(accountToDelete);
    }

    @Override
    public List<Transaction> getTransactionForClient(String clientId) {
        return transactionRepository.getTransactionsByAccountId(clientId);
    }
}
