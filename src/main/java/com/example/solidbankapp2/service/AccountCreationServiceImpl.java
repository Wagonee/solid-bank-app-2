package com.example.solidbankapp2.service;

import com.example.solidbankapp2.data.AccountDAO;
import com.example.solidbankapp2.domain.*;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class AccountCreationServiceImpl implements AccountCreationService {
    private final AccountDAO accountDAO;

    @Override
    public void create(AccountType accountType, String clientId, long accountId) {
        accountDAO.createNewAccount(accountFactory(accountType, clientId, accountId));
    }

    private Account accountFactory(AccountType accountType, String clientId, long accountId) {
        String accountNumber = String.format("%03d%06d", 1, accountId);
        return switch (accountType) {
            case CHECKING -> new CheckingAccount(accountNumber, clientId, 0);
            case SAVING -> new SavingAccount(accountNumber, clientId, 0);
            default -> throw new IllegalArgumentException("Not correct account type!");
        };
    }
}
