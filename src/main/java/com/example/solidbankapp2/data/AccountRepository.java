package com.example.solidbankapp2.data;

import com.example.solidbankapp2.domain.Account;
import com.example.solidbankapp2.domain.AccountType;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends CrudRepository<Account, String> {
    @Modifying
    @Query("INSERT INTO ACCOUNT (ID, CLIENT_ID, ACCOUNT_TYPE, BALANCE, WITHDRAW_ALLOWED) " +
            "VALUES (:id, :clientId, :accountType, :balance, :withdrawAllowed)")
    void createAccount(@Param("id") String id,
                       @Param("clientId") String clientId,
                       @Param("accountType") String accountType,
                       @Param("balance") double balance,
                       @Param("withdrawAllowed") boolean withdrawAllowed);
    List<Account> findAccountByClientId(String clientId);

    List<Account> findByAccountTypeAndClientId(AccountType accountType, String clientId);

    Optional<Account> findByClientIdAndId(String clientId, String id);
}
