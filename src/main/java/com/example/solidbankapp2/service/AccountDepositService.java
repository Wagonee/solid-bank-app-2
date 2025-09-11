package com.example.solidbankapp2.service;

import com.example.solidbankapp2.domain.Account;


public interface AccountDepositService {
    void deposit(double amount, Account account);
}
