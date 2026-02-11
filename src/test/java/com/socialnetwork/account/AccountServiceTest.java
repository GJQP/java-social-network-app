package com.socialnetwork.account;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class AccountServiceTest {
    
    @Test
    public void accountCreation() {
        AccountService accountService = new AccountService();
        
        Account account = accountService.getOrCreateAccount("Alice");
        Account account2 = accountService.getAccount("Alice").orElse(null);

        assertThat(account2)
            .isNotNull()
            .isSameAs(account);

    }

}
