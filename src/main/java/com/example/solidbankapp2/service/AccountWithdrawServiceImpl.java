package com.example.solidbankapp2.service;

import com.example.solidbankapp2.data.AccountRepository;
import com.example.solidbankapp2.domain.Account;
import com.example.solidbankapp2.exception.AccountNotFoundException;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class AccountWithdrawServiceImpl implements AccountWithdrawService {
    private final AccountRepository accountRepository;

    @Override
    public void withdraw(double amount, Account accountWithdraw) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount for withdraw must be greater than zero!");
        }
        var fromRepositoryAccount = accountRepository.findByClientIdAndId(accountWithdraw.getClientId(),
                accountWithdraw.getId());
        if (fromRepositoryAccount.isEmpty()) {
            throw new AccountNotFoundException("Account don`t exist!");
        }
        var account = fromRepositoryAccount.orElseThrow(() -> new AccountNotFoundException("No account were found!"));
        if (!account.isWithdrawAllowed()) {
            throw new IllegalArgumentException("Non correct type of account.");
        }
        if (amount > account.getBalance()) {
            throw new IllegalArgumentException("Amount of withdraw must be greater than current balance!");
        }
        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);
    }
}
