package com.example.solidbankapp2.service;

import com.example.solidbankapp2.data.AccountRepository;
import com.example.solidbankapp2.domain.Account;
import com.example.solidbankapp2.domain.AccountType;
import com.example.solidbankapp2.exception.AccountNotFoundException;
import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
public class AccountListingServiceImpl implements AccountListingService {
    private final AccountRepository accountRepository;

    @Override
    public Account getClientAccount(String clientId, String accountId) {

        return accountRepository.findByClientIdAndId(clientId, accountId).orElseThrow(() -> new AccountNotFoundException("No account was found!"));
    }

    @Override
    public List<Account> getClientAccounts(String clientId) {
        return accountRepository.findAccountByClientId(clientId);
    }

    @Override
    public List<Account> getClientAccountsByType(String clientId, AccountType accountType) {
        return accountRepository.findByAccountTypeAndClientId(accountType, clientId);
    }

    @Override
    public void deleteAccount(String clientId, String accountId) {
        var accountToDelete = getClientAccount(clientId, accountId);
        accountRepository.delete(accountToDelete);
    }
}
