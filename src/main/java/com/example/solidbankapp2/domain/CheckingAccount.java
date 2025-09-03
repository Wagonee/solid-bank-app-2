package com.example.solidbankapp2.domain;

public class CheckingAccount extends AccountWithdraw {
    public CheckingAccount(String id, String clientId, double balance) {
        super(AccountType.CHECKING, id, clientId, balance);
    }
}
