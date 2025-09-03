package com.example.solidbankapp2.data;

import com.example.solidbankapp2.domain.Transaction;

import java.util.List;

public interface TransactionDAO {
    List<Transaction> getTransactions();
    void addTransaction(Transaction transaction);
}
