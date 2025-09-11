package com.example.solidbankapp2.service;

import com.example.solidbankapp2.data.AccountRepository;
import com.example.solidbankapp2.domain.Account;
import com.example.solidbankapp2.domain.AccountType;
import com.example.solidbankapp2.exception.AccountNotFoundException;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class AccountDepositServiceImpl implements AccountDepositService {
    private final AccountRepository accountRepository;

    @Override
    public void deposit(double amount, Account account) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount for deposit must be greater than zero!");
        }
        var fromRepositoryAccount = accountRepository.findByClientIdAndId(account.getClientId(), account.getId());

        if (fromRepositoryAccount.isEmpty()) {
            throw new AccountNotFoundException("Account don`t exist!");
        }
        if ((fromRepositoryAccount.get().getAccountType() == AccountType.FIXED)) {
            throw new IllegalArgumentException("Wrong type of account!");
        }
        var acc = fromRepositoryAccount.get();
        acc.setBalance(acc.getBalance() + amount);
        accountRepository.save(acc);
    }
}
