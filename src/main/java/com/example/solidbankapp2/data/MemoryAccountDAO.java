package com.example.solidbankapp2.data;

import com.example.solidbankapp2.domain.Account;
import com.example.solidbankapp2.domain.AccountType;
import com.example.solidbankapp2.domain.AccountWithdraw;

import java.util.*;

public class MemoryAccountDAO implements AccountDAO {
    private final HashMap<String, List<Account>> accountMap = new HashMap<>();

    private List<Account> getList(String key) {
        return this.accountMap.computeIfAbsent(key, k -> new ArrayList<>());
    }


    @Override
    public List<Account> getClientAccounts(String clientId) {
        var clientAccounts = accountMap.get(clientId);
        if (clientAccounts == null) {
            return Collections.emptyList();
        }
        return clientAccounts;
    }

    @Override
    public void createNewAccount(Account account) {
        var clientAccounts = getList(account.getClientId());
        clientAccounts.add(account);
    }

    @Override
    public void updateAccount(Account account) {
        var clientAccounts = accountMap.get(account.getClientId());
        if (clientAccounts != null) {
            for (int i = 0; i < clientAccounts.size(); ++i) {
                if (Objects.equals(clientAccounts.get(i).getId(), account.getId())) {
                    clientAccounts.set(i, account);
                    break;
                }
            }
        }
    }

    @Override
    public List<Account> getClientAccountsByType(String clientId, AccountType accountType) {
        var clientAccounts = accountMap.get(clientId);
        if (clientAccounts != null) {
            return clientAccounts
                    .stream()
                    .filter(it -> it.getAccountType() == accountType)
                    .toList();
        }
        return Collections.emptyList();
    }

    @Override
    public AccountWithdraw getClientWithdrawAccount(String clientId, String accountId) {
        var clientAccounts = accountMap.get(clientId);
        if (clientAccounts != null) {
            Optional<Account> acc = clientAccounts
                    .stream()
                    .filter(it -> Objects.equals(it.getId(), accountId) && it instanceof AccountWithdraw)
                    .findFirst();
            return (AccountWithdraw) acc.orElse(null);
        }
        return null;
    }

    @Override
    public Account getClientAccount(String clientId, String accountId) {
        var clientAccounts = accountMap.get(clientId);
        if (clientAccounts != null) {
            return clientAccounts
                    .stream()
                    .filter(it -> it.getId().equals(accountId))
                    .findFirst()
                    .orElse(null);
        }
        return null;
    }
}
