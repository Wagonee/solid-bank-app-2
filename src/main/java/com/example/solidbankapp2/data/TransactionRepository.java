package com.example.solidbankapp2.data;

import com.example.solidbankapp2.domain.Transaction;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface TransactionRepository extends CrudRepository<Transaction, Long> {
    List<Transaction> getTransactionsByAccountId(String accountId);
}
