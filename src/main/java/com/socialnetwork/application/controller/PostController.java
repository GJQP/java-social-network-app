package com.socialnetwork.application.controller;

import com.socialnetwork.account.Account;
import com.socialnetwork.account.AccountService;
import com.socialnetwork.post.PostCreatedEvent;
import com.socialnetwork.post.PostCreatedPublisher;

public class PostController {

    private final AccountService accountService;
    private final PostCreatedPublisher publisher;

    public PostController(AccountService accountService, PostCreatedPublisher publisher) {
        this.accountService = accountService;
        this.publisher = publisher;
    }

    public void postMessage(String name, String message) {
        Account account = accountService.getOrCreateAccount(name);
        account.writeMessage(message);

        PostCreatedEvent event = new PostCreatedEvent(account, account.getTimeline().get(0));

        publisher.publish(event);
    }
    
}
