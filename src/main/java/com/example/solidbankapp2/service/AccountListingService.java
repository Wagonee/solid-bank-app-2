package com.example.solidbankapp2.service;

import com.example.solidbankapp2.domain.Account;
import com.example.solidbankapp2.domain.Transaction;

import java.util.List;

public interface AccountListingService {
    Account getClientAccount(String clientId, String accountId);

    List<Account> getClientAccounts(String clientId);

    void deleteAccount(String clientId, String accountId);

    List<Transaction> getTransactionForClient(String clientId);
}
