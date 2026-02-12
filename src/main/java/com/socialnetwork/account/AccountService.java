package com.socialnetwork.account;

import java.util.Optional;

public class AccountService {

    private final AccountRepository accounts;

    public AccountService(AccountRepository accountRepository) {
        accounts = accountRepository;
    }

    public Account getAccount(String name) {

        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Account name cannot be empty");

        return accounts.getAccountName(name)
                       .orElseThrow(() -> new IllegalArgumentException("Account does not exists"));
    }

    public Account getOrCreateAccount(String name) {

        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Account name cannot be empty");

        Optional<Account> account = accounts.getAccountName(name);

        if (account.isPresent()){ 
            return account.get();
        }
        else {
            Account newAccount = new Account(name);
            return accounts.save(newAccount);
        }
    }

}
