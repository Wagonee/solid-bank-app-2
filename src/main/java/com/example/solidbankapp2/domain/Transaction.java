package com.example.solidbankapp2.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
public class Transaction {
    private String accountId;
    private double amount;
    private TransactionType type;
}
