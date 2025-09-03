package com.example.solidbankapp2.service;

import com.example.solidbankapp2.exception.AccountNotFoundException;
import com.example.solidbankapp2.data.AccountDAO;
import com.example.solidbankapp2.domain.AccountWithdraw;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class AccountDepositServiceImpl implements AccountDepositService {
    private final AccountDAO accountDAO;

    @Override
    public void deposit(double amount, AccountWithdraw account) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount for deposit must be greater than zero!");
        }
        var fromRepositoryAccount = accountDAO.getClientWithdrawAccount(account.getClientId(), account.getId());
        if (fromRepositoryAccount == null) {
            throw new AccountNotFoundException("Account don`t exist!");
        }
        fromRepositoryAccount.setBalance(fromRepositoryAccount.getBalance() + amount);
        accountDAO.updateAccount(fromRepositoryAccount);
    }
}
