package com.example.solidbankapp2.service;

import com.example.solidbankapp2.exception.AccountNotFoundException;
import com.example.solidbankapp2.data.AccountDAO;
import com.example.solidbankapp2.domain.AccountWithdraw;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class AccountWithdrawServiceImpl implements AccountWithdrawService {
    private final AccountDAO accountDAO;

    @Override
    public void withdraw(double amount, AccountWithdraw accountWithdraw) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount for withdraw must be greater than zero!");
        }
        var fromRepositoryAccount = accountDAO.getClientWithdrawAccount(accountWithdraw.getClientId(),
                accountWithdraw.getId());
        if (fromRepositoryAccount == null) {
            throw new AccountNotFoundException("Account don`t exist!");
        }
        if (amount > fromRepositoryAccount.getBalance()) {
            throw new IllegalArgumentException("Amount of withdraw must be greater than current balance!");
        }
        fromRepositoryAccount.setBalance(fromRepositoryAccount.getBalance() - amount);
        accountDAO.updateAccount(fromRepositoryAccount);
    }
}
