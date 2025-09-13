package com.example.solidbankapp2.service;

import com.example.solidbankapp2.domain.Account;


public interface FixedAccountCreationService {
    Account createFixedAccount(String clientId, long accountId, double initialBalance);
}
