package com.socialnetwork.infrastructure;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import com.socialnetwork.account.Account;

public class AccountRepositoryImplTest {

    @Test
    public void saveNewAccount(){
        AccountRepositoryImpl accountRepository = new AccountRepositoryImpl();

        Account account = new Account("Alice");

        Account savedAccount = accountRepository.save(account);

        assertThat(savedAccount.getAccountName())
            .isNotNull()
            .isEqualTo(account.getAccountName());
    }

    @Test
    public void getExistingAccount(){
        AccountRepositoryImpl accountRepository = new AccountRepositoryImpl();

        Account savedAccount = accountRepository.save(new Account("Alice"));
        Account readAccount = accountRepository.getAccountName("Alice").orElse(null);

        assertThat(readAccount)
            .isNotNull()
            .isEqualTo(savedAccount);
    }
    
}
