package com.socialnetwork.account;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import org.junit.jupiter.api.Test;

public class AccountTest {

    @Test
    public void getAccountName() {
        Account account = new Account("Alice");
        assertThat(account.getAccountName())
            .isEqualTo("Alice");
    }

    @Test
    public void writeMessage() {
        Account account = new Account("Bob");
        account.writeMessage("Damn! We lost!");
        assertThat(account.getTimeline())
            .hasSize(1);
    }

    @Test
    public void followAccount() {
        Account account = new Account("Charlie");
        Account followingAccount = new Account("Alice");
        account.follow(followingAccount);
        assertThat(account.getFollowing())
            .hasSize(1)
            .first()
            .isEqualTo(followingAccount);
    }   

    @Test
    public void getOrderedTimeline() {
        Account account = new Account("Bob");
        account.writeMessage("Damn! We lost!");
        account.writeMessage("Good game though.");

        assertThat(account.getTimeline())
            .hasSize(2);

        assertThat(account.getTimeline().get(0).getTimelineMessage())
            .startsWith("Good game though.");
    }

    @Test
    public void getFollowers() {
        Account account = new Account("Charlie");
        Account followingAccount = new Account("Alice");
        account.follow(followingAccount);

        assertThat(followingAccount.getFollowers())
            .hasSize(1)
            .first()
            .isEqualTo(account);
    }

    @Test
    public void preventFollowingSelf() {
        Account account = new Account("Alice");

        assertThatExceptionOfType(IllegalArgumentException.class)
            .isThrownBy(() -> {
                account.follow(account);
            }).withMessage("Account cannot follow itself");

        assertThat(account.getFollowing())
            .isEmpty();
        
    }

    @Test
    public void preventWritingEmptyMessage() {
        Account account = new Account("Alice");
        assertThatExceptionOfType(IllegalArgumentException.class)
            .isThrownBy(() -> {
                account.writeMessage("");
            }).withMessage("Message cannot be empty");
    }

    @Test
    public void preventFollowingAlreadyFollowedAccount() {
        Account account = new Account("Charlie");
        Account followingAccount = new Account("Alice");
        account.follow(followingAccount);

        assertThatExceptionOfType(IllegalArgumentException.class)
            .isThrownBy(() -> {
                account.follow(followingAccount);
            }).withMessage("Account is already followed");

        assertThat(account.getFollowing())
            .hasSize(1)
            .first()
            .isEqualTo(followingAccount);
    }

}
