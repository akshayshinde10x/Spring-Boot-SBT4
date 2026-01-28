package com.example.SBT4_Week2.repository;

import com.example.SBT4_Week2.entity.Account;
import com.example.SBT4_Week2.projection.AccountSummary;
import com.example.SBT4_Week2.projection.AccountView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    List<AccountView> findByAccountType(String accountType);
    // select account_number, account_type from accounts where account_type = ?;

    //List<Account> findByAccountType(String accountType);
    // select * from accounts where account_type = ?;

    List<AccountSummary> findByAccountNumber(String accountNumber);
    // select account_number, account_type from accounts where account_number = ?;

}
