package com.example.solidbankapp2.service;

import com.example.solidbankapp2.data.AccountRepository;
import com.example.solidbankapp2.domain.AccountType;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class FixedAccountCreationServiceImpl implements FixedAccountCreationService {

    private final AccountRepository accountRepository;

    @Override
    public void createFixedAccount(String clientId, long accountId, double initialBalance) {
        String accountNumber = String.format("%03d%06d", 1, accountId);
        accountRepository.createAccount(accountNumber, clientId, AccountType.FIXED.name(), initialBalance, false);
    }
}
