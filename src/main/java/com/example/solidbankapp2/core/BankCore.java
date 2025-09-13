package com.example.solidbankapp2.core;

import com.example.solidbankapp2.domain.Account;
import com.example.solidbankapp2.domain.AccountType;
import com.example.solidbankapp2.service.AccountCreationService;
import com.example.solidbankapp2.service.FixedAccountCreationService;

import java.util.concurrent.atomic.AtomicLong;

public class BankCore {
    private final AtomicLong lastAccountNumber = new AtomicLong(1);
    private final AccountCreationService accountCreationService;
    private final FixedAccountCreationService fixedAccountCreationService;

    public BankCore(AccountCreationService accountCreationService, FixedAccountCreationService fixedAccountCreationService) {
        this.accountCreationService = accountCreationService;
        this.fixedAccountCreationService = fixedAccountCreationService;
    }

    public Account createNewAccount(AccountType accountType, String clientId) {
        return accountCreationService.create(accountType, clientId, lastAccountNumber.getAndIncrement());
    }

    public Account createFixedAccount(String clientId, double initialBalance) {
       return fixedAccountCreationService.createFixedAccount(clientId, lastAccountNumber.getAndIncrement(), initialBalance);
    }
}
