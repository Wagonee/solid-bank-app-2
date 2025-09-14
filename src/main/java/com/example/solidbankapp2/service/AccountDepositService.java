package com.example.solidbankapp2.service;

public interface AccountDepositService {
    void deposit(String clientId, String accountId, double amount);
}
