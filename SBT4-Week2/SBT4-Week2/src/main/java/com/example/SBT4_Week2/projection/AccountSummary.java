package com.example.SBT4_Week2.projection;

import lombok.Data;

@Data
public class AccountSummary {
    String accountNumber;
    String accountType;

    public AccountSummary(String accountNumber, String accountType) {
        this.accountNumber = accountNumber;
        this.accountType = accountType;
    }
}
