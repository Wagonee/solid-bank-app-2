package com.example.solidbankapp2.controller;


import com.example.solidbankapp2.core.BankCore;
import com.example.solidbankapp2.domain.Account;
import com.example.solidbankapp2.domain.AccountType;
import com.example.solidbankapp2.exception.AccountNotFoundException;
import com.example.solidbankapp2.service.AccountListingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/account")
public class AccountController {

    @Autowired
    private BankCore bankCore;

    @Autowired
    private AccountListingService accountListingService;


    @PostMapping
    public ResponseEntity<?> createAccount(@RequestBody CreateAccountRequest createAccountRequest) {
        AccountType type = createAccountRequest.getAccountType();
        Double initialBalance = createAccountRequest.getInitialBalance();
        Account account;
        if (type == AccountType.FIXED) {
            if (initialBalance == null || initialBalance < 0) {
                return ResponseEntity.badRequest().body("Error in balance for FIXED account.");
            }
            account = bankCore.createFixedAccount(createAccountRequest.getClientId(), initialBalance);

        } else if (type == AccountType.SAVING || type == AccountType.CHECKING) {
            if (initialBalance != null) {
                return ResponseEntity.badRequest().body("A lot of parameters!");
            }
            account = bankCore.createNewAccount(type, createAccountRequest.getClientId());
        } else {
            return ResponseEntity.unprocessableEntity().build();
        }
        URI path = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(account.getId())
                .toUri();
        return ResponseEntity.created(path).body(account);
    }

    @GetMapping()
    public List<Account> getAccount(@RequestParam String clientId) {
        return accountListingService.getClientAccounts(clientId);
    }

    @GetMapping("/{id}")
    public Account getInfoAboutAccount(@RequestParam String clientId, @PathVariable(value = "id") String id) {
        Account account = accountListingService.getClientAccount(clientId, id);
        if (account == null) {
            throw new AccountNotFoundException("Account not found");
        }
        return account;
    }
    @DeleteMapping("/{id}")
    public void deleteAccount(@RequestParam String clientId, @PathVariable(value = "id") String id) {
        accountListingService.deleteAccount(clientId, id);
    }

}
