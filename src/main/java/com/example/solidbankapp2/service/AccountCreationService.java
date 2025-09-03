package com.example.solidbankapp2.service;

import com.example.solidbankapp2.domain.AccountType;

public interface AccountCreationService {
    void create(AccountType accountType, String clientId, long accountId);
}
