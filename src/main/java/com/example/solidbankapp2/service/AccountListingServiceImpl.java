package com.example.solidbankapp2.service;

import com.example.solidbankapp2.data.AccountDAO;
import com.example.solidbankapp2.domain.Account;
import com.example.solidbankapp2.domain.AccountType;
import com.example.solidbankapp2.domain.AccountWithdraw;
import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
public class AccountListingServiceImpl implements AccountListingService {
    private final AccountDAO accountDAO;

    @Override
    public Account getClientAccount(String clientId, String accountId) {
        return accountDAO.getClientAccount(clientId, accountId);
    }

    @Override
    public AccountWithdraw getClientWithdrawAccount(String clientId, String accountId) {
        return accountDAO.getClientWithdrawAccount(clientId, accountId);
    }

    @Override
    public List<Account> getClientAccounts(String clientId) {
        return accountDAO.getClientAccounts(clientId);
    }

    @Override
    public List<Account> getClientAccountsByType(String clientId, AccountType accountType) {
        return accountDAO.getClientAccountsByType(clientId, accountType);
    }
}
