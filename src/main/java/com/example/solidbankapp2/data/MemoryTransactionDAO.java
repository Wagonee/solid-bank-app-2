package com.example.solidbankapp2.data;

import com.example.solidbankapp2.domain.Transaction;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class MemoryTransactionDAO implements TransactionDAO{
    private final List<Transaction> transactions = new CopyOnWriteArrayList<>();

    @Override
    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    @Override
    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }
}
