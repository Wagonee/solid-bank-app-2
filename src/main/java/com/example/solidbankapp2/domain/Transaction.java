package com.example.solidbankapp2.domain;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;


@Setter
@Getter
@NoArgsConstructor
@Table("ACCOUNT_TRANSACTION")
public class Transaction {
    @Column("ACCOUNT_ID")
    private String accountId;
    @Column("AMOUNT")
    private double amount;
    @Column("TRANSACTION_TYPE")
    private TransactionType type;

    @Id
    @Column("ID")
    private Long transactionId;

    public Transaction(String accountId, double amount, TransactionType type) {
        this.accountId = accountId;
        this.amount = amount;
        this.type = type;
    }
}
