package com.socialnetwork.account;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class AccountService {

    private final Map<String, Account> accounts;

    public AccountService() {
        accounts = new HashMap<>();
    }

    public Optional<Account> getAccount(String string) {
        return Optional.ofNullable(accounts.get(string));
    }

    public Account getOrCreateAccount(String string) {
        if (accounts.containsKey(string)){ 
            return accounts.get(string);
        }
        else {
            Account account = new Account(string);
            accounts.put(string, account);
            return account;
        }
    }

}
