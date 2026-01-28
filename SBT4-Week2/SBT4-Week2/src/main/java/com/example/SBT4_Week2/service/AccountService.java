package com.example.SBT4_Week2.service;

import com.example.SBT4_Week2.entity.Account;
import com.example.SBT4_Week2.projection.AccountSummary;
import com.example.SBT4_Week2.projection.AccountView;
import com.example.SBT4_Week2.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class AccountService {

    // Dependency Injection Types
    // 1. Field Injection
    @Autowired
    private AccountRepository repo1;

    // 2. Constructor Injection
    private AccountRepository repo2;
    public AccountService(AccountRepository repo) {
        this.repo2 = repo;
    }

    // 3. Setter Injection
    private AccountRepository repo3;
    public void setRepo(AccountRepository repo) {
        this.repo3 = repo;
    }

    public List<Account> getAccounts() {
        return repo2.findAll();
    }

    public List<Account> getAccountsByPagination(int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        Page p = repo2.findAll(pageable);
        // select * from accounts limit pageSize offset (pageNo*pageSize)
        return p.getContent();
    }

    public String createAccount(Account account) {
        repo2.save(account);
        return "Account created successfully";
    }

    public Account getAccountById(Long id) {
        return repo2.findById(id).orElse(null);
    }

    public List<AccountView> getAccountsByType(String accountType) {
        return repo2.findByAccountType(accountType);
    }

    public List<AccountSummary> getAccountSummary(String accountNumber) {
        return repo2.findByAccountNumber(accountNumber);
    }
}
