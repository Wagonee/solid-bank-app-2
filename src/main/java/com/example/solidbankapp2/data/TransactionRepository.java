package com.example.solidbankapp2.data;

import com.example.solidbankapp2.domain.Transaction;
import org.springframework.data.repository.CrudRepository;

public interface TransactionRepository extends CrudRepository<Transaction, Long> {
}
