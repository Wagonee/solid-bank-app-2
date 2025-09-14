package com.example.solidbankapp2.controller;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@AllArgsConstructor
@Setter
@Getter
public class ErrorResponse {
    private Instant timeStamp;
    private int status;
    private String error;
    private String message;
}
