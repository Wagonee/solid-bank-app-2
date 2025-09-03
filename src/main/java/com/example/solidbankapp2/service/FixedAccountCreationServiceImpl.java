package com.example.solidbankapp2.service;

import com.example.solidbankapp2.data.AccountDAO;
import com.example.solidbankapp2.domain.FixedAccount;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class FixedAccountCreationServiceImpl implements FixedAccountCreationService {

    private final AccountDAO accountDAO;

    @Override
    public void createFixedAccount(String clientId, long accountId, double initialBalance) {
        String accountNumber = String.format("%03d%06d", 1, accountId);
        accountDAO.createNewAccount(new FixedAccount(accountNumber, clientId, initialBalance));
    }
}
