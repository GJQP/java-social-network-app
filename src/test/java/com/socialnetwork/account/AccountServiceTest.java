package com.socialnetwork.account;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.socialnetwork.infrastructure.InMemoryAccountRepository;

public class AccountServiceTest {

    private AccountRepository accountRepository;

    @BeforeEach
    public void setUp() {
        accountRepository = new InMemoryAccountRepository();
    }
    
    @Test
    public void accountCreation() {
        AccountService accountService = new AccountService(accountRepository);
        
        Account account = accountService.getOrCreateAccount("Alice");
        Account account2 = accountService.getAccount("Alice");

        assertThat(account2)
            .isNotNull()
            .isSameAs(account);

    }

    @Test
    public void accountCannotHaveEmptyName() {
        AccountService accountService = new AccountService(accountRepository);
        
        assertThatExceptionOfType(IllegalArgumentException.class)
            .isThrownBy(() -> {
                accountService.getOrCreateAccount("");
            }).withMessage("Account name cannot be empty");

         assertThatExceptionOfType(IllegalArgumentException.class)
            .isThrownBy(() -> {
                accountService.getAccount(null);
            }).withMessage("Account name cannot be empty");
    }

    @Test
    public void followInexistentAccount(){

        AccountService accountService = new AccountService(accountRepository);
        
        assertThatExceptionOfType(IllegalArgumentException.class)
            .isThrownBy(() -> {
                accountService.getAccount("David");
            }).withMessage("Account does not exists");

    }

}
