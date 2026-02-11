package com.socialnetwork.application.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import com.socialnetwork.account.Account;
import com.socialnetwork.account.AccountService;
import com.socialnetwork.post.PostCreatedEvent;
import com.socialnetwork.post.PostCreatedPublisher;

public class PostControllerTest {
    
    private AccountService accountService;
    private PostCreatedPublisher publisher;

    @Test
    public void postMessage() {
        
        accountService = mock(AccountService.class);

        when(accountService.getOrCreateAccount("Alice")).thenReturn(new Account("Alice"));
        when(accountService.getOrCreateAccount("Bob")).thenReturn(new Account("Bob"));

        publisher = mock(PostCreatedPublisher.class);

        PostController postController = new PostController(accountService, publisher);

        postController.postMessage("Alice", "I love the weather today");
        postController.postMessage("Bob", " Damn! We lost!");
        postController.postMessage("Bob", "Good game though.");

        verify(accountService, times(1))
            .getOrCreateAccount("Alice");

        verify(accountService, times(2))
            .getOrCreateAccount("Bob");

        verify(publisher, times(3))
        .publish(any(PostCreatedEvent.class));

    }

   
}
