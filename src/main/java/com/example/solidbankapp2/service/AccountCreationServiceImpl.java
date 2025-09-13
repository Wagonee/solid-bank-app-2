package com.example.solidbankapp2.service;

import com.example.solidbankapp2.data.AccountRepository;
import com.example.solidbankapp2.domain.Account;
import com.example.solidbankapp2.domain.AccountType;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class AccountCreationServiceImpl implements AccountCreationService {
    private final AccountRepository accountRepository;

    public Account create(AccountType accountType, String clientId, long accountId) {
        String accountNumber = String.format("%03d%06d", 1, accountId);
        switch (accountType) {
            case CHECKING, SAVING ->
                    accountRepository.createAccount(accountNumber, clientId, accountType.name(), 0, true);
            default -> throw new IllegalArgumentException("Not correct account type!");
        }
        return accountRepository.findByClientIdAndId(clientId, accountNumber).orElseThrow(() -> new RuntimeException("Unknown error"));
    }
}
