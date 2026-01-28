package com.example.SBT4_Week2.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="accounts")
public class Account {  // table

    // ORM - Object Relational Mapping
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // column

    @Column(name="account_number", nullable = false, unique = true)
    private String accountNumber;

    @Column(name="account_type", nullable = false)
    private String accountType;

    @Column(nullable = false)
    private Double balance;

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
}
