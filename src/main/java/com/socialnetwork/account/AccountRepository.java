package com.socialnetwork.account;

import java.util.Optional;

public interface AccountRepository {

    public Optional<Account> getAccountName(String name);

    public Account save(Account account);

}
