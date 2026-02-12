package com.socialnetwork.account;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AccountServiceTest {

    private AccountRepository accountRepository;

    @BeforeEach
    public void setUp() {
        accountRepository = mock(AccountRepository.class);

        when(accountRepository.getAccountName("Alice"))
            .thenReturn(Optional.of(new Account("Alice")));

        when(accountRepository.getAccountName("David"))
            .thenReturn(Optional.empty());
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
