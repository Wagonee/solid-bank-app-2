package com.example.solidbankapp2.domain;

public class SavingAccount extends AccountWithdraw{
    public SavingAccount(String id, String clientId, double balance) {
        super(AccountType.SAVING, id, clientId, balance);
    }
}
