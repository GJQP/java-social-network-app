package com.socialnetwork.infrastructure;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import com.socialnetwork.account.Account;
import com.socialnetwork.account.AccountRepository;

public class AccountRepositoryImpl implements AccountRepository {

    private final Map<String, Account> accounts;

    public AccountRepositoryImpl() {
        accounts = new HashMap<>();
    }

    @Override
    public Optional<Account> getAccountName(String name) {

        if (accounts.containsKey(name)) return Optional.of(accounts.get(name));
        else return Optional.empty();
    }

    @Override
    public Account save(Account account) {
        accounts.put(account.getAccountName(), account);
        return account;
    }
    
}
