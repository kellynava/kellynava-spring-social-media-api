package com.example.service;

import com.example.entity.Account;
import com.example.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    @Autowired
    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }


    //REGISTER
    public Account registerAccount(Account account) {
        // Validate username
        if (account.getUsername() == null || account.getUsername().trim().isEmpty()) {
            return null;
        }

        // Validate password
        if (account.getPassword() == null || account.getPassword().length() <= 4) {
            return null;
        }

        // Check if username already exists
        Optional<Account> existing = accountRepository.findByUsername(account.getUsername());
        if (existing.isPresent()) {
            return new Account(); // signal for conflict
        }

        // Save to DB
        return accountRepository.save(account);
    }

    //LOG IN
    public Optional<Account> login(Account loginAttempt){
        Optional<Account> existing = accountRepository.findByUsername(loginAttempt.getUsername());
         
        if(existing.isPresent() && existing.get().getPassword().equals(loginAttempt.getPassword())){
            return existing;
        }

        return Optional.empty();
    }
}
