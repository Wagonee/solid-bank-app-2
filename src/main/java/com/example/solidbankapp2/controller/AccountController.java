package com.example.solidbankapp2.controller;


import com.example.solidbankapp2.core.BankCore;
import com.example.solidbankapp2.domain.Account;
import com.example.solidbankapp2.domain.AccountType;
import com.example.solidbankapp2.domain.Transaction;
import com.example.solidbankapp2.service.AccountDepositService;
import com.example.solidbankapp2.service.AccountListingService;
import com.example.solidbankapp2.service.AccountWithdrawService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private BankCore bankCore;

    @Autowired
    private AccountListingService accountListingService;

    @Autowired
    private AccountDepositService accountDepositService;

    @Autowired
    private AccountWithdrawService accountWithdrawService;


    @PostMapping
    public ResponseEntity<?> createAccount(@RequestBody CreateAccountRequest createAccountRequest) {
        AccountType type = createAccountRequest.getAccountType();
        Double initialBalance = createAccountRequest.getInitialBalance();
        Account account;
        if (type == AccountType.FIXED) {
            if (initialBalance == null || initialBalance < 0) {
                throw new IllegalArgumentException("Error in balance for FIXED account.");
            }
            account = bankCore.createFixedAccount(createAccountRequest.getClientId(), initialBalance);

        } else if (type == AccountType.SAVING || type == AccountType.CHECKING) {
            if (initialBalance != null) {
                throw new IllegalArgumentException("\"A lot of parameters!");
            }
            account = bankCore.createNewAccount(type, createAccountRequest.getClientId());
        } else {
            return ResponseEntity.unprocessableEntity().build();
        }
        URI path = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{account_id}")
                .buildAndExpand(account.getId())
                .toUri();
        return ResponseEntity.created(path).body(account);
    }

    @GetMapping()
    public ResponseEntity<?> getAccount(@RequestHeader("X-Client-ID") String clientId) {
        return ResponseEntity.ok(accountListingService.getClientAccounts(clientId));
    }

    @GetMapping("/{account_id}")
    public ResponseEntity<?> getInfoAboutAccount(@PathVariable(value = "account_id") String id,
                                                 @RequestHeader("X-Client-ID") String clientId) {
        return ResponseEntity.ok(accountListingService.getClientAccount(clientId, id));
    }

    @DeleteMapping("/{account_id}")
    public void deleteAccount(@RequestHeader("X-Client-ID") String clientId,
                              @PathVariable(value = "account_id") String id) {
        accountListingService.deleteAccount(clientId, id);
    }


    @PostMapping("/{account_id}/deposit")
    public ResponseEntity<?> deposit(@PathVariable String account_id,
                                     @RequestHeader("X-Client-ID") String clientId,
                                     @RequestBody AmountRequest amountRequest) {
        accountDepositService.deposit(clientId, account_id, amountRequest.getAmount());
        return ResponseEntity.ok("Deposit successful!");
    }

    @PostMapping("/{account_id}/withdraw")
    public ResponseEntity<?> withdraw(@PathVariable String account_id,
                                      @RequestHeader("X-Client-ID") String clientId,
                                      @RequestBody AmountRequest amountRequest) {
        accountWithdrawService.withdraw(clientId, account_id, amountRequest.getAmount());
        return ResponseEntity.ok("Withdraw successful!");
    }

    @GetMapping("/transactions")
    private ResponseEntity<?> getTransactions(@RequestHeader("X-Client-ID") String clientId) {
        List<Transaction> transactions = accountListingService.getTransactionForClient(clientId);
        return ResponseEntity.ok(transactions);
    }

}
