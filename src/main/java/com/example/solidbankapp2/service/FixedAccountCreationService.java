package com.example.solidbankapp2.service;

import com.example.solidbankapp2.domain.AccountType;

public interface FixedAccountCreationService {
    void createFixedAccount(String clientId, long accountId, double initialBalance);
}
