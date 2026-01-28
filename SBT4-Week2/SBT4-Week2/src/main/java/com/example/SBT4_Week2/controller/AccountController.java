package com.example.SBT4_Week2.controller;

import com.example.SBT4_Week2.entity.Account;
import com.example.SBT4_Week2.projection.AccountSummary;
import com.example.SBT4_Week2.projection.AccountView;
import com.example.SBT4_Week2.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AccountController {

    @Autowired
    private AccountService service;

    @GetMapping("/accounts")
    public List<Account> getAllAccounts() {
        return service.getAccounts();
    }

    @GetMapping("/accounts/{id}")
    public Account getAccountById(@PathVariable Long id) {
        return service.getAccountById(id);
    }

    @PostMapping("/accounts")
    public String createAccount(@RequestBody Account account) {
        return service.createAccount(account);
    }

    @GetMapping("/accounts/pagination")
    public List<Account> getAccountsByPagination(
            @RequestParam int pageNo, @RequestParam int pageSize) {
        return service.getAccountsByPagination(pageNo, pageSize);
    }

    @GetMapping("/accounts/type/{accountType}")
    public List<AccountView> getAccountsByType(@PathVariable String accountType) {
        return service.getAccountsByType(accountType);
    }

    @GetMapping("/accounts/summary/{accountNumber}")
    public List<AccountSummary> getAccountSummary(@PathVariable String accountNumber) {
        return service.getAccountSummary(accountNumber);
    }
}
