package com.socialnetwork.account;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class AccountService {

    private final Map<String, Account> accounts;

    public AccountService() {
        accounts = new HashMap<>();
    }

    public Optional<Account> getAccount(String name) {

        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Account name cannot be empty");

        return Optional.ofNullable(accounts.get(name));
    }

    public Account getOrCreateAccount(String name) {

        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Account name cannot be empty");

        if (accounts.containsKey(name)){ 
            return accounts.get(name);
        }
        else {
            Account account = new Account(name);
            accounts.put(name, account);
            return account;
        }
    }

}
