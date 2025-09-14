package com.example.solidbankapp2.service.decorator;

import com.example.solidbankapp2.data.TransactionRepository;
import com.example.solidbankapp2.domain.Transaction;
import com.example.solidbankapp2.domain.TransactionType;
import com.example.solidbankapp2.service.AccountWithdrawService;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class TransactionWithdraw {
    private final AccountWithdrawService accountWithdrawService;
    private final TransactionRepository transactionRepository;

    public void execute(String clientId, String accountId, double amount) {
        accountWithdrawService.withdraw(clientId, accountId, amount);
        transactionRepository.save(new Transaction(accountId, amount,
                TransactionType.WITHDRAW));
    }
}

