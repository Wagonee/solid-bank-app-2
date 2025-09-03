package com.example.solidbankapp2.data;

import com.example.solidbankapp2.domain.Account;
import com.example.solidbankapp2.domain.AccountType;
import com.example.solidbankapp2.domain.AccountWithdraw;

import java.util.List;

public interface AccountDAO {
    List<Account> getClientAccounts(String clientId);
    void createNewAccount(Account account);
    void updateAccount(Account account);
    List<Account> getClientAccountsByType(String clientId, AccountType accountType);
    AccountWithdraw getClientWithdrawAccount(String clientId, String accountId);
    Account getClientAccount(String clientId, String accountId);
}
