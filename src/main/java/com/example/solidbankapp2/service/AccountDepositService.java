package com.example.solidbankapp2.service;

import com.example.solidbankapp2.domain.AccountWithdraw;

public interface AccountDepositService {
    void deposit(double amount, AccountWithdraw account);
}
