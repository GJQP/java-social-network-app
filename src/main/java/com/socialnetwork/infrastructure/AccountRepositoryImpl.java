package com.socialnetwork.infrastructure;

import java.util.Optional;

import com.socialnetwork.account.Account;
import com.socialnetwork.account.AccountRepository;

public class AccountRepositoryImpl implements AccountRepository {

    @Override
    public Optional<Account> getAccountName(String name) {
        return Optional.empty();
    }

    @Override
    public Account save(Account account) {
        return null;
    }
    
}
