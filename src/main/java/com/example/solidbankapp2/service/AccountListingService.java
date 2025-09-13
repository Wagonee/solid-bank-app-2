package com.example.solidbankapp2.service;

import com.example.solidbankapp2.domain.Account;
import com.example.solidbankapp2.domain.AccountType;

import java.util.List;

public interface AccountListingService {
    Account getClientAccount(String clientId, String accountId);
    List<Account> getClientAccounts(String clientId);
    List<Account> getClientAccountsByType(String clientId, AccountType accountType);
    void deleteAccount(String clientId, String accountId);
}
