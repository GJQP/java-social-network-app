package com.socialnetwork.infrastructure;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import com.socialnetwork.account.Account;

public class InMemoryAccountRepositoryTest {

    @Test
    public void saveNewAccount(){
        InMemoryAccountRepository accountRepository = new InMemoryAccountRepository();

        Account account = new Account("Alice");

        Account savedAccount = accountRepository.save(account);

        assertThat(savedAccount.getAccountName())
            .isNotNull()
            .isEqualTo(account.getAccountName());
    }

    @Test
    public void getExistingAccount(){
        InMemoryAccountRepository accountRepository = new InMemoryAccountRepository();

        Account savedAccount = accountRepository.save(new Account("Alice"));
        Account readAccount = accountRepository.getAccountName("Alice").orElse(null);

        assertThat(readAccount)
            .isNotNull()
            .isEqualTo(savedAccount);
    }
    
}
