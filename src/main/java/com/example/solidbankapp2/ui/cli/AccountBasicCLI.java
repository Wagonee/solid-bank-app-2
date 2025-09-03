package com.example.solidbankapp2.ui.cli;

import com.example.solidbankapp2.core.BankCore;
import com.example.solidbankapp2.domain.Account;
import com.example.solidbankapp2.domain.AccountType;
import com.example.solidbankapp2.service.AccountListingService;
import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
public class AccountBasicCLI {
    CreateAccountOperationUI createAccountOperationUI;
    CreateFixedAccountOperationUI createFixedAccountOperationUI;
    AccountListingService accountListingService;
    BankCore bankCore;

    public void createAccountRequest(String clientId) {
        try {
            AccountType type = createAccountOperationUI.requestAccountType();
                bankCore.createNewAccount(type, clientId);


            System.out.println("Operation successfully done!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Unknown error: " + e.getMessage());
        }

    }

    public void createFixedAccountRequest(String clientId) {
        try {
            double balance = createFixedAccountOperationUI.requestInitialBalance();
            bankCore.createFixedAccount(clientId, balance);
            System.out.println("Operation successfully done!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Unknown error: " + e.getMessage());
        }
        System.out.println("Operation successfully done!");
    }

    public void getAccounts(String clientId) {
        List<Account> clientAccounts = accountListingService.getClientAccounts(clientId);
        if (clientAccounts.isEmpty()) {
            System.out.println("No one account were found for this client.");
            return;
        }
        clientAccounts.forEach(System.out::println);
        System.out.println("Operation successfully done!");
    }
}
