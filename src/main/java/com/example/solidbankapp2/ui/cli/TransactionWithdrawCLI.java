package com.example.solidbankapp2.ui.cli;

import com.example.solidbankapp2.domain.Account;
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
            Account account = accountListingService.getClientAccount(clientId, accountId);
            if (account == null) {
                System.out.println("Account not found.");
                return;
            }
            transactionWithdraw.execute(clientId, accountId, amount);
            System.out.println("Operation successfully done!");
        } catch (AccountNotFoundException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Unknown error: " + e.getMessage());
        }
    }
}
