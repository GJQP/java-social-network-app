package com.socialnetwork.application.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import com.socialnetwork.account.Account;
import com.socialnetwork.account.AccountService;
import com.socialnetwork.account.NewFollowerEvent;
import com.socialnetwork.account.NewFollowerPublisher;

public class FollowControllerTest {
    
    private AccountService accountService;
    private NewFollowerPublisher publisher;

    @Test
    public void followAccount() {

        accountService = mock(AccountService.class);
        publisher = mock(NewFollowerPublisher.class);

        when(accountService.getOrCreateAccount("Charlie")).thenReturn(new Account("Charlie"));
        when(accountService.getAccount("Alice")).thenReturn(new Account("Alice"));

        FollowController followController = new FollowController(accountService, publisher);

        followController.followAccount("Charlie", "Alice");
        
        verify(accountService, times(1))
            .getOrCreateAccount("Charlie");

        verify(accountService, times(1))
            .getAccount("Alice");

        verify(publisher, times(1))
            .publish(any(NewFollowerEvent.class));


    }

}
