package com.example.solidbankapp2;

import com.example.solidbankapp2.core.BankCore;
import com.example.solidbankapp2.data.AccountDAO;
import com.example.solidbankapp2.data.MemoryAccountDAO;
import com.example.solidbankapp2.data.MemoryTransactionDAO;
import com.example.solidbankapp2.data.TransactionDAO;
import com.example.solidbankapp2.service.*;
import com.example.solidbankapp2.service.decorator.TransactionDeposit;
import com.example.solidbankapp2.service.decorator.TransactionWithdraw;
import com.example.solidbankapp2.ui.cli.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Scanner;

@Configuration
public class SolidBankAppConfiguration {

    @Bean
    public AccountDAO accountDAO() {
        return new MemoryAccountDAO();
    }

    @Bean
    public AccountListingService accountListingService(AccountDAO accountDAO) {
        return new AccountListingServiceImpl(accountDAO);
    }

    @Bean
    AccountCreationService accountCreationService(AccountDAO accountDAO) {
        return new AccountCreationServiceImpl(accountDAO);
    }

    @Bean
    FixedAccountCreationService fixedAccountCreationService(AccountDAO accountDAO) {
        return new FixedAccountCreationServiceImpl(accountDAO);
    }

    @Bean
    BankCore bankCore(AccountCreationService accountCreationService,
                      FixedAccountCreationService fixedAccountCreationService) {
        return new BankCore(accountCreationService, fixedAccountCreationService);
    }

    @Bean
    AccountDepositService accountDepositService(AccountDAO accountDAO) {
        return new AccountDepositServiceImpl(accountDAO);
    }

    @Bean
    AccountWithdrawService accountWithdrawService(AccountDAO accountDAO) {
        return new AccountWithdrawServiceImpl(accountDAO);
    }

    @Bean
    TransactionDAO transactionDAO() {
        return new MemoryTransactionDAO();
    }

    @Bean
    TransactionDeposit transactionDeposit(AccountDepositService accountDepositService, TransactionDAO transactionDAO) {
        return new TransactionDeposit(accountDepositService, transactionDAO);
    }


    @Bean
    TransactionWithdraw transactionWithdraw(AccountWithdrawService accountWithdrawService, TransactionDAO transactionDAO) {
        return new TransactionWithdraw(accountWithdrawService, transactionDAO);
    }

    @Bean
    Scanner scanner() {
        return new Scanner(System.in);
    }

    @Bean
    CLIUI cliui(Scanner scanner) {
        return new MyCLI(scanner);
    }

    @Bean
    AccountBasicCLI accountBasicCLI(AccountListingService accountListingService, BankCore bankCore, CLIUI cliui) {
        return new AccountBasicCLI(cliui, cliui, accountListingService, bankCore);
    }

    @Bean
    TransactionDepositCLI transactionDepositCLI(TransactionDeposit transactionDeposit, AccountListingService accountListingService, WithdrawDepositOperationCLUI withdrawDepositOperationCLUI) {
        return new TransactionDepositCLI(transactionDeposit, withdrawDepositOperationCLUI, accountListingService);
    }

    @Bean
    TransactionWithdrawCLI transactionWithdrawCLI(TransactionWithdraw transactionWithdraw, AccountListingService accountListingService, WithdrawDepositOperationCLUI withdrawDepositOperationCLUI) {
        return new TransactionWithdrawCLI(transactionWithdraw, withdrawDepositOperationCLUI, accountListingService);
    }
}
