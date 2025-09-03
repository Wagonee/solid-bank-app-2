package com.example.solidbankapp2.service.decorator;

import com.example.solidbankapp2.data.TransactionDAO;
import com.example.solidbankapp2.domain.AccountWithdraw;
import com.example.solidbankapp2.domain.Transaction;
import com.example.solidbankapp2.domain.TransactionType;
import com.example.solidbankapp2.service.AccountWithdrawService;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class TransactionWithdraw {
    private final AccountWithdrawService accountWithdrawService;
    private final TransactionDAO transactionDAO;

    public void execute(AccountWithdraw accountWithdraw, double amount) {
        accountWithdrawService.withdraw(amount, accountWithdraw);
        transactionDAO.addTransaction(new Transaction(accountWithdraw.getId(), amount,
                TransactionType.WITHDRAW));
    }
}

