package com.example.solidbankapp2.service.decorator;

import com.example.solidbankapp2.data.TransactionRepository;
import com.example.solidbankapp2.domain.Account;
import com.example.solidbankapp2.domain.Transaction;
import com.example.solidbankapp2.domain.TransactionType;
import com.example.solidbankapp2.service.AccountWithdrawService;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class TransactionWithdraw {
    private final AccountWithdrawService accountWithdrawService;
    private final TransactionRepository transactionRepository;

    public void execute(Account accountWithdraw, double amount) {
        accountWithdrawService.withdraw(amount, accountWithdraw);
        transactionRepository.save(new Transaction(accountWithdraw.getId(), amount,
                TransactionType.WITHDRAW));
    }
}

