package com.example.solidbankapp2.service;

import com.example.solidbankapp2.domain.Account;

public interface AccountWithdrawService {
    void withdraw(double amount, Account accountWithdraw);
}
