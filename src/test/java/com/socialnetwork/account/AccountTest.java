package com.socialnetwork.account;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class AccountTest {

    @Test
    public void getAccountName() {
        Account account = new Account("Alice");
        assertThat(account.getAccountName())
            .isEqualTo("Alice");
    }
}
