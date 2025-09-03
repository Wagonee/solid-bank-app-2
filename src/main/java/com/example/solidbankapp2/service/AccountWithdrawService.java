package com.example.solidbankapp2.service;

import com.example.solidbankapp2.domain.AccountWithdraw;

public interface AccountWithdrawService {
    void withdraw(double amount, AccountWithdraw accountWithdraw);
}
