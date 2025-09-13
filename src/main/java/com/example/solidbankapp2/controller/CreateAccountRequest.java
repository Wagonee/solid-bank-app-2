package com.example.solidbankapp2.controller;

import com.example.solidbankapp2.domain.AccountType;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateAccountRequest {
    private String clientId;
    private AccountType accountType;
    Double initialBalance;
}
