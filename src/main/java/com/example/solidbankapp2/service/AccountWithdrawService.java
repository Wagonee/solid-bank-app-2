package com.example.solidbankapp2.service;

public interface AccountWithdrawService {
    void withdraw(String clientId, String accountId, double amount);
}
