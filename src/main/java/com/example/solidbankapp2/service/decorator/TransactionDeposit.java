package com.example.solidbankapp2.service.decorator;

import com.example.solidbankapp2.data.TransactionRepository;
import com.example.solidbankapp2.domain.Transaction;
import com.example.solidbankapp2.domain.TransactionType;
import com.example.solidbankapp2.service.AccountDepositService;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class TransactionDeposit {
    private final AccountDepositService accountDepositService;
    private final TransactionRepository transactionRepository;

    public void execute(String clientId, String accountId, double amount) {
        accountDepositService.deposit(clientId, accountId, amount);
        transactionRepository.save(new Transaction(accountId, amount,
                TransactionType.DEPOSIT));
    }
}
