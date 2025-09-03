package com.example.solidbankapp2.ui.cli;

import com.example.solidbankapp2.domain.Account;
import com.example.solidbankapp2.domain.AccountWithdraw;
import com.example.solidbankapp2.exception.AccountNotFoundException;
import com.example.solidbankapp2.service.AccountListingService;
import com.example.solidbankapp2.service.decorator.TransactionWithdraw;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class TransactionWithdrawCLI {
    TransactionWithdraw transactionWithdraw;
    WithdrawDepositOperationCLUI withdrawDepositOperationCLUI;
    AccountListingService accountListingService;

    public void withdrawMoney(String clientId) {
        try {
            double amount = withdrawDepositOperationCLUI.requestClientAmount();
            String accountId = withdrawDepositOperationCLUI.requestClientAccountNumber();
            AccountWithdraw account = accountListingService.getClientWithdrawAccount(clientId, accountId);
            if (account == null) {
                System.out.println("Account not found.");
                return;
            }
            transactionWithdraw.execute(account, amount);
            System.out.println("Operation successfully done!");
        } catch (AccountNotFoundException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Unknown error: " + e.getMessage());
        }
    }
}
