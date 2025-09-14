package com.example.solidbankapp2;

import com.example.solidbankapp2.core.BankCore;
import com.example.solidbankapp2.data.*;
import com.example.solidbankapp2.service.*;
import com.example.solidbankapp2.service.decorator.TransactionDeposit;
import com.example.solidbankapp2.service.decorator.TransactionWithdraw;
import com.example.solidbankapp2.ui.cli.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jdbc.repository.config.EnableJdbcRepositories;

import java.util.Scanner;

@EnableJdbcRepositories
@Configuration
public class SolidBankAppConfiguration {

    @Bean
    public AccountListingService accountListingService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        return new AccountListingServiceImpl(accountRepository, transactionRepository);
    }

    @Bean
    AccountCreationService accountCreationService(AccountRepository accountRepository) {
        return new AccountCreationServiceImpl(accountRepository);
    }

    @Bean
    FixedAccountCreationService fixedAccountCreationService(AccountRepository accountRepository) {
        return new FixedAccountCreationServiceImpl(accountRepository);
    }

    @Bean
    BankCore bankCore(AccountCreationService accountCreationService,
                      FixedAccountCreationService fixedAccountCreationService) {
        return new BankCore(accountCreationService, fixedAccountCreationService);
    }

    @Bean
    AccountDepositService accountDepositService(AccountRepository accountRepository) {
        return new AccountDepositServiceImpl(accountRepository);
    }

    @Bean
    AccountWithdrawService accountWithdrawService(AccountRepository accountRepository) {
        return new AccountWithdrawServiceImpl(accountRepository);
    }

//    @Bean
//    TransactionDAO transactionDAO() {
//        return new MemoryTransactionDAO();
//    }

    @Bean
    TransactionDeposit transactionDeposit(AccountDepositService accountDepositService, TransactionRepository transactionDAO) {
        return new TransactionDeposit(accountDepositService, transactionDAO);
    }


    @Bean
    TransactionWithdraw transactionWithdraw(AccountWithdrawService accountWithdrawService, TransactionRepository transactionDAO) {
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
