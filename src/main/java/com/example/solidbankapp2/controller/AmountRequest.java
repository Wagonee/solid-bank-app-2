package com.example.solidbankapp2.controller;

import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AmountRequest {
    @Positive
    private double amount;
}
